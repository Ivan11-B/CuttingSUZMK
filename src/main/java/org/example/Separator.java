package org.example;

import java.util.Arrays;

public class Separator {

    public static long getCountList(Detail[] details, int length, int width) {

        Blank head = new Blank(length, width, 1, 0 , 0);
        Blank tail = head;

        for (Detail detail : details) {
            Blank currentBlank = head;

            while (currentBlank != null) {
                tail = currentBlank;
                if (detail.length <= currentBlank.length && detail.width <= currentBlank.width) {
                    detail.numberList = currentBlank.numberList;
                    detail.x = currentBlank.x;
                    detail.y = currentBlank.y;

                    Blank nextBlank = currentBlank.next;
                    Blank newBlank = new Blank(currentBlank.length - detail.length, currentBlank.width, currentBlank.numberList, currentBlank.x + detail.length, currentBlank.y);
                    currentBlank.next = newBlank;
                    currentBlank.length = detail.length;
                    currentBlank.width = currentBlank.width - detail.width;
                    currentBlank.y = currentBlank.y - detail.width;

                    if (nextBlank != null) {
                        newBlank.next = nextBlank;
                    }
                    break;
                } else {
                    currentBlank = currentBlank.next;
                }
            }
            if (detail.numberList == 0) {
                detail.numberList = tail.numberList + 1;
                detail.x = 0;
                detail.y = 0;
                tail.next = new Blank(detail.length, width - detail.width, tail.numberList + 1, 0, - detail.width);
                tail.next.next = new Blank(length - detail.length, width, tail.numberList + 1, detail.length, 0);
            }
        }
        System.out.println(Arrays.toString(details));

        return Arrays.stream(details)
                .map(n -> n.numberList)
                .distinct()
                .count();
    }
}

