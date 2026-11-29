package ma.formations.malak.tp2tests;

import dev.langchain4j.data.embedding.Embedding;
import dev.langchain4j.model.embedding.EmbeddingModel;
//import dev.langchain4j.model.embedding.onnx.bgesmallenv15.BgeSmallEnV15EmbeddingModel;
import dev.langchain4j.model.google.genai.GoogleGenAiEmbeddingModel;
import dev.langchain4j.store.embedding.CosineSimilarity;

import java.time.Duration;

public class Test4Embeddings {

    static String[][] phrases = {
            {"Le chat dort sur le canapé.", "Le félin se repose sur le sofa."},
            {"J'adore ce film.", "Je déteste ce film."},
            {"La capitale du Maroc est Rabat.", "J'aime faire du vélo le dimanche."},
            {"Il pleut beaucoup aujourd'hui.", "Le temps est très humide ce matin."},
            {"Java est un langage de programmation.", "Python sert à écrire des programmes."},
            {"Je mange une pomme.", "Apple a sorti un nouvel iPhone."}
    };

    public static void main(String[] args) {
//        EmbeddingModel modeleLocal = new BgeSmallEnV15EmbeddingModel();
//        System.out.println("Modèle BgeSmallEnV15");
//        similarites(modeleLocal);

        String cle = System.getenv("GEMINI_KEY");
        EmbeddingModel modeleGoogle = GoogleGenAiEmbeddingModel.builder()
                .apiKey(cle)
                .modelName("gemini-embedding-001")
                .taskType(GoogleGenAiEmbeddingModel.TaskTypeEnum.SEMANTIC_SIMILARITY)
                .timeout(Duration.ofSeconds(10))
                .build();
        System.out.println("\nModèle gemini-embedding-001");
        similarites(modeleGoogle);
    }

    static void similarites(EmbeddingModel modele) {
        for (String[] couple : phrases) {
            Embedding embedding1 = modele.embed(couple[0]).content();
            Embedding embedding2 = modele.embed(couple[1]).content();
            double similarite = CosineSimilarity.between(embedding1, embedding2);
            System.out.println(couple[0] + " / " + couple[1] + " : " + similarite);
        }
    }
}