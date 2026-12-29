public class Email
{
    //puts the reversed email back in order for check on login screen
    public String reverseEmail(String email)
    {
        String reversed = "";

        for (int i = email.length() - 1; i >= 0; i--)
        {
            reversed = reversed + email.charAt(i);
        }
        return reversed;
    }
    //checks the eamil to see if matches
    public boolean checkEmail(String enteredEmail, String savedEmail)
    {
        if (enteredEmail.equals(savedEmail))
        {
            return true;
        }
        else
        {
            return false;
        }
    }
}