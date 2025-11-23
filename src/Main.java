public class Main {


    // SELECTION SORT - search through an array and keep track of the minimum value during each iteration.
    // At the end kf each iteration we swap variables.

    // Quadratic time O(n^2)
    // Small dataset  : ok
    // Large dataset : BAD

    static void main(String[] args) {

        int[] array = {8,1,7,0,4,6,3,5,9,2};

        selectionSort(array);

        for(int i : array){
            System.out.print(i);
        }
    }
    private static void selectionSort(int[] array) {

        for(int i = 0; i < array.length - 1; i++) {
            int min = i;
            for(int j = i + 1; j < array.length; j++) {
                if (array [min] > array [j]){            // descending order = swap > for <
                    min = j;
                }
            }
            int temp = array[i];
            array[i]= array[min];
            array[min] = temp;
        }
    }
}
