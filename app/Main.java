public class Main {

    static void main(String[] args){

        short sum = 0;
        for (short i = 1; i <= 6 ; i++) {
            sum += i;
            System.out.printf("%d) Num is %d, sum is %d\n", i, i, sum);
        }

        System.out.println("--------------------------------");
        System.out.println("Sum of numbers is " + sum);
    }
}
