package com.teorema.launcher.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

public class CheckResponse {

    @JsonProperty("needs_update")
    private boolean needsUpdate;

    @JsonProperty("client_version")
    private String clientVersion;

    @JsonProperty("latest_version")
    private String latestVersion;

    @JsonProperty("release_notes")
    private String releaseNotes;

    private List<ModuleInfo> modules;

    public CheckResponse() {}



    public boolean isNeedsUpdate() { return needsUpdate; }
    public void setNeedsUpdate(boolean needsUpdate) { this.needsUpdate = needsUpdate; }



    public String getClientVersion() { return clientVersion; }
    public void setClientVersion(String clientVersion) { this.clientVersion = clientVersion; }




    public String getLatestVersion() { return latestVersion; }
    public void setLatestVersion(String latestVersion) { this.latestVersion = latestVersion; }




    public String getReleaseNotes() { return releaseNotes; }
    public void setReleaseNotes(String releaseNotes) { this.releaseNotes = releaseNotes; }





    public List<ModuleInfo> getModules() { return modules; }
    public void setModules(List<ModuleInfo> modules) { this.modules = modules; }
}