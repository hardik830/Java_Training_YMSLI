public class ArrayCopy {
    public static int[] copyOf(int[] array) {
        int[] copy = new int[array.length];
        for (int i = 0; i < array.length; i++) {
            copy[i] = array[i];
        }
        return copy;
    }

    public static void main(String[] args) {
        int[] original = {1, 2, 3, 4, 5};
        int[] copied = copyOf(original);
        System.out.println("Original Array: ");
        for (int num : original) {
            System.out.print(num + " ");
        }
        System.out.println();
        copied[0] = 99;
        System.out.println("After modifying copy:");
        System.out.println("Original: ");
        for (int num : original) {
            System.out.print(num + " ");
        }
        System.out.println();
        System.out.println("Copied: ");
        for (int num : copied) {
            System.out.print(num + " ");
        }
        System.out.println();
    }
}