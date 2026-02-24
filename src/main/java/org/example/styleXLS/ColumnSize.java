package org.example.styleXLS;

import com.alibaba.excel.metadata.Head;
import com.alibaba.excel.metadata.data.WriteCellData;
import com.alibaba.excel.write.metadata.holder.WriteSheetHolder;
import com.alibaba.excel.write.style.column.AbstractColumnWidthStyleStrategy;
import org.apache.poi.ss.usermodel.Cell;

import java.util.List;

public class ColumnSize {

    public static AbstractColumnWidthStyleStrategy getColumnSize() {
        //Размер ячеек заголовка
        return new AbstractColumnWidthStyleStrategy() {
            @Override
            protected void setColumnWidth(WriteSheetHolder writeSheetHolder,
                                          List<WriteCellData<?>> cellDataList,
                                          Cell cell,
                                          Head head,
                                          Integer relativeRowIndex,
                                          Boolean isHead) {
                if (isHead) {
                    int columnIndex = cell.getColumnIndex();
                    int width;

                    switch (columnIndex) {
                        case 0:
                            width = 25 * 400;
                            break;
                        case 1:
                            width = 25 * 1100;
                            break;
                        case 2:
                        case 3:
                            width = 25 * 150;
                            break;
                        default:
                            width = 25 * 100;
                    }
                    writeSheetHolder.getSheet().setColumnWidth(columnIndex, width);
                }
            }
        };
    }

}