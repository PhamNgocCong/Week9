import java.util.Arrays;

interface Sorter {
    int[] sort(int[] arr);
}

class LegacySorter {
    public int[] quickSort(int[] arr) {
        int[] copy = Arrays.copyOf(arr, arr.length);
        Arrays.sort(copy);
        return copy;
    }
}

class SorterAdapter implements Sorter {
    @Override
    public int[] sort(int[] arr) {
        LegacySorter lib = new LegacySorter();
        return lib.quickSort(arr);
    }
}

public class Main {
    public static void main(String[] args) {
        Sorter sorter = new SorterAdapter();
        int[] data = {34, 7, 23, 32, 5, 62};

        int[] sorted = sorter.sort(data);
        System.out.println("Mảng sau khi sắp xếp: " + Arrays.toString(sorted));
    }
}
