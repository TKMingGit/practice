package com.tkming.practice.design.ObserverPattern;

/**
 * @author 赵明
 * @version 1.0
 * @date 2026/2/10 20:33
 */
public class BinaryObserver extends Observer {

    public BinaryObserver(Subject subject) {
        this.subject = subject;
        this.subject.addWatchers(this);
    }

    @Override
    public void convert() {
        System.out.println("Binary String：" + Integer.toBinaryString(subject.getState()));
    }
}
