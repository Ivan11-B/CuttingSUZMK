package org.example;

import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.ExcelWriter;
import com.alibaba.excel.write.metadata.WriteSheet;
import org.example.styleXLS.CellStyle;
import org.example.styleXLS.ColumnSize;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class DetailService {

    private static String[] TUBS = {"1.Сортировка",
            "2.Листы",
            "3.Покупное"};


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
                .filter(d -> d.length != null && d.width != null)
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
                            .thickness(detail.thickness)
                            .typeOrder(detail.typeOrder)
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

        System.out.println(newList);

        Map<Double, List<Detail>> lists = newList.stream()
                .collect(Collectors.groupingBy(d -> d.thickness));

        int number = 1;
        for (List<Detail> list : lists.values()) {
            long countList = Separator.getCountList(list, 6000.0, 1500.0);
            System.out.println(countList);
            Printer.print(countList, list, number, newFilePath);
            number++;

        }


        List<Detail> purchaseDetails = detailsUpdate.stream()
                .filter(d -> d.typeOrder != null && d.typeOrder.contains("Покупное"))
                .toList();


        //запись в файл
        try (ExcelWriter excelWriter = EasyExcel.write(newFilePath).build()) {


            WriteSheet sheet1 = EasyExcel.writerSheet(TUBS[0])
                    .head(Detail.class)
                    .registerWriteHandler(CellStyle.createStyle())
                    .registerWriteHandler(ColumnSize.getColumnSize())
                    .build();
            excelWriter.write(detailsUpdate, sheet1);


            WriteSheet sheet2 = EasyExcel.writerSheet(TUBS[1])
                    .head(Detail.class)
                    .registerWriteHandler(CellStyle.createStyle())
                    .registerWriteHandler(ColumnSize.getColumnSize())
                    .build();
            excelWriter.write(newList, sheet2);

            WriteSheet sheet3 = EasyExcel.writerSheet(TUBS[2])
                    .head(Detail.class)
                    .registerWriteHandler(CellStyle.createStyle())
                    .registerWriteHandler(ColumnSize.getColumnSize())
                    .build();
            excelWriter.write(purchaseDetails, sheet3);

        }
    }
}