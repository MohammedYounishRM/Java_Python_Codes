import java.util.Scanner;

class Main {
    public static void main(String [] args) {
        
        Scanner inp = new Scanner(System.in);
        System.out.print("Enter the length of Array: ");
        int len = inp.nextInt();
        int arr[] = new int[len];

        for(int i=0; i<len; i++){
            System.out.print("Enter array["+(i+1)+"] value: ");
            arr[i] = inp.nextInt(); 
        }

        System.out.print("Enter the Target Element to search :");
        int target = inp.nextInt();
        int steps = 0;
        boolean flag = false;

        for(int j=0; j<len; j++){
            steps += 1;
            if(arr[j] == target){
                System.out.println("The element "+ target + " found at index "+ j + "\nSteps taken: " + steps);
                flag = true;
                break;
            }
        }

        if(!flag) {
            System.out.println("Target element is not found! \n Steps taken: "+ steps);
        }
        inp.close();
    }

    // Simple Method
    
    // public static int linearSearch(int[] arr, int target) {
    //     for (int i = 0; i < arr.length; i++) {
    //         if (arr[i] == target) {
    //             return i;
    //         }
    //     }
    //     return -1;
    // }

    // public static void main(String[] args) {
    //     int[] numbers = {45, 56, 10, 92, 05};
    //     int target = 92;
    //     int resultIndex = linearSearch(numbers, target);
    //     if (resultIndex != -1) {
    //         System.out.println("Element found at index: " + resultIndex);
    //     } else {
    //         System.out.println("Element not found in the array.");
    //     }
    // }
}

// Time Complexity = O(n);