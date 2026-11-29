package ma.formations.malak.tp2tests;

import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.google.genai.GoogleGenAiChatModel;
import dev.langchain4j.model.input.Prompt;
import dev.langchain4j.model.input.PromptTemplate;

import java.util.HashMap;
import java.util.Map;

public class Test3Traducteur {
    public static void main(String[] args) {
        String cle = System.getenv("GEMINI_KEY");
        if (cle == null || cle.isBlank()) {
            System.out.println("ERREUR : GEMINI_KEY introuvable !");
            return;
        }

        ChatModel model = GoogleGenAiChatModel.builder()
                .apiKey(cle)
                .modelName("gemini-3.5-flash-lite")
                .temperature(0.7)
                .build();

        // 1) Template avec 1 variable : le texte
        PromptTemplate template1 = PromptTemplate.from(
                "Traduis le texte suivant en anglais : {{texte}}");
        Map<String, Object> variables1 = new HashMap<>();
        variables1.put("texte", "J'aime apprendre l'intelligence artificielle avec Java.");
        Prompt prompt1 = template1.apply(variables1);

        System.out.println("Prompt envoyé : " + prompt1.text());
        System.out.println("Réponse : " + model.chat(prompt1.text()));

        // 2) Template avec 2 variables : la langue et le texte
        PromptTemplate template2 = PromptTemplate.from(
                "Traduis le texte suivant en {{langue}} : {{texte}}");
        Map<String, Object> variables2 = new HashMap<>();
        variables2.put("langue", "espagnol");
        variables2.put("texte", "Bonjour, je suis étudiante en ingénierie à Rabat.");
        Prompt prompt2 = template2.apply(variables2);

        System.out.println("\nPrompt envoyé : " + prompt2.text());
        System.out.println("Réponse : " + model.chat(prompt2.text()));
    }
}