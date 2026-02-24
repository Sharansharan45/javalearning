public class findPrimeNumber {

    public static void main(String[] args) {

        findPrimeNumber obj = new findPrimeNumber();
        obj.findPrimeNumber();
		obj.findPrimeNumber1();
        obj.findDuplicateElements();
    }

    private void findPrimeNumber() {
        int num = 7;
        int div = 2;
        boolean prime = true;

        while(div < num) {
            if(num % div == 0) {
                System.out.println(num + " not a prime number");
                prime = false;
                break;
            }
            div++;
        }

        if(prime == true) {
            System.out.println(num + " is a prime");
        }
    }
	
    private void findPrimeNumber1() {

    int num = 10;
    boolean prime = true;

    for(int div = 2; div < num; div++) {

        if(num % div == 0) {
            System.out.println(num + " not a prime number");
            prime = false;
            break;
        }
    }

    if(prime == true) {
        System.out.println(num + " is a prime");
    }
}
	

    private void findDuplicateElements() {
        int[] arr = {1, 3, 2, 3, 4, 1};

        System.out.println("Duplicate elements:");

        for(int i = 0; i < arr.length; i++) {
            for(int j = i + 1; j < arr.length; j++) {
                if(arr[i] == arr[j]) {
                    System.out.println(arr[i]);
                    break;
                }
            }
        }
    }
}