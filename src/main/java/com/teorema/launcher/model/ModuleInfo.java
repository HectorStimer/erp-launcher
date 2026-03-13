package com.teorema.launcher.model;
import com.fasterxml.jackson.annotation.JsonProperty;

public class ModuleInfo {

    private String name;

    @JsonProperty("file_name")
    private String fileName;

    @JsonProperty("file_id")
    private String fileId;


    public ModuleInfo(){}


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }


    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public String getFileId() {
        return fileId;
    }


    public void setFileId(String fileId) {
        this.fileId = fileId;
    }
}
