package org.example;

public class Mapper {

    public static Detail toDetail(DetailDto dto) {

        Detail detail = Detail.builder()
                .name(dto.name)
                .designation(dto.designation)
                .quantity(dto.quantity)
                .typeOrder(dto.typeOrder)
                .build();

        if (dto.length != null) {
            detail.length = Double.parseDouble(dto.length.replace(",", ".")) + 10;
            detail.typeOrder = "Прокат";
        }
        if (dto.width != null) {
            detail.width = Double.parseDouble(dto.width.replace(",", ".")) + 10;
            detail.typeOrder = "Лист";
        }
        if (dto.thickness != null) {
            detail.thickness = Double.parseDouble(dto.thickness.replace(",", "."));
        }
        return detail;
    }
}
