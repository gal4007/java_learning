package oop.num7;

public class DigitProgression extends Progression{
    protected long second;
    protected long prev;

    DigitProgression(){
        first = 2;
        second = 3;
        prev = 0;
    }

    DigitProgression(long number1, long number2){
        first = number1;
        second = number2;
        prev = 0;
    }

    @Override
    protected long firstValue() {
        cur = first;
        prev = 0;

        return cur;
    }

    private long digitsSum(long n){
        long sum = 0;

        while (n > 0){
            sum += n%10;

            n /=10;
        }
        return sum;
    }

    @Override
    protected long nextValue() {
        if(prev == 0){
            prev = first;
            cur = second;
            return cur;
        }
        else {
            long a = digitsSum(prev);
            long b = digitsSum(cur);

            prev = cur;
            cur = a + b;

            return cur;
        }
    }
}
