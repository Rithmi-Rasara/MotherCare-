package com.nibm.mothercare;

import com.google.gson.annotations.SerializedName;

public class Vaccination {
    @SerializedName("vaccinationId")
    private int vaccinationId;

    @SerializedName("motherId")
    private int motherId;

    @SerializedName("vaccineName")
    private String vaccineName;

    @SerializedName("vaccinationDate")
    private String vaccinationDate;

    @SerializedName("nextDate")
    private String nextDate;

    @SerializedName("status")
    private String status;

    public Vaccination() {}

    public Vaccination(int vaccinationId, String vaccineName, String vaccinationDate, String nextDate, String status) {
        this.vaccinationId = vaccinationId;
        this.vaccineName = vaccineName;
        this.vaccinationDate = vaccinationDate;
        this.nextDate = nextDate;
        this.status = status;
    }

    public int getVaccinationId() { return vaccinationId; }
    public void setVaccinationId(int vaccinationId) { this.vaccinationId = vaccinationId; }

    public int getMotherId() { return motherId; }
    public void setMotherId(int motherId) { this.motherId = motherId; }

    public String getVaccineName() { return vaccineName; }
    public void setVaccineName(String vaccineName) { this.vaccineName = vaccineName; }

    public String getVaccinationDate() { return vaccinationDate; }
    public void setVaccinationDate(String vaccinationDate) { this.vaccinationDate = vaccinationDate; }

    public String getNextDate() { return nextDate; }
    public void setNextDate(String nextDate) { this.nextDate = nextDate; }

    public String getStatus() { return status != null ? status : "SCHEDULED"; }
    public void setStatus(String status) { this.status = status; }
}
