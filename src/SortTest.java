import BubbleSort.BubbleSort;
import SelectionSort.SelectionSort;

class SortTest {
    public static void main(String[] args) {
        int[] array = {64, 25, 12, 22, 11};


        BubbleSort bubbleSort = new BubbleSort();
        int[] bubbleSortedArray = array.clone();
        bubbleSort.sort(bubbleSortedArray);
        System.out.println("Bubble Sorted Array:");
        printArray(bubbleSortedArray);


        SelectionSort selectionSort = new SelectionSort();
        int[] selectionSortedArray = array.clone();
        selectionSort.sort(selectionSortedArray);
        System.out.println("Selection Sorted Array:");
        printArray(selectionSortedArray);
    }

    // Helper method to print the array
    private static void printArray(int[] array) {
        for (int value : array) {
            System.out.print(value + " ");
        }
        System.out.println();
    }
}

