private void findIndexPositionOfElement() {
		String[] fruits = {"apple","cherry","orange","blueberry","muskmelon"};
		  //                0       1        2          3           4 
		String target = "watermelon";
		int index = -1;
		
		for(int i = 0; i < fruits.length; i++) {
			if(fruits[i].equals(target)) { // equals of watermelon
				index = i;
				break;
			}
		}
		System.out.println("index of " + target + ": " + index);
		
	}

	private void searchingArray() {
		String[] names = {"thor","loki","captain","ironman","hulk"};
		  //                0       1       2          3       4 
		String key = "loki";
		int present = 0;
		
		for(int i = 0; i < names.length; i++) {
			if(key.equals(names[i])) {  //loki == loki
				System.out.println(names[i] + " is present");
				present = 1;
				break;                      //time complexity O(n)
			}
		}
		if(present == 0) {
			System.out.println(key + " not present");
		}
		
	}

	private void findCommonElements() {
		int[] arr1 = {1, 2, 3, 4};
		int[] arr2 = {3, 5, 4, 6};
		
		for(int i : arr1) {
			for(int j: arr2) {
				if(i == j) {
					System.out.println(i + " ");
				}
			}
		}
		
	}