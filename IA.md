# Utilisation de l'IA pour le TP 2 - tests

## 1. Test 4 (embeddings) : erreur de timeout

**Outil :** Claude (Anthropic)

**Problème rencontré :**
Test4Embeddings s'arrêtait avec l'erreur InterruptedIOException: timeout
quand j'utilisais le modèle gemini-embedding-001.

**Raison de l'utilisation de l'IA :**
Je ne comprenais pas pourquoi le programme s'arrêtait alors que la clé API et le code étaient corrects.

**Prompt utilisé :**
> J'ai une erreur quand j'exécute Test4Embeddings avec le modèle gemini-embedding-001 :
> InterruptedIOException: timeout. Pourquoi ?

**Réponse de l'IA (extrait) :**
Le timeout est réglé à 100 ms dans le builder du GoogleGenAiEmbeddingModel. L'appel réseau
à l'API de Google prend plus de temps, donc la requête est interrompue. Il faut mettre
une durée plus longue, par exemple .timeout(Duration.ofSeconds(10)).

**Ce que j'ai appris :**
Le modèle gemini-embedding-001 n'est pas exécuté sur mon ordinateur mais sur les serveurs
de Google, donc chaque calcul d'embedding est un appel réseau qui prend du temps.
Le timeout doit être assez long pour ces appels. Ce n'est pas le cas du modèle local
BgeSmallEnV15, qui calcule les embeddings directement dans le programme.

## 2. Test 5 (RAG 1) : erreur de compilation

**Outil :** Claude (Anthropic)

**Problème rencontré :**
Le code du Test 5 ne compilait pas : la classe GoogleAiGeminiChatModel n'était pas trouvée.

**Raison de l'utilisation de l'IA :**
Je ne savais pas s'il fallait ajouter une dépendance ou modifier le code.

**Prompt utilisé :**
> Le code du Test 5 ne compile pas : la classe GoogleAiGeminiChatModel
> n'est pas trouvée. Est-ce que je dois changer la dépendance ?

**Réponse de l'IA (extrait) :**
GoogleAiGeminiChatModel appartient au module langchain4j-google-ai-gemini, alors que le
projet utilise langchain4j-google-genai, demandé au début du TP. Il suffit de remplacer
l'import et la classe par GoogleGenAiChatModel. Le reste du code fourni ne change pas.

**Ce que j'ai appris :**
LangChain4j a plusieurs modules pour accéder à Gemini, et chaque module a sa propre classe
de modèle. Quand une classe n'est pas trouvée, il faut vérifier à quel module elle appartient
et le comparer avec les dépendances du pom.xml.

## 3. Test 7 (outils) : erreur 429

**Outil :** Claude (Anthropic)

**Problème rencontré :**
Test7Outils renvoyait une erreur 429 avec le modèle gemini-3.5-flash.

**Raison de l'utilisation de l'IA :**
Je ne connaissais pas la signification de ce code d'erreur.

**Prompt utilisé :**
> J'ai une erreur 429 quand je lance Test7Outils avec gemini-3.5-flash. Pourquoi ?

**Réponse de l'IA (extrait) :**
L'erreur 429 indique que le quota journalier gratuit du modèle gemini-3.5-flash est dépassé.
Il faut attendre le lendemain ou utiliser un autre modèle, par exemple gemini-3.5-flash-lite,
qui a son propre quota.

**Ce que j'ai appris :**
Le code HTTP 429 signifie « trop de requêtes ». L'API gratuite de Gemini limite le nombre
de requêtes par jour et par modèle. L'utilisation d'outils consomme vite ce quota, car
chaque question fait plusieurs allers-retours avec le LLM.
