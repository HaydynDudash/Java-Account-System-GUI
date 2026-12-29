public class Password
{
    public boolean checkPassword(String password)
    {
        int numberCount = 0; //initialized for checking 2 number requirement
        //checks to see if length is more than 10
        if (password.length() < 10)
        {
            return false;
        }

        for (int i = 0; i < password.length(); i++)
        {
            if (Character.isDigit(password.charAt(i)))
            {
                numberCount++; //if we come across digit store for check
            }
        }
        //check for digits
        if (numberCount >= 2)
        {
            return true;
        }
        else
        {
            return false;
        }
    }
    //confirm password for signup screen
    public boolean confirmPassword(String password, String confirm)
    {
        if (password.equals(confirm))
        {
            return true;
        }
        else
        {
            return false;
        }
    }
    //confirm password is same from signup screen to log in screen
    public boolean checkLoginPassword(String enteredPassword, String savedPassword)
    {
        if (enteredPassword.equals(savedPassword))
        {
            return true;
        }
        else
        {
            return false;
        }
    }
}