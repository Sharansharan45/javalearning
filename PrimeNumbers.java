public class PrimeNumbers {

    public static void main(String[] args) {

        PrimeNumbers pn = new PrimeNumbers();  
        pn.printPrimes();                     
    }

    public void printPrimes() { 

        int count = 0;
        int num = 2;

        while (count < 10) {

            boolean isPrime = true;

            for (int i = 2; i <= num / 2; i++) {
                if (num % i == 0) {
                    isPrime = false;
                    break;
                }
            }

            if (isPrime) {
                System.out.print(num + " ");
                count++;
            }

            num++;
        }
    }
}
