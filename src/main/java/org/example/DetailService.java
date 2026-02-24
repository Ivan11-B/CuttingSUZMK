package org.example;

import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.ExcelWriter;
import com.alibaba.excel.write.metadata.WriteSheet;
import org.example.styleXLS.CellStyle;
import org.example.styleXLS.ColumnSize;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class DetailService {

    private static String SPLIT = "-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-";

    private static String[] TUBS = {"1.Сортировка",
            "2.Листы",
            "3.Трубы",
            "4.Прокат",
            "5.Метизы",
            "6.Прокладки",
            "7.ЗИП для КВ",
            "8.Остальное"
    };

    public static void readFileAndWrite(String filePath, String newFilePath, int rowStart) {

        //чтение файла и маппинг в Detail
        List<DetailDto> details = EasyExcel.read(filePath)
                .head(DetailDto.class)
                .sheet()
                .headRowNumber(rowStart)
                .doReadSync();
        System.out.println("Прочитано деталей: " + details.size());

        //удаление сборочных единиц и преобразование
        List<Detail> detailsUpdate = details.stream()
                .filter((d) -> !d.getType().contains("Сборочная"))
                .map(Mapper::toDetail)
                .collect(Collectors.toCollection(ArrayList::new));


        //сортировка, получаем данные для 1 листа
        List<Detail> sortedDetails = detailsUpdate.stream()
                .filter(d -> d.length != null)
                .sorted(Comparator.reverseOrder())
                .toList();
        int count = 1;
        List<Detail> newList = new ArrayList<>();
        for (Detail detail : sortedDetails) {
            if (detail.quantity > 1) {
                for (int i = 0; i < detail.quantity; i++) {
                    Detail newDetail = Detail.builder()
                            .designation(detail.designation)
                            .name(detail.name)
                            .quantity(1)
                            .length(detail.length)
                            .width(detail.width)
                            .sequenceNumber(count + "/" + (i + 1))
                            .build();
                    newList.add(newDetail);
                }
            } else {
                newList.add(detail);
            }
            detail.sequenceNumber = String.valueOf(count);
            count++;
        }


        long countList = Separator.getCountList(newList, 6000.0,1500.0);

        System.out.println(countList);

        DxfWriter dxf = null;
        try {
            dxf = new DxfWriter("мой_прямоугольник.dxf");
            // Рисуем прямоугольник с координатами левого нижнего угла (10, 10), шириной 50, высотой 30

            for (int i = 0; i < countList; i++) {
                dxf.drawRectangle(0, -i * 1500, 6000, -1500, 5);
            }

            for (Detail detail : newList) {
                dxf.drawRectangle(detail.x, -((detail.numberList - 1) * 1500) + detail.y, detail.length, -detail.width, 1);
                dxf.drawText(detail.sequenceNumber, detail.x + 50, -((detail.numberList - 1) * 1500) + detail.y - 150, 5, 0);
            }

            System.out.println("DXF файл успешно создан!");

        } catch (IOException e) {
            System.err.println("Ошибка при создании файла: " + e.getMessage());
        } finally {
            if (dxf != null) {
                dxf.close();
            }
        }





        //запись в файл
        try (ExcelWriter excelWriter = EasyExcel.write(newFilePath).build()) {

            WriteSheet sheet1 = EasyExcel.writerSheet(TUBS[0])
                    .head(Detail.class)
                    .registerWriteHandler(CellStyle.createStyle())
                    .registerWriteHandler(ColumnSize.getColumnSize())
                    .build();
            excelWriter.write(newList, sheet1);


        }
    }
}