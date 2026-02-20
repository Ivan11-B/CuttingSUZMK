package org.example;

import java.io.IOException;

public class Cutting
{
    public static void main( String[] args )
    {
        Detail[] details = new Detail[]{new Detail("1", 1932, 1932),
                new Detail("1", 1932, 1932),
                new Detail("2",2060, 560),
                new Detail("3",2060, 410),
                new Detail("4",1590, 360),
                new Detail("4",1590, 360),
                new Detail("5",1590, 250),
        };


        long countList = Separator.getCountList(details, 6000,2000);

        System.out.println(countList);

        DxfWriter dxf = null;
        try {
            dxf = new DxfWriter("мой_прямоугольник.dxf");
            // Рисуем прямоугольник с координатами левого нижнего угла (10, 10), шириной 50, высотой 30

            for (int i = 0; i < countList; i++) {
                dxf.drawRectangle(0, -i * 2000, 6000, -2000, 5);
            }

            for (Detail detail : details) {
                dxf.drawRectangle(detail.x, -((detail.numberList - 1) * 2000) + detail.y, detail.length, -detail.width, 1);
                dxf.drawText(detail.sequenceNumber, detail.x + 50, -((detail.numberList - 1) * 2000) + detail.y - 150, 10, 0);
            }

            System.out.println("DXF файл успешно создан!");

        } catch (IOException e) {
            System.err.println("Ошибка при создании файла: " + e.getMessage());
        } finally {
            if (dxf != null) {
                dxf.close();
            }
        }
    }
}
