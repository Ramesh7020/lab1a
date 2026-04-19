package lab1a;

import java.util.*;

public class ListOperations {

    // 1. Adding elements
    static void addElements(List<String> list) {
        list.add("Apple");
        list.add("Banana");
        list.add("Orange");
        System.out.println("After adding elements: " + list);
    }

    // 2. Adding element at specific index
    static void addAtIndex(List<String> list) {
        list.add(1, "Mango");
        System.out.println("After adding at index 1: " + list);
    }

    // 3. Adding multiple elements
    static void addMultiple(List<String> list) {
        list.addAll(Arrays.asList("Grapes", "Pineapple"));
        System.out.println("After adding multiple: " + list);
    }

    // 4. Accessing elements
    static void accessElements(List<String> list) {
        System.out.println("Element at index 2: " + list.get(2));
    }

    // 5. Updating elements
    static void updateElement(List<String> list) {
        list.set(0, "Kiwi");
        System.out.println("After updating: " + list);
    }

    // 6. Removing elements
    static void removeElement(List<String> list) {
        list.remove("Banana");
        System.out.println("After removing Banana: " + list);
    }

    // 7. Searching elements
    static void searchElement(List<String> list) {
        System.out.println("Contains Apple? " + list.contains("Apple"));
    }

    // 8. List size
    static void listSize(List<String> list) {
        System.out.println("List size: " + list.size());
    }

    // 9. Iterating over list (for-each)
    static void iterateList(List<String> list) {
        System.out.print("Iterating (for-each): ");
        for (String item : list) {
            System.out.print(item + " ");
        }
        System.out.println();
    }

    // 10. Using Iterator
    static void useIterator(List<String> list) {
        System.out.print("Using Iterator: ");
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            System.out.print(it.next() + " ");
        }
        System.out.println();
    }

    // 11. Sorting
    static void sortList(List<String> list) {
        Collections.sort(list);
        System.out.println("After sorting: " + list);
    }

    // 12. Sublist
    static void subList(List<String> list) {
        System.out.println("Sublist (0 to 2): " + list.subList(0, 2));
    }

    // 13. Clearing the list
    static void clearList(List<String> list) {
        list.clear();
        System.out.println("After clearing: " + list);
    }

    public static void main(String[] args) {

        System.out.println("=== ArrayList Operations ===");
        List<String> arrayList = new ArrayList<>();
        performOperations(arrayList);

        System.out.println("\n=== LinkedList Operations ===");
        List<String> linkedList = new LinkedList<>();
        performOperations(linkedList);
    }

    // Common method to call all operations
    static void performOperations(List<String> list) {
        addElements(list);
        addAtIndex(list);
        addMultiple(list);
        accessElements(list);
        updateElement(list);
        removeElement(list);
        searchElement(list);
        listSize(list);
        iterateList(list);
        useIterator(list);
        sortList(list);
        subList(list);
        clearList(list);
    }
}