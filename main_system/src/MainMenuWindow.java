import javax.swing.*;
import java.awt.*;

public class MainMenuWindow extends JFrame {
    private String currentUserName;

    public MainMenuWindow(String userName) {
        this.currentUserName = userName;
        setTitle("Главное меню - " + userName);
        setSize(400, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));

        JLabel greetingLabel = new JLabel("Добро пожаловать, " + userName + "!");
        greetingLabel.setAlignmentX(CENTER_ALIGNMENT);
        greetingLabel.setFont(new Font("Times New Roman", Font.BOLD, 16));

        JButton pensionButton = new JButton("Получить пенсию");
        pensionButton.setAlignmentX(CENTER_ALIGNMENT);

        JButton complaintButton = new JButton("Жалобы и предложения");
        complaintButton.setAlignmentX(CENTER_ALIGNMENT);

        JButton calendarButton = new JButton("Календарь выплат");
        calendarButton.setAlignmentX(CENTER_ALIGNMENT);

        JButton exitButton = new JButton("Выйти");
        exitButton.setAlignmentX(CENTER_ALIGNMENT);

        mainPanel.add(Box.createVerticalStrut(20));
        mainPanel.add(greetingLabel);
        mainPanel.add(Box.createVerticalStrut(20));
        mainPanel.add(pensionButton);
        mainPanel.add(Box.createVerticalStrut(10));
        mainPanel.add(complaintButton);
        mainPanel.add(Box.createVerticalStrut(10));
        mainPanel.add(calendarButton);
        mainPanel.add(Box.createVerticalStrut(20));
        mainPanel.add(exitButton);

        add(mainPanel);
        setVisible(true);

        exitButton.addActionListener(event -> {
            setVisible(false);
            LoginonWindow window = new LoginonWindow();
        });
    }
}