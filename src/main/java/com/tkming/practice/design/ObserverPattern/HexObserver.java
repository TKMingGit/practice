package com.tkming.practice.design.ObserverPattern;

/**
 * @author 赵明
 * @version 1.0
 * @date 2026/2/10 20:33
 */
public class HexObserver extends Observer {

    public HexObserver(Subject subject) {
        this.subject = subject;
        this.subject.addWatchers(this);
    }

    @Override
    public void convert() {
        System.out.println("Hex String：" + Integer.toHexString(subject.getState()).toUpperCase());
    }
}
