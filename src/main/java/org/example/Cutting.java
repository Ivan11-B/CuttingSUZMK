package org.example;

import com.alibaba.excel.exception.ExcelGenerateException;

import javax.swing.*;
import java.awt.*;
import java.io.File;

public class Cutting {
    public static void main(String[] args) {


        String filePath = MyPath.getPathToFile(); //выбор пути к файлу

        if (filePath == null) {
            System.out.println("Не выбран путь!");
            return;
        }

        String newFilePath = filePath.substring(0, filePath.length() - 4) + "-Res.xlsx";

        int rowStart = 1;

        try {
            DetailService.readFileAndWrite(filePath, newFilePath, rowStart);
            System.out.println("Запись нового файла завершена: " + newFilePath);

            //открытие файла
            Desktop desktop = Desktop.getDesktop();
            desktop.open(new File(newFilePath));
        } catch (ExcelGenerateException e) {
            JOptionPane.showMessageDialog(null,
                    "Ошибка: Результирующий файл открыт. Закройте!",
                    "Исключение",
                    JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null,
                    "Ошибка: " + e.getMessage(),
                    "Исключение",
                    JOptionPane.ERROR_MESSAGE);
        }
    }
}
