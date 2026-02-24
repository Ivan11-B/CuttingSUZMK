package org.example;

public class Blank {
    Double length;
    Double width;

    Double x;

    Double y;

    int numberList;
    Blank next;

    public Blank(Double length, Double width, int numberList, Double x, Double y) {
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

