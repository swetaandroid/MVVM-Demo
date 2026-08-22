package com.example.mvvmdemo.model;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class LanguageResponse {
    @SerializedName("payload")
    private List<Language> payload;

    public List<Language> getPayload() {
        return payload;
    }

    public void setPayload(List<Language> payload) {
        this.payload = payload;
    }
}
