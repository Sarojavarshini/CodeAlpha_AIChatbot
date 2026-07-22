import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.Random;

public class Chatbot {

    private Map<String, List<String>> knowledgeBase;
    private Random random;

    public Chatbot() {
        knowledgeBase = new HashMap<>();
        random = new Random();
        loadKnowledgeBase();
    }

    private void loadKnowledgeBase() {
        knowledgeBase.put("hi", List.of(
                "Hello! How can I help you today?",
                "Hi there! What can I do for you?",
                "Hey! Nice to see you."));

        knowledgeBase.put("hello", List.of(
                "Hi there! What can I do for you?",
                "Hello! How's it going?",
                "Hey! How can I assist you?"));

        knowledgeBase.put("how are you", List.of(
                "I'm doing great, thank you for asking!",
                "I'm good! How about you?",
                "Doing well, thanks for asking!"));

        knowledgeBase.put("your name", List.of(
                "I'm ChatBot, your virtual assistant.",
                "You can call me ChatBot!",
                "I'm ChatBot, here to help you."));

        knowledgeBase.put("bye", List.of(
                "Goodbye! Have a great day!",
                "Bye! Take care!",
                "See you later!"));

        knowledgeBase.put("goodbye", List.of(
                "See you soon! Take care.",
                "Goodbye! Have a wonderful day.",
                "Take care! Bye for now."));

        knowledgeBase.put("thank you", List.of(
                "You're welcome!",
                "No problem at all!",
                "Anytime! Happy to help."));

        knowledgeBase.put("thanks", List.of(
                "No problem, happy to help!",
                "You're welcome!",
                "Glad I could help!"));

        knowledgeBase.put("help", List.of(
                "I can answer basic questions. Try asking me about myself!",
                "Ask me anything simple, I'll try my best to help!",
                "I'm here to chat and answer basic questions."));

        knowledgeBase.put("what can you do", List.of(
                "I can chat with you and answer simple questions.",
                "I can respond to greetings and basic FAQs.",
                "I'm designed to have simple conversations with you."));
    }

    public String getResponse(String userInput) {
        String input = userInput.toLowerCase();

        for (String key : knowledgeBase.keySet()) {
            if (input.contains(key)) {
                List<String> responses = knowledgeBase.get(key);
                int randomIndex = random.nextInt(responses.size());
                return responses.get(randomIndex);
            }
        }

        return "I'm sorry, I didn't understand that. Can you rephrase?";
    }
}