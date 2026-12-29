public class SecurityQuestion
{
    private String question;

    public SecurityQuestion()
    {
        question = "haWt sI uYoR AVfreToi MaeG?"; //security question for user
    }

    public String getQuestion()
    {
        return question;
    }
    //check if security answer is same as set from sign in
    public boolean checkAnswer(String enteredAnswer, String savedAnswer)
    {
        if (enteredAnswer.equalsIgnoreCase(savedAnswer))
        {
            return true;
        }
        else
        {
            return false;
        }
    }
}