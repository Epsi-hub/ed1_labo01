package ed.lab;

import java.util.Random;

public class SortingAlgorithms {

    public static <T extends Comparable<T>> void highPivotQuickSort(T[] array) {
        if (array == null || array.length == 0) {
            return;
        }
        highPivotQuickSort(array, 0, array.length - 1);
    }

    public static <T extends Comparable<T>> void highPivotQuickSort(T[] array, int low, int high) {
        if (low < high) {
            T pivot = array[high];
            int i = low - 1;

            for (int j = low; j < high; j++) {
                if (array[j].compareTo(pivot) <= 0) {
                    i++;
                    swap(array, i, j);
                }
            }

            int FinalPivot = i + 1;
            swap(array, i + 1, high);
            highPivotQuickSort(array, low, FinalPivot - 1);
            highPivotQuickSort(array, FinalPivot + 1, high);
        }
    }

    public static <T extends Comparable<T>> void lowPivotQuickSort(T[] array) {
        if (array == null || array.length == 0) return;
        lowPivotQuickSort(array, 0, array.length - 1);
    }

    public static <T extends Comparable<T>> void lowPivotQuickSort(T[] array, int low, int high) {
        if (low < high) {
            T pivot = array[low];
            int i = high + 1;

            for (int j = high; j > low; j--) {
                if (array[j].compareTo(pivot) >= 0) {
                    i--;
                    swap(array, i, j);
                }
            }
            swap(array, i - 1, low);
            int finalPivot = i - 1;
            lowPivotQuickSort(array, low, finalPivot - 1);
            lowPivotQuickSort(array, finalPivot + 1, high);
        }
    }

    public static <T extends Comparable<T>> void randomPivotQuickSort(T[] array) {
        if (array == null || array.length == 0) return;
        randomPivotQuickSort(array, 0, array.length - 1);
    }

    private static <T extends Comparable<T>> void randomPivotQuickSort(T[] array, int low, int high) {
        if (low < high) {
            Random rand = new Random();
            int randomPivotIndex = low + rand.nextInt(high - low + 1);
            T pivot = array[randomPivotIndex];

            swap(array, randomPivotIndex, high);

            int i = low - 1;

            for (int j = low; j < high; j++) {
                if (array[j].compareTo(pivot) <= 0) {
                    i++;
                    swap(array, i, j);
                }
            }
            swap(array, i + 1, high);
            int pivotIndex = i + 1;
            randomPivotQuickSort(array, low, pivotIndex - 1);
            randomPivotQuickSort(array, pivotIndex + 1, high);
        }
    }

    private static <T> void swap(T[] array, int i, int j) {
        T temp = array[i];
        array[i] = array[j];
        array[j] = temp;
    }
}