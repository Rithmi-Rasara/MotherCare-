package com.nibm.mothercare.dto;

public class PregnantMotherDTO {

    private Integer motherId;
    private Integer pregnancyId;
    private String name;
    private Integer currentWeek;
    private String status;

    public PregnantMotherDTO(Integer motherId, Integer pregnancyId,
                             String name, Integer currentWeek, String status) {
        this.motherId = motherId;
        this.pregnancyId = pregnancyId;
        this.name = name;
        this.currentWeek = currentWeek;
        this.status = status;
    }

    public Integer getMotherId() {
        return motherId;
    }

    public Integer getPregnancyId() {
        return pregnancyId;
    }

    public String getName() {
        return name;
    }

    public Integer getCurrentWeek() {
        return currentWeek;
    }

    public String getStatus() {
        return status;
    }
}