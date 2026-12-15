import java.util.*;

class Main {
    public static void main(String [] args) {
        Scanner Inp =  new Scanner(System.in);
        System.out.print("Enter the length of Array: ");
        int len = Inp.nextInt();

        int arr[] = new int[len];
        for(int i=0; i<len; i++){
            System.out.print("Enter array["+(i+1)+"] value: ");
            arr[i] = Inp.nextInt(); 
        }

        Arrays.sort(arr);
        
        System.out.print("Enter the Target Element to search :");
        int target = Inp.nextInt();
        
        int steps = 0;
        int left = 0;
        int right = len-1;
        boolean flag = false;
        
        while (left <= right){
            steps += 1;
            int mid = (left + right) / 2;
            if(arr[mid] == target){
                System.out.println("Element found at index " + mid + "\n Steps taken: "+ steps);
                flag = true;
                break;
            } else if(arr[mid] < target){
                left = mid + 1;
            } else {
                right = mid + 1;
            }
        }

        if(!flag){
            System.out.println("Element not found! \n Steps taken: "+ steps);
        }
        Inp.close();
    }
    // Simple Method
    // public static int binarySearch(int[] arr, int target) {
    //     int low = 0;
    //     int high = arr.length - 1;
    //     while (low <= high) {
    //         int mid = low + (high - low) / 2;
    //         if (arr[mid] == target) {
    //             return mid;
    //         } else if (arr[mid] < target) {
    //             low = mid + 1;
    //         } else {
    //             high = mid - 1;
    //         }
    //     }
    //     return -1;
    // }
    // public static void main(String[] args) {
    //     int[] numbers = {2, 5, 8, 12, 16, 23, 38, 56, 72, 91};
    //     int index = binarySearch(numbers, 72);
    //     System.out.println("Element found at index: " + index);
    // }
}