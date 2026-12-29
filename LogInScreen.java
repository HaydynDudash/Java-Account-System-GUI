import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

public class LogInScreen extends JPanel
{
    //all instance variables login class used
    private JFrame frame;
    private Account account;

    private JTextField emailField;
    private JPasswordField passwordField; //had to look this up sets password as typing so you cant see
    private JTextField answerField;
    private JTextField captchaField;

    private JLabel messageLabel;
    private JLabel captchaLabel;
    private JLabel dayLabel;
    private JLabel nameLabel;

    private JButton yesButton;
    private JButton noButton;

    private Email email;
    private Password password;
    private Captcha captcha;
    private SecurityQuestion securityQuestion;
    private DayOfMonth day;
    private Name name;

    private String displayedName;

    private boolean correctName;
    private boolean correctDay;

    public LogInScreen(JFrame frame, Account account)
    {
        this.frame = frame;
        this.account = account;

        //creates all new objects for their methods
        email = new Email();
        password = new Password();
        captcha = new Captcha();
        securityQuestion = new SecurityQuestion();
        day = new DayOfMonth();
        name = new Name();

        //set as false
        correctName = false;
        correctDay = false;

        setLayout(new GridLayout(0, 1));

        JLabel title = new JLabel("Login", JLabel.CENTER); //displays main text for login screen centered

        //creates all new fields for entries
        emailField = new JTextField();
        passwordField = new JPasswordField(); //had to look this up so you cant see password
        answerField = new JTextField();
        captchaField = new JTextField();

        messageLabel = new JLabel(" ", JLabel.CENTER); //for display messages

        add(title); //adds title to panel

        //prompts all users to enter info and adds it to frame
        add(new JLabel("Email:"));
        add(emailField);

        add(new JLabel("Password:"));
        add(passwordField);

        add(new JLabel(securityQuestion.getQuestion()));
        add(answerField);

        captchaLabel = new JLabel(captcha.createCaptcha()); //creates captcha randomly
        add(new JLabel("Enter the CAPTCHA:")); //adds label instruction
        captchaLabel.setFont(new Font("Arial", Font.PLAIN, 9)); // set as regular but make very small
        captchaLabel.setForeground(new Color(210, 210, 210)); // color that almost matches w backrouond
        captchaLabel.setHorizontalAlignment(JLabel.RIGHT); // hide on the right
        add(captchaLabel);
        add(captchaField); //adds field to enter captcha

        //set up for generating new captcha code
        JButton newCaptchaButton = new JButton("New CAPTCHA");
        add(newCaptchaButton);

        //listens for new captcha click and sets new captcha
        newCaptchaButton.addActionListener(new ActionListener()
        {
            public void actionPerformed(ActionEvent e)
            {
                captchaLabel.setText(captcha.createCaptcha());
            }
        });

        add(new JLabel("What day of the month is it?")); //prompt user for day

        //prompts user to adjust day to match current day
        dayLabel = new JLabel("Adjust the number until you reach today's date.", JLabel.CENTER);
        add(dayLabel);

        JButton increaseButton = new JButton("+3"); //increase day by 3
        JButton decreaseButton = new JButton("-1"); //decrease day by 1

        //adds buttons to panel
        add(increaseButton);
        add(decreaseButton);

        //action listener for increase clicks then calls method from day
        increaseButton.addActionListener(new ActionListener()
        {
            public void actionPerformed(ActionEvent e)
            {
                day.increaseDay();
                dayLabel.setText("Day: " + day.getCurrentDay());
            }
        });
        //action listener for decrease clicks then calls method from day
        decreaseButton.addActionListener(new ActionListener()
        {
            public void actionPerformed(ActionEvent e)
            {
                day.decreaseDay();
                dayLabel.setText("Day: " + day.getCurrentDay());
            }
        });
        //asks user if this is their nme
        add(new JLabel("Is this your name?"));


        displayedName = name.getRandomName(account.getName());

        //displays random name using method from name
        nameLabel = new JLabel(displayedName, JLabel.CENTER);
        add(nameLabel); //add to panel

        //create buttons for question and add to panel
        yesButton = new JButton("Yes");
        noButton = new JButton("No");

        add(yesButton);
        add(noButton);

        //action listener for clicking yes
        yesButton.addActionListener(new ActionListener()
        {
            public void actionPerformed(ActionEvent e)
            {
                //if the name matches
                if (displayedName.equals(account.getName()))
                {
                    correctName = true;
                    nameLabel.setText("Name confirmed!");
                    nameLabel.setForeground(Color.GREEN);
                }
                //if name doesn't match and you said yes
                else
                {
                    messageLabel.setText("Wrong! That is not your name.");
                    messageLabel.setForeground(Color.RED);
                }
            }
        });
        //action listener for clicking no
        noButton.addActionListener(new ActionListener()
        {
            public void actionPerformed(ActionEvent e)
            {
                //if name isn't name you entered
                if (correctName == false)
                {
                    //generate new name and display
                    displayedName = name.getRandomName(account.getName());
                    nameLabel.setText(displayedName);
                }
            }
        });
        //label where messages appear
        add(messageLabel);

        //creates ten different log in buttons and sets correct one randomly
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(2, 5)); //sets up with 2 rows 5 col

        Random rand = new Random();
        int correctButton = rand.nextInt(10) + 1; //correct button is random starting from 1 to 10

        for (int i = 1; i <= 10; i++)
        {
            JButton loginButton = new JButton("Login " + i); //creates buttons with number

            int buttonNumber = i; //for listener

            //listens for clicking log in buttons
            loginButton.addActionListener(new ActionListener()
            {
                public void actionPerformed(ActionEvent e)
                {
                    if (buttonNumber == correctButton) //if you click right button
                    {
                        checkLogin(); //run
                    }
                    //if you click wrong button display message
                    else
                    {
                        messageLabel.setText("Wrong login button!");
                        messageLabel.setForeground(Color.RED);
                    }
                }
            });

            buttonPanel.add(loginButton); //adds all login buttons in panel
        }

        add(buttonPanel); //adds that button panel to log in panel
    }

    private void checkLogin()
    {
        //gets all entries
        String enteredEmail = emailField.getText();
        boolean hasCom = enteredEmail.contains(".com"); //this is my check for if it has .com (kinda verifies it's a email)
        String enteredPassword = new String(passwordField.getPassword());
        String enteredAnswer = answerField.getText();
        String enteredCaptcha = captchaField.getText();

        //checks all entries to see if they match with signup screen and stores true or false
        boolean emailCorrect = email.checkEmail(enteredEmail, account.getEmail()) && hasCom;
        boolean passwordCorrect = password.checkLoginPassword(enteredPassword, account.getPassword());
        boolean answerCorrect = securityQuestion.checkAnswer(enteredAnswer, account.getSecurityAnswer());

        //made in class so do not need to call from account
        boolean captchaCorrect = captcha.checkCaptcha(enteredCaptcha);

        //checks day using day method check
        correctDay = day.checkDay();

        //if they all match and are correct
        if (emailCorrect && passwordCorrect && answerCorrect && captchaCorrect && correctDay && correctName)
        {
            //display this message
            messageLabel.setText("Login successful!");
            messageLabel.setForeground(Color.GREEN);
        }
        else
        {
            //if not right display these
            messageLabel.setText("Login failed! Check all fields.");
            messageLabel.setForeground(Color.RED);
        }
    }
}