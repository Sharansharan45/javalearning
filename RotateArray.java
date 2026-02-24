public class RotateArray {

    public static void main(String[] args) {

        RotateArray obj = new RotateArray();   
        obj.rotate();                          
    }

    public void rotate() {

        int[] arr = {5, 2, 8, 1, 9};
        int n = arr.length;
        int rotate = 2;

        // rotate one by one
        for (int r = 1; r <= rotate; r++) {

            int temp = arr[n - 1];   

            for (int i = n - 1; i > 0; i--) {
                arr[i] = arr[i - 1];  
            }

            arr[0] = temp; 
        }

        // print result
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
}
