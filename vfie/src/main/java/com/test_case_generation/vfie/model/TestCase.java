package com.test_case_generation.vfie.model;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

// public class TestCase {
//     private String testCaseNo;
//     private String requirementId;
//     private String testCaseName;
//     private String description;
//     private List<String> steps;
//     private String expectedResult;
//     private Map<String, Boolean> channels;
//     //No-argument constructor (important for Jackson)
//     public TestCase() {
//         channels = new HashMap<>();
//         channels.put("CRM", false);
//         channels.put("UFE", false);
//         channels.put("UFE SH", false);
//         channels.put("Portal", false);
//         channels.put("Clear", false);
//     }
//     // Getters and Setters
//     public String getTestCaseNo() {
//         return testCaseNo;
//     }
//     public void setTestCaseNo(String testCaseNo) {
//         this.testCaseNo = testCaseNo;
//     }
//     public String getRequirementId() {
//         return requirementId;
//     }
//     public void setRequirementId(String requirementId) {
//         this.requirementId = requirementId;
//     }
//     public String getTestCaseName() {
//         return testCaseName;
//     }
//     public void setTestCaseName(String testCaseName) {
//         this.testCaseName = testCaseName;
//     }
//     public String getDescription() {
//         return description;
//     }
//     public void setDescription(String description) {
//         this.description = description;
//     }
//     public List<String> getSteps() {
//         return steps;
//     }
//     public void setSteps(List<String> steps) {
//         this.steps = steps;
//     }
//     public String getExpectedResult() {
//         return expectedResult;
//     }
//     public void setExpectedResult(String expectedResult) {
//         this.expectedResult = expectedResult;
//     }
//     public Map<String, Boolean> getChannels() {
//         return channels;
//     }
//     public void setChannels(Map<String, Boolean> channels) {
//         this.channels = channels;
//     }
//     @Override
//     public String toString() {
//         return "TestCase{"
//                 + "testCaseNo='" + testCaseNo + '\''
//                 + ", requirementId='" + requirementId + '\''
//                 + ", testCaseName='" + testCaseName + '\''
//                 + ", description='" + description + '\''
//                 + ", steps=" + steps
//                 + // This will now print steps as a proper list
//                 ", expectedResult='" + expectedResult + '\''
//                 + ", channels=" + channels
//                 + '}';
//     }
// }
public class TestCase {

    private String testCaseNo;
    private String requirementId;
    private String testCaseName;
    private String description;
    private List<String> steps;

    // CHANGE THIS ↓↓↓
    private List<String> expectedResult;

    private Map<String, Boolean> channels;

    // No-argument constructor (important for Jackson)
    public TestCase() {
        channels = new HashMap<>();
        channels.put("CRM", false);
        channels.put("UFE", false);
        channels.put("UFE SH", false);
        channels.put("Portal", false);
        channels.put("Clear", false);
    }

    public String getTestCaseNo() {
        return testCaseNo;
    }

    public void setTestCaseNo(String testCaseNo) {
        this.testCaseNo = testCaseNo;
    }

    public String getRequirementId() {
        return requirementId;
    }

    public void setRequirementId(String requirementId) {
        this.requirementId = requirementId;
    }

    public String getTestCaseName() {
        return testCaseName;
    }

    public void setTestCaseName(String testCaseName) {
        this.testCaseName = testCaseName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public List<String> getSteps() {
        return steps;
    }

    public void setSteps(List<String> steps) {
        this.steps = steps;
    }

    // UPDATED GETTER + SETTER ↓↓↓
    public List<String> getExpectedResult() {
        return expectedResult;
    }

    public void setExpectedResult(List<String> expectedResult) {
        this.expectedResult = expectedResult;
    }

    public Map<String, Boolean> getChannels() {
        return channels;
    }

    public void setChannels(Map<String, Boolean> channels) {
        this.channels = channels;
    }

    @Override
    public String toString() {
        return "TestCase{"
                + "testCaseNo='" + testCaseNo + '\''
                + ", requirementId='" + requirementId + '\''
                + ", testCaseName='" + testCaseName + '\''
                + ", description='" + description + '\''
                + ", steps=" + steps
                + ", expectedResult=" + expectedResult
                + ", channels=" + channels
                + '}';
    }
}
