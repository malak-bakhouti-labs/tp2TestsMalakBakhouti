package ma.formations.malak.tp2tests;

import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.google.genai.GoogleGenAiChatModel;

public class Test1 {
    public static void main(String[] args) {
        String cle = System.getenv("GEMINI_KEY");

        ChatModel model = GoogleGenAiChatModel.builder()
                .apiKey(cle)
                .modelName("gemini-3.5-flash")
                .temperature(0.7)
                .build();

        String reponse = model.chat("Quelle est la capitale du Maroc ?");
        System.out.println(reponse);

        String question2 = "Quelle heure est-il ?";
        System.out.println("\nQ : " + question2);
        System.out.println("R : " + model.chat(question2));

        String question3 = "Bonjour, je m'appelle Malak Bakhouti.";
        System.out.println("\nQ : " + question3);
        System.out.println("R : " + model.chat(question3));

        String question4 = "Comment je m'appelle ?";
        System.out.println("\nQ : " + question4);
        System.out.println("R : " + model.chat(question4));
    }
}