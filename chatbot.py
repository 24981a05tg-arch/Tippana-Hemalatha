import nltk
from nltk.tokenize import word_tokenize
nltk.download('punkt')
faq = {
    "hello": "Hello! How can I help you?",
    "hi": "Hi! Welcome.",
    "how are you": "I'm doing well. Thanks for asking!",
    "what is your name": "I am an AI Chatbot.",
    "who created you": "I was created using Python and NLTK.",
    "what is python": "Python is a popular programming language.",
    "bye": "Goodbye! Have a nice day."
}

chat_history = []

print("===== AI CHATBOT =====")
print("Type 'bye' to exit.\n")

while True:
    user = input("You: ").lower()
    chat_history.append("You: " + user)
    found = False
    for question in faq:
        q_words = word_tokenize(question)
        u_words = word_tokenize(user)

        if set(q_words).issubset(set(u_words)):

            answer = faq[question]
            print("Bot:", answer)

            chat_history.append("Bot: " + answer)
            found = True
            break

    if not found:
        answer = "Sorry, I don't understand your question."
        print("Bot:", answer)
        chat_history.append("Bot: " + answer)

    if user == "bye":
        break

print("\n===== CHAT HISTORY =====")

for msg in chat_history:
    print(msg)