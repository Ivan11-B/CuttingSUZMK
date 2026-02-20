package org.example;

public class Detail {
    String sequenceNumber;
    int length;
    int width;
    int numberList;

    int x;

    int y;

    public Detail(String sequenceNumber, int length, int width) {
        this.sequenceNumber = sequenceNumber;
        this.length = length;
        this.width = width;
    }

    @Override
    public String toString() {
        return "Detail{" +
                "length=" + length +
                ", width=" + width +
                ", numberList=" + numberList +
                ", x=" + x +
                ", y=" + y +
                '}';
    }
}

