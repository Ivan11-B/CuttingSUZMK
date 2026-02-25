package org.example.styleXLS;

import com.alibaba.excel.write.metadata.style.WriteCellStyle;
import com.alibaba.excel.write.metadata.style.WriteFont;
import com.alibaba.excel.write.style.HorizontalCellStyleStrategy;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.usermodel.IndexedColors;


public class CellStyle {

    public static HorizontalCellStyleStrategy createStyle() {
        // Стиль для заголовков
        WriteCellStyle style = new WriteCellStyle();
        style.setFillForegroundColor(IndexedColors.GREEN.getIndex());
        WriteFont headFont = new WriteFont();
        headFont.setFontHeightInPoints((short) 10);
        headFont.setFontName("Arial");
        headFont.setBold(true);
        headFont.setColor(IndexedColors.BLACK.getIndex());
        style.setWriteFont(headFont);
        style.setHorizontalAlignment(HorizontalAlignment.CENTER);

        // Стиль для содержимого
        WriteCellStyle contentStyle = new WriteCellStyle();
        contentStyle.setHorizontalAlignment(HorizontalAlignment.LEFT);

        return new HorizontalCellStyleStrategy(style, contentStyle);
    }
}