import javax.swing.JFrame;
public class Main {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Extremely Difficult Account System");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 500);
        frame.setLocationRelativeTo(null);

        Account account = new Account(); //creates new account object
        SignUpScreen signUp = new SignUpScreen(frame, account); // saves user info into account and lets sign up use
        frame.add(signUp); //adds signup screen

        frame.setVisible(true);

}
}