public class Dice {

    private static Dice dice;
    private Dice(){

    }
    public static Dice getDiceInstance()
    {
        if(dice == null)
        {
            dice = new Dice();
        }
        return dice;
    }

    public int roll()
    {
        return (int)(Math.random() * 6) + 1;
    }
}

