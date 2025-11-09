package ma.emsi.essalmani.tp3_essalmani.llm;


import dev.langchain4j.data.message.SystemMessage;
import dev.langchain4j.memory.ChatMemory;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.googleai.GoogleAiGeminiChatModel;
import dev.langchain4j.service.AiServices;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.annotation.PostConstruct;


import java.io.Serializable;
import java.time.Duration;

@ApplicationScoped
public class LlmClient implements Serializable {

    private GuideTouristique assistant;
    private ChatMemory chatMemory;

    @PostConstruct
    public void init() {
        String apiKey = System.getenv("GEMINI_KEY"); // attention : doit être configurée

        ChatModel model = GoogleAiGeminiChatModel.builder()
                .apiKey(apiKey)
                .modelName("gemini-2.5-flash")
                .temperature(0.1) // optionnel : faible température pour réponses stables
                .timeout(Duration.ofSeconds(60))
                .build();

        // Mémoire avec un seul SystemMessage initial
        this.chatMemory = MessageWindowChatMemory.withMaxMessages(10);
        // System message (en français) demandant très précisément le format JSON et d'éviter Markdown
        String systemText = """
                Tu es un guide touristique professionnel. Pour chaque requête, fournis exactement
                UN objet JSON sans bloc Markdown et sans texte supplémentaire, avec ce format :
                {
                  "ville_ou_pays": "nom de la ville ou du pays",
                  "endroits_a_visiter": ["endroit 1", "endroit 2", ...],
                  "prix_moyen_repas": "<prix> <devise du pays>"
                }
                N'utilise pas Markdown. Ne rajoute pas d'explications.
                Donne le nombre d'endroits demandé (paramètre nb).
                """;
        chatMemory.add(SystemMessage.from(systemText));

        // Création du service AI (implémente GuideTouristique automatiquement)
        this.assistant = AiServices.builder(GuideTouristique.class)
                .chatModel(model)
                .chatMemory(chatMemory)
                .build();
    }

    public GuideTouristique assistant() {
        return assistant;
    }
}
