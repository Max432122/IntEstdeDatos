package com.utez.Integradora.service.List;

import java.lang.reflect.Array;

public class SingleLinkedList<T> {
    private Node<T> head;
    private int size;

    public SingleLinkedList() {
        this.head = null;
        this.size = 0;
    }

    public void add(T data) {
        Node<T> newNode = new Node<>(data);
        if (head == null) {
            head = newNode;
            size++;
            return;
        }
        Node<T> current = head;
        while (current.next != null) {
            current = current.next;
        }
        current.next = newNode;
        size++;
    }

    public T getById(Long id) {
        Node<T> current = head;
        while (current != null) {
            try {
                Long currentId = (Long) current.objeto.getClass().getMethod("getId").invoke(current.objeto);
                if (currentId.equals(id)) {
                    return current.objeto;
                }
            } catch (Exception e) {
                return null;
            }
            current = current.next;
        }
        return null;
    }

    public T[] toArray(Class<T> clazz) {
        @SuppressWarnings("unchecked")
        T[] array = (T[]) Array.newInstance(clazz, size);
        Node<T> current = head;
        int i = 0;
        while (current != null) {
            array[i++] = current.objeto;
            current = current.next;
        }
        return array;
    }
}
