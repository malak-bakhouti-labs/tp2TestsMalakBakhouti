package ma.formations.malak.tp2tests;

import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.google.genai.GoogleGenAiChatModel;

public class Test1 {
    public static void main(String[] args) {
        String cle = System.getenv("GEMINI_KEY");
        if (cle == null || cle.isBlank()) {
            System.out.println("ERREUR : GEMINI_KEY introuvable !");
            return;
        }
        ChatModel model = GoogleGenAiChatModel.builder()
                .apiKey(cle)
                .modelName("gemini-3.5-flash")
                .temperature(0.7)
                .build();

        String reponse = model.chat("Quelle est la capitale du Maroc ?");
        System.out.println(reponse);

        // Test : l'heure
        String q2 = "Quelle heure est-il ?";
        System.out.println("\nQ : " + q2);
        System.out.println("R : " + model.chat(q2));

        // Test : mémoire
        String q3 = "Bonjour, je m'appelle Malak Bakhouti.";
        System.out.println("\nQ : " + q3);
        System.out.println("R : " + model.chat(q3));

        String q4 = "Comment je m'appelle ?";
        System.out.println("\nQ : " + q4);
        System.out.println("R : " + model.chat(q4));
    }
}