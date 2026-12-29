import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class SignUpScreen extends JPanel
{
    private JFrame frame; //creates frame
    private Account account; //new account

    //All fields used
    private JTextField nameField;
    private JTextField emailField;
    private JPasswordField passwordField;
    private JPasswordField confirmField;
    private JTextField answerField;

    private JLabel messageLabel;

    //instance variables
    private Email email;
    private Password password;
    private SecurityQuestion securityQuestion;

    public SignUpScreen(JFrame frame, Account account)
    {
        this.frame = frame;
        this.account = account;

        //creates everything new for new account
        email = new Email();
        password = new Password();
        securityQuestion = new SecurityQuestion();

        setLayout(new GridLayout(0, 1));

        JLabel title = new JLabel("Create Your Account", JLabel.CENTER); //title set to center for main display message

        //creates all new fields
        nameField = new JTextField();
        emailField = new JTextField();
        passwordField = new JPasswordField();
        confirmField = new JPasswordField();
        answerField = new JTextField();

        messageLabel = new JLabel(" ", JLabel.CENTER); //centers text in label

        JButton createButton = new JButton("Create Account");

        add(title); //adds title

        //prompts all users to enter info and adds it to panel
        add(new JLabel("Enter your name:"));
        add(nameField);

        add(new JLabel("Enter your email BACKWARDS:"));
        add(emailField);

        add(new JLabel("Password (10 characters, 2 numbers):"));
        add(passwordField);

        add(new JLabel("Confirm password:"));
        add(confirmField);

        add(new JLabel(securityQuestion.getQuestion())); //calls question already defined in class
        add(answerField);

        add(createButton); //puts create account button on screen
        add(messageLabel); //label where messages appear

        //listens for user to click button then calls createAccount
        createButton.addActionListener(new ActionListener()
        {
            public void actionPerformed(ActionEvent e)
            {
                createAccount();
            }
        });
    }

    private void createAccount()
    {
        //stores texts in fields
        String name = nameField.getText();
        String enteredEmail = emailField.getText();
        String enteredPassword = new String(passwordField.getPassword());
        String confirmPassword = new String(confirmField.getPassword());
        String answer = answerField.getText();

        //if any fields are left blank
        if (name.length() == 0 || enteredEmail.length() == 0 ||
                enteredPassword.length() == 0 || answer.length() == 0)
        {
            messageLabel.setText("Fill in every box!");
            messageLabel.setForeground(Color.RED);
            return;
        }
        //if passwords don't meet requirement
        if (!password.checkPassword(enteredPassword))
        {
            messageLabel.setText("Password does not meet requirements!");
            messageLabel.setForeground(Color.RED);
            clearFields(); //clears all fields for error
            return;
        }

        //if passwords do not match
        if (!password.confirmPassword(enteredPassword, confirmPassword))
        {
            messageLabel.setText("Passwords do not match!");
            messageLabel.setForeground(Color.RED);
            clearFields();
            return;
        }
        //checks if email entered contains .com but its moc. since prompted to enter backwards
        if (!enteredEmail.contains("moc."))
        {
            messageLabel.setText("Email does not contain .com");
            messageLabel.setForeground(Color.RED);
            clearFields();
            return;
        }
        //reverses their reversed email and stores it regularly
        String correctEmail = email.reverseEmail(enteredEmail);

        //saves all user info
        account.setName(name);
        account.setEmail(correctEmail);
        account.setPassword(enteredPassword);
        account.setSecurityAnswer(answer);

        //if account successfully created display
        messageLabel.setText("Account successfully created!");
        messageLabel.setForeground(Color.GREEN);

        //passes signup screen window and user info to login screen
        LogInScreen login = new LogInScreen(frame, account);

        //switches from sign up to login screen
        frame.setContentPane(login);
        frame.repaint();
    }

    //clears all fields (for incorrect entries)
    private void clearFields()
    {
        nameField.setText("");
        emailField.setText("");
        passwordField.setText("");
        confirmField.setText("");
        answerField.setText("");
    }
}