package com.example.mvvmdemo.model;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import com.google.gson.annotations.SerializedName;
import java.util.List;

@Entity(tableName = "languages")
public class Language {
    @PrimaryKey
    @NonNull
    @SerializedName("_id")
    private String id;
    
    @SerializedName("title")
    private String title;
    
    @SerializedName("code")
    private String code;
    
    @SerializedName("icon")
    private String icon;

    public Language(@NonNull String id, String title, String code, String icon) {
        this.id = id;
        this.title = title;
        this.code = code;
        this.icon = icon;
    }

    @NonNull
    public String getId() { return id; }
    public void setId(@NonNull String id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public String getIcon() { return icon; }
    public void setIcon(String icon) { this.icon = icon; }
}
