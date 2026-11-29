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

        ChatModel model = GoogleGenAiChatModel.builder()
                .apiKey(cle)
                .modelName("gemini-3.5-flash")
                .temperature(0.7)
                .build();

        PromptTemplate template = PromptTemplate.from("Traduis le texte suivant en anglais : {{texte}}");
        Prompt prompt = template.apply(Map.of("texte", "J'aime apprendre l'intelligence artificielle avec Java."));
        System.out.println(prompt.text());
        System.out.println(model.chat(prompt.text()));

        PromptTemplate template2 = PromptTemplate.from("Traduis le texte suivant en {{langue}} : {{texte}}");
        Map<String, Object> variables = new HashMap<>();
        variables.put("langue", "espagnol");
        variables.put("texte", "Bonjour, je suis étudiante en ingénierie à Rabat.");
        Prompt prompt2 = template2.apply(variables);
        System.out.println("\n" + prompt2.text());
        System.out.println(model.chat(prompt2.text()));
    }
}