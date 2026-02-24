public void binarySearch() {

    int[] number = {10, 20, 30, 40, 52};
    //               0   1   2   3   4

    int key = 400;
    int min = 0;
    int max = number.length - 1;

    while (min <= max) {

        int mid = (min + max) / 2;

        if (key == number[mid]) {
            System.out.println("Yes, number present: " + key);
            return;   // stop method immediately
        }
        else if (key < number[mid]) {
            max = mid - 1;   // remove "int"
        }
        else {
            min = mid + 1;   // remove "int"
        }
    }

    System.out.println("Not present");
}