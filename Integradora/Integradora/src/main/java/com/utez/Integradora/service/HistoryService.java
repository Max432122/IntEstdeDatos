package com.utez.Integradora.service;

import com.utez.Integradora.model.HistoryAction;
import com.utez.Integradora.service.Stack.ArrayStack;

public class HistoryService {
    private ArrayStack<HistoryAction> stack = new ArrayStack<>(100);

    public void push(HistoryAction action) {
        stack.push(action);
    }

    public HistoryAction pop() {
        return stack.pop();
    }

    public boolean isEmpty() {
        return stack.isEmpty();
    }
}

