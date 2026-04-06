package com.bobocode;

/**
 * {@link LinkedList} is a list implementation that is based on singly linked generic nodes. A node is implemented as
 * inner static class {@link Node<T>}. In order to keep track on nodes, {@link LinkedList} keeps a reference to a head node.
 *
 * @param <T> generic type parameter
 */
public class LinkedList<T> implements List<T> {

    private Node<T> head;
    /**
     * This method creates a list of provided elements
     *
     * @param elements elements to add
     * @param <T>      generic type
     * @return a new list of elements the were passed as method parameters
     */
    public static <T> List<T> of(T... elements) {
        LinkedList<T> list = new LinkedList<>();

        if (elements != null) {
            for (T element : elements) {
                list.add(element);
            }
        }
        return list;
    }

    /**
     * Adds an element to the end of the list
     *
     * @param element element to add
     */
    @Override
    public void add(T element) {
        Node<T> newNode = new Node<>(element);

        if (head == null) {
            head = newNode;
        } else {
            Node<T> current = head;

            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }
    }

    /**
     * Adds a new element to the specific position in the list. In case provided index in out of the list bounds it
     * throws {@link IndexOutOfBoundsException}
     *
     * @param index   an index of new element
     * @param element element to add
     */
    @Override
    public void add(int index, T element) {
        if (index < 0) throw new IndexOutOfBoundsException();
        Node<T> newNode = new Node<>(element);

        if (index == 0) {
            newNode.next = head;
            head = newNode;
            return;
        }
        Node<T> current = head;
        int counter = 0;

        while (current != null && counter < index - 1) {
            current = current.next;
            counter++;
        }
        if (current == null) throw new IndexOutOfBoundsException();

        newNode.next = current.next;
        current.next = newNode;
    }

    /**
     * Changes the value of an list element at specific position. In case provided index in out of the list bounds it
     * throws {@link IndexOutOfBoundsException}
     *
     * @param index   an position of element to change
     * @param element a new element value
     */
    @Override
    public void set(int index, T element) {
        if (index < 0) throw new IndexOutOfBoundsException();

        Node<T> current = head;
        int counter = 0;

        while (current != null && counter < index) {
            current = current.next;
            counter++;
        }
        if (current == null) throw new IndexOutOfBoundsException();
        current.element = element;

    }

    /**
     * Retrieves an elements by its position index. In case provided index in out of the list bounds it
     * throws {@link IndexOutOfBoundsException}
     *
     * @param index element index
     * @return an element value
     */
    @Override
    public T get(int index) {
        if (index < 0) throw new IndexOutOfBoundsException();
        Node<T> current = head;
        int counter = 0;

        while (current != null && counter < index) {
            current = current.next;
            counter++;
        }
        if (current == null) throw new IndexOutOfBoundsException();
        return current.element;
    }

    /**
     * Removes an elements by its position index. In case provided index in out of the list bounds it
     * throws {@link IndexOutOfBoundsException}
     *
     * @param index element index
     */
    @Override
    public void remove(int index) {
        if (index < 0) throw new IndexOutOfBoundsException();
        if (head == null) throw new IndexOutOfBoundsException();
        if (index == 0) {
            head = head.next;
            return;
        }
        Node<T> current = head;
        int counter = 0;

        while (current != null && counter < index - 1) {
            current = current.next;
            counter++;
        }
        if (current == null || current.next == null) throw new IndexOutOfBoundsException();
        current.next = current.next.next;
    }


    /**
     * Checks if a specific exists in he list
     *
     * @return {@code true} if element exist, {@code false} otherwise
     */
    @Override
    public boolean contains(T element) {
        Node<T> current = head;
        while (current != null) {
            if (element == null && current.element == null) return true;
            else if (element != null && element.equals(current.element)) return true;
            current = current.next;
        }
        return false;
    }

    /**
     * Checks if a list is empty
     *
     * @return {@code true} if list is empty, {@code false} otherwise
     */
    @Override
    public boolean isEmpty() {
        return head == null;
    }

    /**
     * Returns the number of elements in the list
     *
     * @return number of elements
     */
    @Override
    public int size() {
        int size = 0;
        Node<T> current = head;

        while (current != null) {
            current = current.next;
            size++;
        }
        return size;
    }

    /**
     * Removes all list elements
     */
    @Override
    public void clear() {
        head = null;
    }
    static class Node<T> {
        T element;
        Node<T> next;

        public Node(T element) {
            this.element = element;
        }
    }
}
