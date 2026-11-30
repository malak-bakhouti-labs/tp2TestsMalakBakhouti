# Utilisation de l'IA pour le TP 2 - TESTS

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
> Le code du Test 5 ne compile pas : la classe GoogleAiGeminiChatModel
> n'est pas trouvée. Est-ce que je dois changer la dépendance ?

**Réponse de l'IA (résumé) :**
GoogleAiGeminiChatModel appartient au module langchain4j-google-ai-gemini, alors que le
projet utilise langchain4j-google-genai, demandé au début du TP. Il suffit de remplacer
l'import et la classe par GoogleGenAiChatModel. Le reste du code fourni ne change pas.

**Ce que j'en ai fait :**
J'ai remplacé GoogleAiGeminiChatModel par GoogleGenAiChatModel sans modifier le reste du
code. Je l'ai signalé dans mon email.

## Exemple : Test 7 (outils), erreur 429

**Outil :** Claude (Anthropic)

**Prompt envoyé :**
> J'ai une erreur 429 quand je lance Test7Outils avec gemini-3.5-flash. Pourquoi ?

**Réponse de l'IA (résumé) :**
L'erreur 429 indique que le quota journalier gratuit du modèle gemini-3.5-flash est dépassé.
Il faut attendre le lendemain ou utiliser un autre modèle, par exemple gemini-3.5-flash-lite,
qui a son propre quota.

**Ce que j'en ai fait :**
J'ai continué le Test 7 avec gemini-3.5-flash-lite et j'ai pu terminer les tests avec les 2 outils.
