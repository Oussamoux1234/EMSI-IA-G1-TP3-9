package ma.emsi.essalmani.tp3_essalmani.llm;

public interface GuideTouristique {
    /**
     * Retourne une chaîne JSON suivant le format demandé dans le sujet.
     * @param lieu le nom de la ville ou du pays
     * @param nb le nombre d'endroits demandés (ex: 2)
     * @return JSON string (ex: {"ville_ou_pays":"Nice", "endroits_a_visiter":["...","..."], "prix_moyen_repas":"20 EUR"})
     */
    String guide(String lieu, int nb);
}