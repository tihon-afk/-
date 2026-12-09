import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LoginonWindow extends JFrame {
    public LoginonWindow() {
        setTitle("Логиновая страница");
        setLocation(704, 256);
        setSize(512, 512);
        setBackground(Color.white);

        JPanel panel = new JPanel();
        add(panel);
        BoxLayout layout = new BoxLayout(panel, BoxLayout.Y_AXIS);
        panel.setLayout(layout);

        JLabel name = new JLabel("Введите имя");
        JLabel empty1 = new JLabel("     ");
        JLabel name_password = new JLabel("Введите пароль");
        JPasswordField nameword = new JPasswordField(20);
        JPasswordField password = new JPasswordField(20);
        name.setAlignmentX(Component.CENTER_ALIGNMENT);
        name_password.setAlignmentX(Component.CENTER_ALIGNMENT);
        nameword.setAlignmentX(Component.CENTER_ALIGNMENT);
        password.setAlignmentX(Component.CENTER_ALIGNMENT);
        empty1.setMaximumSize(new Dimension(empty1.getPreferredSize().width, 150));
        nameword.setMaximumSize(new Dimension(150, nameword.getPreferredSize().height));
        password.setMaximumSize(new Dimension(150, password.getPreferredSize().height));

        panel.add(empty1);
        panel.add(name);
        panel.add(nameword);
        panel.add(name_password);
        panel.add(password);

        JButton buttonlogin = new JButton("Login");
        JButton buttonnew = new JButton("Registration");
        buttonlogin.setAlignmentX(Component.CENTER_ALIGNMENT);
        buttonnew.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(buttonlogin);
        panel.add(buttonnew);

        buttonnew.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
                RegistrationonWindow window = new RegistrationonWindow();
            }
        });
        buttonlogin.addActionListener(event -> {
            String enteredUserName = nameword.getText();
            String enteredPassword = new String(password.getPassword());
            // Поставьте точку останова на следующей строке:
            if (DatabaseManager.authenticateUser(enteredUserName, enteredPassword)) {
                JOptionPane.showMessageDialog(this, "Успешный вход!");
                dispose();
                new MainMenuWindow(enteredUserName);
            } else {
                JOptionPane.showMessageDialog(this, "Неверный логин или пароль!", "Ошибка", JOptionPane.ERROR_MESSAGE);
            }
        });
        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }
}
