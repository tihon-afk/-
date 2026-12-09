import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class RegistrationonWindow extends JFrame {
    public RegistrationonWindow(){
        setTitle("Регистрационная страница");
        setLocation(704, 256);
        setSize(512, 512);
        setBackground(Color.white);
        JPanel panel = new JPanel();
        add(panel);
        BoxLayout layout = new BoxLayout(panel, BoxLayout.Y_AXIS);
        panel.setLayout(layout);
        JLabel empty1 = new JLabel("     ");
        JLabel name = new JLabel("Введите имя");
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
        JButton button = new JButton("Create account");
        JButton buttonback = new JButton("Back");
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        buttonback.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(button);
        panel.add(buttonback);
        buttonback.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
                LoginonWindow window = new LoginonWindow();
            }
        });
        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }
}
