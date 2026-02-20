package org.example;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class DxfWriter {

    private final PrintWriter writer;

    public DxfWriter(String filename) throws IOException {
        this.writer = new PrintWriter(new FileWriter(filename));
        writeHeader();
    }

    private void writeHeader() {
        writer.println("0");
        writer.println("SECTION");
        writer.println("2");
        writer.println("ENTITIES");
    }

    private void writeFooter() {
        writer.println("0");
        writer.println("ENDSEC");
        writer.println("0");
        writer.println("EOF");
    }

    /**
     * Рисует линию в DXF-файле.
     * @param x1, y1, z1 координаты начала
     * @param x2, y2, z2 координаты конца
     */
    public void drawLine(double x1, double y1, double z1,
                         double x2, double y2, double z2, int colorCode) {
        writer.println("0");
        writer.println("LINE");
        writer.println("8");        // Код группы для имени слоя
        writer.println("0");        // Слой 0 (по умолчанию)
        if (colorCode > 0) {
            writer.println("62");   // Код группы для цвета
            writer.println(colorCode);
        }
        writer.println("10");       // Начальная точка X
        writer.println(x1);
        writer.println("20");       // Начальная точка Y
        writer.println(y1);
        writer.println("30");       // Начальная точка Z
        writer.println(z1);
        writer.println("11");       // Конечная точка X
        writer.println(x2);
        writer.println("21");       // Конечная точка Y
        writer.println(y2);
        writer.println("31");       // Конечная точка Z
        writer.println(z2);
    }

    /**
     * Рисует прямоугольник из четырех линий.
     */
    public void drawRectangle(double x, double y, double width, double height, int colorCode) {
        double x2 = x + width;
        double y2 = y + height;
        // Нижняя грань
        drawLine(x, y, 0, x2, y, 0, colorCode);
        // Правая грань
        drawLine(x2, y, 0, x2, y2, 0, colorCode);
        // Верхняя грань
        drawLine(x2, y2, 0, x, y2, 0, colorCode);
        // Левая грань
        drawLine(x, y2, 0, x, y, 0, colorCode);
    }

    public void close() {
        writeFooter();
        if (writer != null) {
            writer.close();
        }
    }
    public void drawText(String text, double x, double y, double height, int alignment) {
        writer.println("0");
        writer.println("TEXT");
        writer.println("8");        // Слой
        writer.println("0");        // Слой 0

        writer.println("10"); writer.println(x);     // Точка вставки X
        writer.println("20"); writer.println(y);     // Точка вставки Y
        writer.println("30"); writer.println(0);

        writer.println("40"); writer.println(height); // Высота текста

        writer.println("1"); writer.println(text);    // Сам текст

        writer.println("7"); writer.println("STANDARD"); // Стиль текста

        writer.println("72"); writer.println(alignment); // Выравнивание (0-слева, 1-центр, 2-справа)
        writer.println("11"); writer.println(x); // Точка выравнивания X (для центрирования)
        writer.println("21"); writer.println(y); // Точка выравнивания Y
    }
}

