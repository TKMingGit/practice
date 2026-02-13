package com.tkming.practice.design.ObserverPattern;

/**
 * @author 赵明
 * @version 1.0
 * @date 2026/2/10 20:42
 */
public class ObserverTest {
    public static void main(String[] args) {
        Subject subject = new Subject();
        BinaryObserver binaryWatcher = new BinaryObserver(subject);
        OctalObserver octalWatcher = new OctalObserver(subject);
        HexObserver hexWatcher = new HexObserver(subject);

        System.out.println("First state change: 15");
        subject.setState(15);

        System.out.println("Second state change: 10");
        subject.setState(10);
    }
}
