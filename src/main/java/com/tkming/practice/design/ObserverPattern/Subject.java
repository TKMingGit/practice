package com.tkming.practice.design.ObserverPattern;

import java.util.ArrayList;
import java.util.List;

/**
 * @author 赵明
 * @version 1.0
 * @date 2026/2/10 20:31
 */
public class Subject {
    private int state;
    private final List<Observer> observers = new ArrayList<>();

    public void addWatchers(Observer observer) {
        this.observers.add(observer);
    }

    public void setState(int state) {
        this.state = state;
        observers.forEach(Observer::convert);
    }

    public int getState() {
        return state;
    }
}
