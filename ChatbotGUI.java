import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalTime;

public class ChatbotGUI extends JFrame {

    private Chatbot chatbot;
    private JTextArea chatArea;
    private JTextField inputField;
    private JButton sendButton;

    public ChatbotGUI() {
        chatbot = new Chatbot();

        setTitle("AI Chatbot");
        setSize(400, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        chatArea = new JTextArea();
        chatArea.setEditable(false);
        chatArea.setLineWrap(true);
        chatArea.setWrapStyleWord(true);
        JScrollPane scrollPane = new JScrollPane(chatArea);
        add(scrollPane, BorderLayout.CENTER);

        inputField = new JTextField();
        sendButton = new JButton("Send");

        JPanel bottomPanel = new JPanel();
        bottomPanel.setLayout(new BorderLayout());
        bottomPanel.add(inputField, BorderLayout.CENTER);
        bottomPanel.add(sendButton, BorderLayout.EAST);

        add(bottomPanel, BorderLayout.SOUTH);

        sendButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                sendMessage();
            }
        });

        inputField.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                sendMessage();
            }
        });

        setVisible(true);

        // Show time-based greeting when window opens
        String greeting = getGreeting();
        chatArea.append("Bot: " + greeting + "\n");
        saveToFile("Bot: " + greeting);
    }

    private void sendMessage() {
        String userMessage = inputField.getText().trim();

        if (userMessage.isEmpty()) {
            return;
        }

        chatArea.append("You: " + userMessage + "\n");
        saveToFile("You: " + userMessage);

        String response = chatbot.getResponse(userMessage);
        chatArea.append("Bot: " + response + "\n");
        saveToFile("Bot: " + response);

        inputField.setText("");
    }

    private String getGreeting() {
        int hour = LocalTime.now().getHour();

        if (hour < 12) {
            return "Good morning! How can I help you today?";
        } else if (hour < 17) {
            return "Good afternoon! How can I help you today?";
        } else {
            return "Good evening! How can I help you today?";
        }
    }

    private void saveToFile(String text) {
        try {
            FileWriter writer = new FileWriter("chat_history.txt", true);
            writer.write(text + "\n");
            writer.close();
        } catch (IOException e) {
            System.out.println("Error saving chat history: " + e.getMessage());
        }
    }
}