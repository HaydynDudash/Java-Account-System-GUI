import java.util.Random;

public class Name
{
    private String[] names; //where random names are stored
    private Random rand; //keep random private

    public Name()
    {
        names = new String[4];
        names[0] = "Bob";
        names[1] = "Albert";
        names[2] = "Eugene";
        names[3] = "Chris";

        rand = new Random();
    }

    public String getRandomName(String actualName)
    {
        int choice = rand.nextInt(5); //randomly selects name that may not be yours

        if (choice == 4)
        {
            return actualName; //if random lands on the 5th choice which is your name
        }
        else
        {
            return names[choice]; //else return wherever the random ended up
        }
    }
}