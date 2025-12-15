package com.utez.Integradora.service.List;

public class Node<T> {
    T objeto;
    Node<T> next;

    public Node(T objeto) {
        this.objeto = objeto;
        this.next = null;
    }
}

