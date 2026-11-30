# Utilisation de l'IA pour le TP 2

## Exemple 1 : Test 4 (embeddings), erreur de timeout

**Outil :** Claude (Anthropic)

**Prompt envoyé :**
> J'ai une erreur quand j'exécute Test4Embeddings avec le modèle gemini-embedding-001 :
> InterruptedIOException: timeout. Pourquoi ?

**Réponse de l'IA (résumé) :**
Le timeout est réglé à 100 ms dans le builder du GoogleGenAiEmbeddingModel. L'appel réseau
à l'API de Google prend plus de temps, donc la requête est interrompue. Il faut mettre
une durée plus longue, par exemple .timeout(Duration.ofSeconds(10)).

**Ce que j'en ai fait :**
J'ai mis un timeout de 10 secondes et le programme a fonctionné. J'ai ensuite comparé
les similarités des modèles BgeSmallEnV15 et gemini-embedding-001.

## Exemple 2 : Test 5 (RAG 1), erreur de compilation

**Outil :** Claude (Anthropic)

**Prompt envoyé :**
> Le code du Test 5 donné par le prof ne compile pas : la classe GoogleAiGeminiChatModel
> n'est pas trouvée. Est-ce que je dois changer la dépendance ?

**Réponse de l'IA (résumé) :**
GoogleAiGeminiChatModel appartient au module langchain4j-google-ai-gemini, alors que le
projet utilise langchain4j-google-genai, demandé au début du TP. Il suffit de remplacer
l'import et la classe par GoogleGenAiChatModel. Le reste du code fourni ne change pas.

**Ce que j'en ai fait :**
J'ai remplacé GoogleAiGeminiChatModel par GoogleGenAiChatModel sans modifier le reste du
code du prof. Je l'ai signalé dans mon email.