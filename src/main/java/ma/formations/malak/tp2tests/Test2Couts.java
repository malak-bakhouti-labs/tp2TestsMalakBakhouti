package ma.formations.malak.tp2tests;

import dev.langchain4j.data.message.UserMessage;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.chat.request.ChatRequest;
import dev.langchain4j.model.chat.response.ChatResponse;
import dev.langchain4j.model.google.genai.GoogleGenAiChatModel;
import dev.langchain4j.model.output.TokenUsage;

public class Test2Couts {
    public static void main(String[] args) {
        String cle = System.getenv("GEMINI_KEY");

        ChatModel model = GoogleGenAiChatModel.builder()
                .apiKey(cle)
                .modelName("gemini-3.5-flash-lite")
                .temperature(0.7)
                .build();

        ChatRequest requete = ChatRequest.builder()
                .messages(UserMessage.from("Quelle est la capitale du Maroc ?"))
                .build();

        ChatResponse reponse = model.chat(requete);
        System.out.println("Réponse : " + reponse.aiMessage().text());

        TokenUsage tokenUsage = reponse.tokenUsage();
        int tokensEntree = tokenUsage.inputTokenCount();
        int tokensSortie = tokenUsage.outputTokenCount();
        System.out.println("Tokens en entrée : " + tokensEntree);
        System.out.println("Tokens en sortie : " + tokensSortie);

        double prixEntree = 0.30;
        double prixSortie = 2.50;
        double cout = (tokensEntree * prixEntree + tokensSortie * prixSortie) / 1_000_000;
        System.out.println("Coût de la requête : " + cout + " $");

        long nbRequetes = (long) (1 / cout);
        System.out.println("Nombre de requêtes pour dépenser 1 $ : " + nbRequetes);
    }
}