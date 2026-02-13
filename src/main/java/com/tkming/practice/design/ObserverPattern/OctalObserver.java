package com.tkming.practice.design.ObserverPattern;

/**
 * @author 赵明
 * @version 1.0
 * @date 2026/2/10 20:32
 */
public class OctalObserver extends Observer {
    public OctalObserver(Subject subject) {
        this.subject = subject;
        this.subject.addWatchers(this);
    }

    @Override
    public void convert() {
        System.out.println("Octal String：" + Integer.toOctalString(subject.getState()));
    }
}
