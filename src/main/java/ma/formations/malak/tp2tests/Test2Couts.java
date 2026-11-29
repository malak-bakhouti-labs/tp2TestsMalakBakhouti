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
        if (cle == null || cle.isBlank()) {
            System.out.println("ERREUR : GEMINI_KEY introuvable !");
            return;
        }

        ChatModel model = GoogleGenAiChatModel.builder()
                .apiKey(cle)
                .modelName("gemini-3.5-flash-lite")
                .temperature(0.7)
                .build();

        // Même question que le Test 1, mais avec ChatRequest -> ChatResponse
        ChatRequest requete = ChatRequest.builder()
                .messages(UserMessage.from("Quelle est la capitale du Maroc ?"))
                .build();

        ChatResponse reponse = model.chat(requete);
        System.out.println("Réponse : " + reponse.aiMessage().text());

        // Nombre de tokens
        TokenUsage usage = reponse.tokenUsage();
        int tokensEntree = usage.inputTokenCount();
        int tokensSortie = usage.outputTokenCount();
        System.out.println("Tokens en entrée : " + tokensEntree);
        System.out.println("Tokens en sortie : " + tokensSortie);
        System.out.println("Total tokens : " + usage.totalTokenCount());

        // Prix gemini-3.5-flash-lite en $ pour 1 million de tokens
        double prixEntreeParMillion = 0.30;
        double prixSortieParMillion = 2.50;

        double cout = tokensEntree * prixEntreeParMillion / 1_000_000
                + tokensSortie * prixSortieParMillion / 1_000_000;
        System.out.printf("Coût de la requête : %.8f $%n", cout);

        // Nombre de requêtes similaires pour dépenser 1 dollar
        long nbRequetes = (long) (1 / cout);
        System.out.println("Nombre de requêtes pour dépenser 1 $ : " + nbRequetes);
    }
}