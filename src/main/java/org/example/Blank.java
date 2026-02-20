package org.example;

public class Blank {
    int length;
    int width;

    int x;

    int y;

    int numberList;
    Blank next;

    public Blank(int length, int width, int numberList, int x, int y) {
        this.length = length;
        this.width = width;
        this.numberList = numberList;
        this.x = x;
        this.y = y;
    }

    @Override
    public String toString() {
        return "Blank{" +
                "length=" + length +
                ", width=" + width +
                ", numberList=" + numberList +
                '}';
    }
}

