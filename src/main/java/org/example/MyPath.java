package org.example;

import javax.swing.*;
import java.io.File;

public class MyPath {

    public static String getPathToFile() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Выберите файл");

        fileChooser.setCurrentDirectory(new File(System.getProperty("user.home") + File.separator + "Desktop"));

        int result = fileChooser.showOpenDialog(null);

        if (result == JFileChooser.APPROVE_OPTION) {
            File selectedFile = fileChooser.getSelectedFile();
            return selectedFile.getAbsolutePath();
        } else {
            return null;
        }
    }
}
