import java.util.Random;

public class Captcha
{
    private String captchaText;
    private Random rand; //keep random private field

    public Captcha()
    {
        rand = new Random();
        captchaText = "";
    }

    //creates a captcha code randomly out of all letters and numbers
    public String createCaptcha()
    {
        String characters = "ABCDEFGHJKLMNPQRSTUVWXYZ123456789";
        captchaText = "";

        for (int i = 0; i < 4; i++)
        {
            int choice = rand.nextInt(characters.length()); // chooses random char from string
            captchaText = captchaText + characters.charAt(choice); //creates 5 digit captcha
        }

        return captchaText; //returning captcha
    }
    //checks captcha to see if it matches
    public boolean checkCaptcha(String enteredCaptcha)
    {
        if (enteredCaptcha.equalsIgnoreCase(captchaText))
        {
            return true;
        }
        else
        {
            return false;
        }
    }
}