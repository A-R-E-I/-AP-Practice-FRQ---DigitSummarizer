package javaPack;

public class DigitSummarizer
{
    public int digitalRoot(int n)
    {
        while (n >= 10) {
            n = digitSum(n);
        }
        return n;
    }

    public boolean containsRoot(int n)
    {
        int root = digitalRoot(n);

        int temp = n;
        while (temp > 0) {
            if (temp % 10 == root) 
            {
                return true;
            }
            temp /= 10;//learned this from online
        }
        return false;
    }

    public int digitSum(int n)
    {
        int sum = 0;
        while (n > 0) {
            sum += n % 10;
            n /= 10;
        }
        return sum;
    }
}
