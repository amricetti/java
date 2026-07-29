package com.amricetti.patterns.observer;

public interface Observer<T> {
    void onUpdate(T data);
}
