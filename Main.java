package javaPack;

public class Main
{
    public static void main(String[] args)
    {
        DigitSummarizer ds = new DigitSummarizer();

        int n = 621;

        System.out.println("Number: " + n);
        System.out.println("Digital Root: " + ds.digitalRoot(n));
        System.out.println("Contains Root: " + ds.containsRoot(n));
    }
}