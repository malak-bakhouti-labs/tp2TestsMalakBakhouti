package ma.formations.malak.tp2tests;

import dev.langchain4j.data.embedding.Embedding;
import dev.langchain4j.model.embedding.EmbeddingModel;
import dev.langchain4j.model.embedding.onnx.bgesmallenv15.BgeSmallEnV15EmbeddingModel;
import dev.langchain4j.store.embedding.CosineSimilarity;
import dev.langchain4j.model.google.genai.GoogleGenAiEmbeddingModel;
import java.time.Duration;

public class Test4Embeddings {

    // 6 couples de phrases
    static String[][] couples = {
            {"Le chat dort sur le canapé.", "Le félin se repose sur le sofa."},               // même sens
            {"J'adore ce film.", "Je déteste ce film."},                                       // sens opposé
            {"La capitale du Maroc est Rabat.", "J'aime faire du vélo le dimanche."},          // sujets différents
            {"Il pleut beaucoup aujourd'hui.", "Le temps est très humide ce matin."},          // proches
            {"Java est un langage de programmation.", "Python sert à écrire des programmes."}, // même domaine
            {"Je mange une pomme.", "Apple a sorti un nouvel iPhone."}                         // même mot, sens différent
    };

    public static void main(String[] args) {
        // Modèle intégré : local, gratuit, entraîné sur des textes anglais
        EmbeddingModel modeleLocal = new BgeSmallEnV15EmbeddingModel();
        System.out.println("=== Modèle intégré BgeSmallEnV15 ===");
        afficherSimilarites(modeleLocal);
        // Modèle externe de Google, meilleur en français
        String cle = System.getenv("GEMINI_KEY");
        EmbeddingModel modeleGoogle = GoogleGenAiEmbeddingModel.builder()
                .apiKey(cle)
                .modelName("gemini-embedding-001")
                .taskType(GoogleGenAiEmbeddingModel.TaskTypeEnum.SEMANTIC_SIMILARITY)
                .timeout(Duration.ofSeconds(10))
                .build();
        System.out.println("\n=== Modèle Google gemini-embedding-001 ===");
        afficherSimilarites(modeleGoogle);
    }

    static void afficherSimilarites(EmbeddingModel modele) {
        for (String[] couple : couples) {
            Embedding e1 = modele.embed(couple[0]).content();
            Embedding e2 = modele.embed(couple[1]).content();
            double similarite = CosineSimilarity.between(e1, e2);
            System.out.printf("%.4f  |  %s  <->  %s%n", similarite, couple[0], couple[1]);
        }
    }
}