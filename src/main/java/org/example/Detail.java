package org.example;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Detail implements Comparable<Detail> {

    @ExcelProperty(value = "Обозначение", index = 0)
    String designation;

    @ExcelProperty(value = "Наименование", index = 1)
    String name;

    @ExcelProperty(value = "Количество", index = 2)
    Integer quantity;

    @ExcelProperty(value = "Длина", index = 3)
    Double length;

    @ExcelProperty(value = "Ширина", index = 4)
    Double width;

    @ExcelProperty(value = "Толщина", index = 5)
    Double thickness;

    @ExcelProperty(value = "Порядковый номер", index = 6)
    String sequenceNumber;

    @ExcelProperty(value = "Номер листа", index = 7)
    int numberList;

    String typeOrder;

    Double x;

    Double y;

    @Override
    public int compareTo(Detail o) {
        return this.length.compareTo(o.length);
    }
}