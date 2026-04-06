package com.test_case_generation.vfie.model;

public class Defect {
    private String defectId;
    private String detectedOnDate;
    private String status;
    private String severity;
    private String application;
    private String summary;
    private String latestUpdate;
    private String deploymentCritical;
    private String scenariosBlocked;

    // ✅ Constructor
    public Defect(String defectId, String detectedOnDate, String status, String severity, 
                  String application, String summary, String latestUpdate, 
                  String deploymentCritical, String scenariosBlocked) {
        this.defectId = defectId;
        this.detectedOnDate = detectedOnDate;
        this.status = status;
        this.severity = severity;
        this.application = application;
        this.summary = summary;
        this.latestUpdate = latestUpdate;
        this.deploymentCritical = deploymentCritical;
        this.scenariosBlocked = scenariosBlocked;
    }

    // ✅ Getters & Setters
    public String getDefectId() { return defectId; }
    public void setDefectId(String defectId) { this.defectId = defectId; }

    public String getDetectedOnDate() { return detectedOnDate; }
    public void setDetectedOnDate(String detectedOnDate) { this.detectedOnDate = detectedOnDate; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getSeverity() { return severity; }
    public void setSeverity(String severity) { this.severity = severity; }

    public String getApplication() { return application; }
    public void setApplication(String application) { this.application = application; }

    public String getSummary() { return summary; }
    public void setSummary(String summary) { this.summary = summary; }

    public String getLatestUpdate() { return latestUpdate; }
    public void setLatestUpdate(String latestUpdate) { this.latestUpdate = latestUpdate; }

    public String getDeploymentCritical() { return deploymentCritical; }
    public void setDeploymentCritical(String deploymentCritical) { this.deploymentCritical = deploymentCritical; }

    public String getScenariosBlocked() { return scenariosBlocked; }
    public void setScenariosBlocked(String scenariosBlocked) { this.scenariosBlocked = scenariosBlocked; }

    @Override
public String toString() {
    return "Defect{" +
            "defectId='" + defectId + '\'' +
            ", detectedOnDate='" + detectedOnDate + '\'' +
            ", status='" + status + '\'' +
            ", severity='" + severity + '\'' +
            ", application='" + application + '\'' +
            ", summary='" + summary + '\'' +
            ", latestUpdate='" + latestUpdate + '\'' +
            ", deploymentCritical='" + deploymentCritical + '\'' +
            ", scenariosBlocked='" + scenariosBlocked + '\'' +
            '}';
}

}

