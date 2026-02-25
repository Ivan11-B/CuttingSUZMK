package org.example;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DetailDto {

    @ExcelProperty(index = 0)
    String designation;

    @ExcelProperty(index = 1)
    String name;

    @ExcelProperty(index = 2)
    Integer quantity;

    @ExcelProperty(index = 4)
    String type;

    @ExcelProperty(index = 5)
    String length;

    @ExcelProperty(index = 6)
    String width;

    @ExcelProperty(index = 7)
    String thickness;

    @ExcelProperty(index = 8)
    String typeOrder;
}