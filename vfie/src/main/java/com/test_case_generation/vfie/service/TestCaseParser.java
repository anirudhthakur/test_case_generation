package com.test_case_generation.vfie.service;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.springframework.stereotype.Service;

import com.test_case_generation.vfie.model.TestCase;

@Service
public class TestCaseParser {

    // public List<TestCase> parseTestCases(String input) {
    //     List<TestCase> testCases = new ArrayList<>();
    //     String[] lines = input.split("\n"); // Split input by lines
    //     TestCase currentTestCase = null;
    //     List<String> steps = new ArrayList<>();
    //     boolean processingSteps = false;
    //     for (String line : lines) {
    //         line = line.trim();
    //         if (line.startsWith("**Test Case")) { // Detect the start of a test case
    //             // If there's an ongoing test case, finalize it
    //             if (currentTestCase != null) {
    //                 currentTestCase.setSteps(new ArrayList<>(steps));
    //                 testCases.add(currentTestCase);
    //                 steps.clear(); // Reset steps for the next test case
    //             }
    //             currentTestCase = new TestCase(); // Create a new test case object
    //             processingSteps = false; // Reset step flag
    //             // Extract test case number
    //             String testCaseNo = line.replace("##**Test Case", "").replace("**", "").trim();
    //             currentTestCase.setTestCaseNo(testCaseNo);
    //         } else if (line.startsWith("- **Requirement ID:**")) {
    //             if (currentTestCase != null) {
    //                 String requirementId = line.replace("- **Requirement ID:**", "").trim();
    //                 currentTestCase.setRequirementId(requirementId);
    //             }
    //         } else if (line.startsWith("- **Test Case Name:**")) {
    //             if (currentTestCase != null) {
    //                 String testCaseName = line.replace("- **Test Case Name:**", "").trim();
    //                 currentTestCase.setTestCaseName(testCaseName);
    //             }
    //         } else if (line.startsWith("- **Description:**")) {
    //             if (currentTestCase != null) {
    //                 String description = line.replace("- **Description:**", "").trim();
    //                 currentTestCase.setDescription(description);
    //             }
    //         } else if (line.startsWith("- **Steps:**")) {
    //             processingSteps = true; // Enable step processing
    //         } else if (line.startsWith("- **Expected Results:**")) {
    //             if (currentTestCase != null) {
    //                 String expectedResult = line.replace("- **Expected Results:**", "").trim();
    //                 currentTestCase.setExpectedResult(expectedResult);
    //             }
    //             processingSteps = false; // Stop processing steps
    //         } else if (processingSteps && currentTestCase != null) { // Add step lines dynamically
    //             steps.add(line.trim());
    //         }
    //     }
    //     // Add the last test case if present
    //     if (currentTestCase != null) {
    //         currentTestCase.setSteps(new ArrayList<>(steps));
    //         testCases.add(currentTestCase);
    //     }
    //     return testCases;
    // }
    //as a software test engineer generate test case based on the document in the format  **Test Case 1:  - **Requirement ID:**  - **Test Case Name:**  - **Description:** - **Steps:** - **Expected Results:** 
    //as a software test engineer generate test case based on the document in the format  **Test Case 1:  - **Requirement ID:**  - **Test Case Name:**  - **Description:** - **Steps:** - **Expected Results:** 
    // public List<TestCase> parseTestCases(String input) {
    //     List<TestCase> testCases = new ArrayList<>();
    //     String[] lines = input.split("\n");
    //     TestCase current = null;
    //     List<String> steps = new ArrayList<>();
    //     List<String> expectedResult = new ArrayList<>();
    //     boolean processingSteps = false;
    //     boolean processingExpected = false;
    //     for (String rawLine : lines) {
    //         if (rawLine == null) {
    //             continue;
    //         }
    //         String line = rawLine.trim();
    //         // Ignore blank or line separators
    //         if (line.isEmpty() || line.equals("---") || line.equals("----")) {
    //             continue;
    //         }
    //         // ---------------------------------------------------------------
    //         // Detect Test Case Header (any messy markdown)
    //         // ---------------------------------------------------------------
    //         if (line.matches(".*Test Case.*\\d+.*")) {
    //             // Finalize previous test case
    //             if (current != null) {
    //                 current.setSteps(new ArrayList<>(steps));
    //                 current.setExpectedResult(new ArrayList<>(expectedResult));
    //                 testCases.add(current);
    //             }
    //             // Reset
    //             current = new TestCase();
    //             steps.clear();
    //             expectedResult.clear();
    //             processingSteps = false;
    //             processingExpected = false;
    //             // Extract test case number
    //             Matcher m = Pattern.compile("Test Case\\s*(\\d+)").matcher(line);
    //             if (m.find()) {
    //                 current.setTestCaseNo(m.group(1));
    //             } else {
    //                 current.setTestCaseNo("Unknown");
    //             }
    //             continue;
    //         }
    //         // ---------------------------------------------------------------
    //         // Requirement ID
    //         // ---------------------------------------------------------------
    //         if (line.matches(".*Requirement ID.*")) {
    //             if (current != null) {
    //                 current.setRequirementId(line.replaceAll(".*Requirement ID:\\s*", "").trim());
    //             }
    //             continue;
    //         }
    //         // ---------------------------------------------------------------
    //         // Test Case Name
    //         // ---------------------------------------------------------------
    //         if (line.matches(".*Test Case Name.*")) {
    //             if (current != null) {
    //                 current.setTestCaseName(line.replaceAll(".*Test Case Name:\\s*", "").trim());
    //             }
    //             continue;
    //         }
    //         // ---------------------------------------------------------------
    //         // Description
    //         // ---------------------------------------------------------------
    //         if (line.matches(".*Description.*")) {
    //             if (current != null) {
    //                 current.setDescription(line.replaceAll(".*Description:\\s*", "").trim());
    //             }
    //             continue;
    //         }
    //         // ---------------------------------------------------------------
    //         // Steps start
    //         // ---------------------------------------------------------------
    //         if (line.matches(".*Steps.*")) {
    //             processingSteps = true;
    //             processingExpected = false;
    //             continue;
    //         }
    //         // ---------------------------------------------------------------
    //         // Expected Results start
    //         // ---------------------------------------------------------------
    //         if (line.matches(".*Expected Results.*")) {
    //             processingSteps = false;
    //             processingExpected = true;
    //             continue;
    //         }
    //         // ---------------------------------------------------------------
    //         // Add Steps
    //         // ---------------------------------------------------------------
    //         if (processingSteps && current != null) {
    //             if (!line.matches(".*Expected Results.*") && !line.matches(".*Test Case.*")) {
    //                 steps.add(line);
    //             }
    //             continue;
    //         }
    //         // ---------------------------------------------------------------
    //         // Add Expected Results
    //         // ---------------------------------------------------------------
    //         if (processingExpected && current != null) {
    //             expectedResult.add(line);
    //         }
    //     }
    //     // ---------------------------------------------------------------
    //     // Final pending test case
    //     // ---------------------------------------------------------------
    //     if (current != null) {
    //         current.setSteps(new ArrayList<>(steps));
    //         current.setExpectedResult(new ArrayList<>(expectedResult));
    //         testCases.add(current);
    //     }
    //     return testCases;
    // }
    public List<TestCase> parseTestCases(String input) {

        List<TestCase> testCases = new ArrayList<>();
        String[] lines = input.split("\n");

        TestCase current = null;
        List<String> steps = new ArrayList<>();
        List<String> expected = new ArrayList<>();

        boolean inDescription = false;
        boolean inSteps = false;
        boolean inExpected = false;

        // Regex patterns that accept ANY characters before the field
        Pattern tcHeader = Pattern.compile(".*test\\s*case\\s*(\\d+).*", Pattern.CASE_INSENSITIVE);
        Pattern reqIdPattern = Pattern.compile(".*requirement\\s*id\\s*:(.*)", Pattern.CASE_INSENSITIVE);
        Pattern namePattern = Pattern.compile(".*test\\s*case\\s*name\\s*:(.*)", Pattern.CASE_INSENSITIVE);
        Pattern descPattern = Pattern.compile(".*description\\s*:(.*)", Pattern.CASE_INSENSITIVE);
        Pattern stepsPattern = Pattern.compile(".*steps\\s*:.*", Pattern.CASE_INSENSITIVE);
        Pattern expectedPattern = Pattern.compile(".*expected\\s*results\\s*:.*", Pattern.CASE_INSENSITIVE);

        for (String raw : lines) {

            if (raw == null) {
                continue;
            }

            String clean = raw.trim();
            if (clean.isEmpty() || clean.equals("---")) {
                continue;
            }

            // ==========================================================
            // TEST CASE HEADER DETECTION (generic)
            // Matches:
            // ### Test Case 1:
            // -- Test Case 1
            // »» Test Case 1:
            // Test Case 1
            // ==========================================================
            Matcher tcMatcher = tcHeader.matcher(clean);
            if (tcMatcher.matches()) {

                if (current != null) {
                    current.setSteps(new ArrayList<>(steps));
                    current.setExpectedResult(new ArrayList<>(expected));
                    testCases.add(current);
                }

                current = new TestCase();
                steps.clear();
                expected.clear();

                inDescription = inSteps = inExpected = false;

                current.setTestCaseNo(tcMatcher.group(1).trim());
                continue;
            }

            if (current == null) {
                continue;
            }

            // ==========================================================
            // REQUIREMENT ID
            // Accepts ANY prefix: -, *, ###, →, etc
            // ==========================================================
            Matcher reqM = reqIdPattern.matcher(clean);
            if (reqM.matches()) {
                current.setRequirementId(reqM.group(1).trim());
                inDescription = inSteps = inExpected = false;
                continue;
            }

            // ==========================================================
            // TEST CASE NAME
            // ==========================================================
            Matcher nameM = namePattern.matcher(clean);
            if (nameM.matches()) {
                current.setTestCaseName(nameM.group(1).trim());
                inDescription = inSteps = inExpected = false;
                continue;
            }

            // ==========================================================
            // DESCRIPTION
            // ==========================================================
            Matcher descM = descPattern.matcher(clean);
            if (descM.matches()) {
                current.setDescription(descM.group(1).trim());
                inDescription = true;
                inSteps = inExpected = false;
                continue;
            }

            if (inDescription && !stepsPattern.matcher(clean).matches()
                    && !expectedPattern.matcher(clean).matches()) {
                current.setDescription(current.getDescription() + " " + clean);
                continue;
            }

            // ==========================================================
            // STEPS START
            // Accepts ANY prefix for "Steps:"
            // ==========================================================
            if (stepsPattern.matcher(clean).matches()) {
                inSteps = true;
                inDescription = inExpected = false;
                continue;
            }

            if (inSteps && !expectedPattern.matcher(clean).matches()) {
                steps.add(clean.replaceFirst("^[^A-Za-z0-9]*", "").trim());
                continue;
            }

            // ==========================================================
            // EXPECTED RESULTS START
            // ==========================================================
            if (expectedPattern.matcher(clean).matches()) {
                inExpected = true;
                inSteps = inDescription = false;
                continue;
            }

            if (inExpected) {
                expected.add(clean.replaceFirst("^[^A-Za-z0-9]*", "").trim());
                continue;
            }
        }

        // finalize last case
        if (current != null) {
            current.setSteps(steps);
            current.setExpectedResult(expected);
            testCases.add(current);
        }

        return testCases;
    }
}
