package com.test_case_generation.vfie.model;

import java.util.List;
import java.util.Map;

public class ReportData {
    private Map<String, Integer> statusCounts;
    private Map<String, Map<String, Integer>> channelWiseStatusCounts;
    private List<Defect> defects;
    private Map<String, Integer> defectStatusCount;
    private Map<String, Integer> severityCount;
    private Map<String, Integer> applicationCount;
    private String itrName;
    private List<String> heading;
    private List<String> risk;
    private String rag;
    // Constructor
    public ReportData(Map<String, Integer> statusCounts, 
                      Map<String, Map<String, Integer>> channelWiseStatusCounts, 
                      List<Defect> defects,Map<String, Integer> defectStatusCount,Map<String, Integer> severityCount,Map<String, Integer> applicationCount,String itrName, List<String> heading, 
                      List<String> risk, String rag) {
        this.statusCounts = statusCounts;
        this.channelWiseStatusCounts = channelWiseStatusCounts;
        this.defects = defects;
        this.defectStatusCount = defectStatusCount;
        this.severityCount = severityCount;
        this.applicationCount = applicationCount;
        this.itrName = itrName;
        this.heading = heading;
        this.risk = risk;
        this.rag = rag;
    }

    public List<Defect> getDefects() { return defects; }
    public void setDefects(List<Defect> defects) { this.defects = defects; }
    // Getter and Setter
    public Map<String, Integer> getStatusCounts() {
        return statusCounts;
    }

    public void setStatusCounts(Map<String, Integer> statusCounts) {
        this.statusCounts = statusCounts;
    }
    public Map<String, Map<String, Integer>> getChannelWiseStatusCounts() {
        return channelWiseStatusCounts;
    }
    public void setChannelWiseStatusCounts(Map<String, Map<String, Integer>> channelWiseStatusCounts) {
        this.channelWiseStatusCounts = channelWiseStatusCounts;
    }
    public Map<String, Integer> getDefectStatusCount() { return defectStatusCount; }
    public void setDefectStatusCount(Map<String, Integer> defectStatusCount) { this.defectStatusCount = defectStatusCount; }

    public Map<String, Integer> getSeverityCount() { return severityCount; }
    public void setSeverityCount(Map<String, Integer> severityCount) { this.severityCount = severityCount; }

    public Map<String, Integer> getApplicationCount() { return applicationCount; }
    public void setApplicationCount(Map<String, Integer> applicationCount) { this.applicationCount = applicationCount; }

    public String getItrName() { return itrName; }
    public void setItrName(String itrName) { this.itrName = itrName; }

    public List<String> getHeading() { return heading; }
    public void setHeading(List<String> heading) { this.heading = heading; }

    public List<String> getRisk() { return risk; }
    public void setRisk(List<String> risk) { this.risk = risk; }

    public String getRag() { return rag; }
    public void setRag(String rag) { this.rag = rag; }

    
    @Override
    public String toString() {
        return "ReportData{" +
                "statusCounts=" + statusCounts +
                ", channelWiseStatusCounts=" + channelWiseStatusCounts +
                ", defects=" + defects +
                ", defectStatusCount=" + defectStatusCount +
                ", severityCount=" + severityCount +
                ", applicationCount=" + applicationCount +
                "itrName='" + itrName  +
                ", heading=" + heading +
                ", risk=" + risk +
                ", rag='" + rag  +
                
                '}';
    }
    
}
