package org.example;

import java.util.Arrays;
import java.util.List;

public class Separator {

    public static long getCountList(List<Detail> details, Double length, Double width) {

        Blank head = new Blank(length, width, 1, 0.0 , 0.0);
        Blank tail = head;
        int count = 0;

        for (Detail detail : details) {
            Blank currentBlank = head;
            count++;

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
                detail.x = 0.0;
                detail.y = 0.0;
                tail.next = new Blank(detail.length, width - detail.width, tail.numberList + 1, 0.0, - detail.width);
                tail.next.next = new Blank(length - detail.length, width, tail.numberList + 1, detail.length, 0.0);
            }
        }
        System.out.println(details);
        System.out.println("прошло деталей" + count);

        return details.stream()
                .map(n -> n.numberList)
                .distinct()
                .count();
    }
}

