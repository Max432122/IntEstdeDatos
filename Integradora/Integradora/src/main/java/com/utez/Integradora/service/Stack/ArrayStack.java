package com.utez.Integradora.service.Stack;

public class ArrayStack<T> {
    private T[] data;
    private int top;

    @SuppressWarnings("unchecked")
    public ArrayStack(int capacity) {
        data = (T[]) new Object[capacity];
        top = -1;
    }

    public void push(T value) {
        data[++top] = value;
    }

    public T pop() {
        return data[top--];
    }

    public boolean isEmpty() {
        return top == -1;
    }
}
