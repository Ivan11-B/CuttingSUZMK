package org.example;

import java.io.IOException;
import java.util.List;

public class Printer {

    public static void print(long countList, List<Detail> list, int number, String filePath) {
        int length = 6000;
        int width = 1500;

        DxfWriter dxf = null;
        try {
            dxf = new DxfWriter(filePath + "Лист " + number + ".dxf");
            // Рисуем прямоугольник с координатами левого нижнего угла (10, 10), шириной 50, высотой 30

            for (int i = 0; i < countList; i++) {
                dxf.drawRectangle(0, -i * width, length, - width, 5);
            }

            for (Detail detail : list) {
                dxf.drawRectangle(detail.x, -((detail.numberList - 1) * width) + detail.y, detail.length, -detail.width, 1);
                dxf.drawText(detail.sequenceNumber, detail.x + 50, -((detail.numberList - 1) * width) + detail.y - 150, 5, 0);
            }

            System.out.println("DXF файл успешно создан!");

        } catch (
                IOException e) {
            System.err.println("Ошибка при создании файла: " + e.getMessage());
        } finally {
            if (dxf != null) {
                dxf.close();
            }
        }
    }


}
