import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class ListPerformanceTest {
    public static void main(String[] args) {
        int size = 100000;

        System.out.println("Количество элементов: " + size);

        testAddToEnd(size);
        testAddToBeginning(size);
        testRandomAccess(size);
        testRemoveFromBeginning(size);
    }

    public static void testAddToEnd(int size) {
        List<Integer> arrayList = new ArrayList<>();
        List<Integer> linkedList = new LinkedList<>();

        long startTime = System.nanoTime();
        for (int i = 0; i < size; i++) {
            arrayList.add(i);
        }
        long arrayListTime = System.nanoTime() - startTime;

        startTime = System.nanoTime();
        for (int i = 0; i < size; i++) {
            linkedList.add(i);
        }
        long linkedListTime = System.nanoTime() - startTime;

        System.out.println("Добавление в конец:");
        System.out.println("ArrayList: " + arrayListTime / 1000000 + " мс");
        System.out.println("LinkedList: " + linkedListTime / 1000000 + " мс");
    }

    public static void testAddToBeginning(int size) {
        List<Integer> arrayList = new ArrayList<>();
        List<Integer> linkedList = new LinkedList<>();

        long startTime = System.nanoTime();
        for (int i = 0; i < size; i++) {
            arrayList.add(0, i);
        }
        long arrayListTime = System.nanoTime() - startTime;

        startTime = System.nanoTime();
        for (int i = 0; i < size; i++) {
            linkedList.add(0, i);
        }
        long linkedListTime = System.nanoTime() - startTime;

        System.out.println("Добавление в начало:");
        System.out.println("ArrayList: " + arrayListTime / 1000000 + " мс");
        System.out.println("LinkedList: " + linkedListTime / 1000000 + " мс");
    }

    public static void testRandomAccess(int size) {
        List<Integer> arrayList = new ArrayList<>();
        List<Integer> linkedList = new LinkedList<>();

        for (int i = 0; i < size; i++) {
            arrayList.add(i);
            linkedList.add(i);
        }

        long startTime = System.nanoTime();
        for (int i = 0; i < size; i++) {
            arrayList.get(i);
        }
        long arrayListTime = System.nanoTime() - startTime;

        startTime = System.nanoTime();
        for (int i = 0; i < size; i++) {
            linkedList.get(i);
        }
        long linkedListTime = System.nanoTime() - startTime;

        System.out.println("Доступ по индексу:");
        System.out.println("ArrayList: " + arrayListTime / 1000000 + " мс");
        System.out.println("LinkedList: " + linkedListTime / 1000000 + " мс");
    }

    public static void testRemoveFromBeginning(int size) {
        List<Integer> arrayList = new ArrayList<>();
        List<Integer> linkedList = new LinkedList<>();

        for (int i = 0; i < size; i++) {
            arrayList.add(i);
            linkedList.add(i);
        }

        long startTime = System.nanoTime();
        while (!arrayList.isEmpty()) {
            arrayList.remove(0);
        }
        long arrayListTime = System.nanoTime() - startTime;

        startTime = System.nanoTime();
        while (!linkedList.isEmpty()) {
            linkedList.remove(0);
        }
        long linkedListTime = System.nanoTime() - startTime;

        System.out.println("Удаление из начала:");
        System.out.println("ArrayList: " + arrayListTime / 1000000 + " мс");
        System.out.println("LinkedList: " + linkedListTime / 1000000 + " мс");
    }
}