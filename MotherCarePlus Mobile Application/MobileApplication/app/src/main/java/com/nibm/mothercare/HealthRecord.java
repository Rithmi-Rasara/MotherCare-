package com.nibm.mothercare;

import com.google.gson.annotations.SerializedName;

public class HealthRecord {
    @SerializedName("healthId")
    private Integer healthId;

    @SerializedName("pregnancyId")
    private Integer pregnancyId;

    @SerializedName("recordDate")
    private String recordDate;

    @SerializedName("weight")
    private Double weight;

    @SerializedName("bloodPressure")
    private String bloodPressure;

    @SerializedName("bloodSugar")
    private Double bloodSugar;

    @SerializedName("waterIntake")
    private Double waterIntake;

    @SerializedName("notes")
    private String notes;

    public HealthRecord() {}

    public HealthRecord(Integer pregnancyId, Double weight, String bloodPressure, Double bloodSugar, Double waterIntake, String notes) {
        this.pregnancyId = pregnancyId;
        this.weight = weight;
        this.bloodPressure = bloodPressure;
        this.bloodSugar = bloodSugar;
        this.waterIntake = waterIntake;
        this.notes = notes;
    }

    public Integer getHealthId() { return healthId; }
    public void setHealthId(Integer healthId) { this.healthId = healthId; }

    public Integer getPregnancyId() { return pregnancyId; }
    public void setPregnancyId(Integer pregnancyId) { this.pregnancyId = pregnancyId; }

    public String getRecordDate() { return recordDate; }
    public void setRecordDate(String recordDate) { this.recordDate = recordDate; }

    public Double getWeight() { return weight; }
    public void setWeight(Double weight) { this.weight = weight; }

    public String getBloodPressure() { return bloodPressure; }
    public void setBloodPressure(String bloodPressure) { this.bloodPressure = bloodPressure; }

    public Double getBloodSugar() { return bloodSugar; }
    public void setBloodSugar(Double bloodSugar) { this.bloodSugar = bloodSugar; }

    public Double getWaterIntake() { return waterIntake; }
    public void setWaterIntake(Double waterIntake) { this.waterIntake = waterIntake; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
}
