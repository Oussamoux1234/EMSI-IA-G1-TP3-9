package ma.emsi.essalmani.tp3_essalmani.llm;

import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;

public interface GuideTouristique {
    /**
     * Retourne une chaîne JSON suivant le format demandé dans le sujet.
     * @param lieu le nom de la ville ou du pays
     * @param nb le nombre d'endroits demandés (ex: 2)
     * @return JSON string (ex: {"ville_ou_pays":"Nice", "endroits_a_visiter":["...","..."], "prix_moyen_repas":"20 EUR"})
     */

        @UserMessage("Donne des informations touristiques sur {{lieu}} en indiquant {{nb}} endroits à visiter.")
        String guide(@V("lieu") String lieu, @V("nb") int nb);
    }