import java.time.LocalDate; //looked up how to implement this gets current date

public class DayOfMonth
{
    private int currentDay;
    private int actualDay;

    public DayOfMonth()
    {
        currentDay = 1; //counter starts at 1
        actualDay = LocalDate.now().getDayOfMonth(); //sets actualDay variable equal to current day
    }

    public int getCurrentDay()
    {
        return currentDay;
    }

    public void increaseDay()
    {
        currentDay = currentDay + 3; //user clicks button to increase by 3

        if (currentDay > 33) //chose 33 so when increase by 3 it doesn't reset if trying to get to 31
        {
            currentDay = currentDay - 31; //if you go over 33 it resets
        }
    }

    public void decreaseDay()
    {
        currentDay = currentDay - 1; //user clicks button to decrease by 1

        if (currentDay < 1)
        {
            currentDay = 31; //if you go under 1 day resets to 31
        }
    }

    //checks if day entered matches real day
    public boolean checkDay()
    {
        if (currentDay == actualDay)
        {
            return true;
        }
        else
        {
            return false;
        }
    }
}