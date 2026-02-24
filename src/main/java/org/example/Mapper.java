package org.example;

public class Mapper {

    public static Detail toDetail(DetailDto dto) {

        Detail detail = Detail.builder()
                .name(dto.name)
                .designation(dto.designation)
                .quantity(dto.quantity)
                .build();

        if (dto.length != null) {
            detail.length = Double.parseDouble(dto.length.replace(",", "."));
        }
        if (dto.width != null) {
            detail.width = Double.parseDouble(dto.width.replace(",", "."));
        }

        return detail;
    }
}
