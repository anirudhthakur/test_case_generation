package com.test_case_generation.vfie.controller;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.SessionAttributes;
import org.springframework.web.multipart.MultipartFile;

import com.test_case_generation.vfie.model.Defect;
import com.test_case_generation.vfie.model.ReportData;
import com.test_case_generation.vfie.model.TestCase;
import com.test_case_generation.vfie.service.BrainAutomationService;
import com.test_case_generation.vfie.service.PptxToWordConversionService;
import com.test_case_generation.vfie.service.TestCaseParser;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/api/files")
@SuppressWarnings("unused")
@SessionAttributes("userSessionData")
public class FileUploadController {

    private static final String UPLOAD_DIR = "C:\\Users\\anirudht\\Desktop\\test";  // Change this to your desired location
    private static final String CONVERTED_DIR = "C:\\Users\\anirudht\\Desktop\\test\\converted";  // Change this to your desired location
    //private static final String GenTestCases = "C:\\Users\\anirudht\\Desktop\\test\\TestCases";

    //public String docName;
    @Autowired
    private PptxToWordConversionService conversionService;
    @Autowired
    private BrainAutomationService brainAutomationService;
    @Autowired
    private TestCaseParser testCaseParser;

    public List<TestCase> test; //comment
    //public String response;
    public ReportData reportData;
    // public String response = """
    //                        **Test Case 1:**\r
    //                        - **Requirement ID:** ITANALYSIS-1933\r
    //                        - **Test Case Name:** Verify Red Family CPD Benefit Enhancements\r
    //                        - **Description:** Ensure that the enhancements to the Red Family CPD benefits are correctly implemented.\r
    //                        - **Steps:**\r
    //                        1. Log in to the system as an existing consumer customer.\r
    //                        2. Check the current Red Family discount.\r
    //                        3. Add a new mobile line.\r
    //                        4. Verify the new discount applied.\r
    //                        - **Expected Results:** The new \u20ac15 Red Family discount should be applied to the new mobile line, while the existing \u20ac20 discount remains for existing lines.\r
    //                        \r
    //                        **Test Case 2:**\r
    //                        - **Requirement ID:** ITANALYSIS-1934\r
    //                        - **Test Case Name:** Verify Enhanced Logic & High-Level Business Rules\r
    //                        - **Description:** Ensure that the enhanced logic and business rules for Red Family CPD are correctly implemented.\r
    //                        - **Steps:**\r
    //                        1. Log in to the system as an existing consumer customer.\r
    //                        2. Change the plan of an existing mobile line.\r
    //                        3. Verify the discount applied.\r
    //                        - **Expected Results:** The new \u20ac15 Red Family discount should be applied to the changed plan, while the existing \u20ac20 discount remains for other lines.\r
    //                        \r
    //                        **Test Case 3:**\r
    //                        - **Requirement ID:** ITANALYSIS-1935\r
    //                        - **Test Case Name:** Verify Adding Mobile BP Line\r
    //                        - **Description:** Ensure that adding a new mobile BP line triggers the correct discount.\r
    //                        - **Steps:**\r
    //                        1. Log in to the system as an existing consumer customer.\r
    //                        2. Add a new mobile BP line.\r
    //                        3. Verify the discount applied.\r
    //                        - **Expected Results:** The new \u20ac15 Red Family discount should be applied to the new mobile BP line.\r
    //                        \r
    //                        **Test Case 4:**\r
    //                        - **Requirement ID:** ITANALYSIS-1936\r
    //                        - **Test Case Name:** Verify Plan Change for Existing Mobile BP Customer\r
    //                        - **Description:** Ensure that changing the plan for an existing mobile BP customer triggers the correct discount.\r
    //                        - **Steps:**\r
    //                        1. Log in to the system as an existing consumer customer.\r
    //                        2. Change the plan of an existing mobile BP line.\r
    //                        3. Verify the discount applied.\r
    //                        - **Expected Results:** The new \u20ac15 Red Family discount should be applied to the changed plan.\r
    //                        \r
    //                        **Test Case 5:**\r
    //                        - **Requirement ID:** ITANALYSIS-1937\r
    //                        - **Test Case Name:** Verify Recommitment of Same Plan\r
    //                        - **Description:** Ensure that recommitting to the same plan triggers the correct discount.\r
    //                        - **Steps:**\r
    //                        1. Log in to the system as an existing consumer customer.\r
    //                        2. Recommit to the same plan for an existing mobile BP line.\r
    //                        3. Verify the discount applied.\r
    //                        - **Expected Results:** The new \u20ac15 Red Family discount should be applied to the recommitted plan.\r
    //                        \r
    //                        **Test Case 6:**\r
    //                        - **Requirement ID:** ITANALYSIS-1938\r
    //                        - **Test Case Name:** Verify Change of Ownership\r
    //                        - **Description:** Ensure that changing the ownership of a mobile BP line triggers the correct discount.\r
    //                        - **Steps:**\r
    //                        1. Log in to the system as an existing consumer customer.\r
    //                        2. Change the ownership of an existing mobile BP line.\r
    //                        3. Verify the discount applied.\r
    //                        - **Expected Results:** The new \u20ac15 Red Family discount should be applied to the new owner\u2019s account.\r
    //                        \r
    //                        **Test Case 7:**\r
    //                        - **Requirement ID:** ITANALYSIS-1939\r
    //                        - **Test Case Name:** Verify Cease/Port-out\r
    //                        - **Description:** Ensure that ceasing or porting out a mobile BP line triggers the correct discount removal.\r
    //                        - **Steps:**\r
    //                        1. Log in to the system as an existing consumer customer.\r
    //                        2. Cease or port out an existing mobile BP line.\r
    //                        3. Verify the discount removal.\r
    //                        - **Expected Results:** The \u20ac20 Red Family discount should be removed from the ceased or ported-out line.\r
    //                        \r
    //                        **Test Case 8:**\r
    //                        - **Requirement ID:** ITANALYSIS-1940\r
    //                        - **Test Case Name:** Verify Adding Fixed Line to Multi-Mobile Account\r
    //                        - **Description:** Ensure that adding a new fixed line to an existing multi-mobile account triggers the correct discount.\r
    //                        - **Steps:**\r
    //                        1. Log in to the system as an existing consumer customer.\r
    //                        2. Add a new fixed line to the account.\r
    //                        3. Verify the discount applied.\r
    //                        - **Expected Results:** The new \u20ac15 Red Family Converged discount should be applied to the new fixed line.\r
    //                        \r
    //                        **Test Case 9:**\r
    //                        - **Requirement ID:** ITANALYSIS-1941\r
    //                        - **Test Case Name:** Verify Adding Mobile BP Lines to Fixed Only Account\r
    //                        - **Description:** Ensure that adding new mobile BP lines to an existing fixed-only account triggers the correct discount.\r
    //                        - **Steps:**\r
    //                        1. Log in to the system as an existing consumer customer.\r
    //                        2. Add new mobile BP lines to the account.\r
    //                        3. Verify the discount applied.\r
    //                        - **Expected Results:** The new \u20ac15 Red Family Converged discount should be applied to the new mobile BP lines.\r
    //                        \r
    //                        **Test Case 10:**\r
    //                        - **Requirement ID:** ITANALYSIS-1942\r
    //                        - **Test Case Name:** Verify Adding Mobile BP Line(s) to Fixed + 1 Mobile Account\r
    //                        - **Description:** Ensure that adding new mobile BP line(s) to an existing fixed + 1 mobile account triggers the correct discount.\r
    //                        - **Steps:**\r
    //                        1. Log in to the system as an existing consumer customer.\r
    //                        2. Add new mobile BP line(s) to the account.\r
    //                        3. Verify the discount applied.\r
    //                        - **Expected Results:** The new \u20ac15 Red Family Converged discount should be applied to the new mobile BP line(s).\r
    //                        \r
    //                        **Test Case 11:**\r
    //                        - **Requirement ID:** ITANALYSIS-1943\r
    //                        - **Test Case Name:** Verify Fixed Plan Change for Converged Customer\r
    //                        - **Description:** Ensure that changing the fixed plan for an existing converged customer triggers the correct discount.\r
    //                        - **Steps:**\r
    //                        1. Log in to the system as an existing consumer customer.\r
    //                        2. Change the fixed plan of the account.\r
    //                        3. Verify the discount applied.\r
    //                        - **Expected Results:** The new \u20ac15 Red Family Converged discount should be applied to the changed fixed plan.\r
    //                        \r
    //                        **Test Case 12:**\r
    //                        - **Requirement ID:** ITANALYSIS-1944\r
    //                        - **Test Case Name:** Verify Mobile Plan Change for Converged Customer\r
    //                        - **Description:** Ensure that changing the mobile plan for an existing converged customer triggers the correct discount.\r
    //                        - **Steps:**\r
    //                        1. Log in to the system as an existing consumer customer.\r
    //                        2. Change the mobile plan of the account.\r
    //                        3. Verify the discount applied.\r
    //                        - **Expected Results:** The new \u20ac15 Red Family Converged discount should be applied to the changed mobile plan.\r
    //                        \r
    //                        **Test Case 13:**\r
    //                        - **Requirement ID:** ITANALYSIS-1945\r
    //                        - **Test Case Name:** Verify Cease of Fixed Plan for Converged Customer\r
    //                        - **Description:** Ensure that ceasing the fixed plan for an existing converged customer triggers the correct discount removal.\r
    //                        - **Steps:**\r
    //                        1. Log in to the system as an existing consumer customer.\r
    //                        2. Cease the fixed plan of the account.\r
    //                        3. Verify the discount removal.\r
    //                        - **Expected Results:** The \u20ac20 Red Family Converged discount should be removed from the ceased fixed plan.\r
    //                        \r
    //                        **Test Case 14:**\r
    //                        - **Requirement ID:** ITANALYSIS-1946\r
    //                        - **Test Case Name:** Verify Cease of Mobile Plan for Converged Customer\r
    //                        - **Description:** Ensure that ceasing the mobile plan for an existing converged customer triggers the correct discount removal.\r
    //                        - **Steps:**\r
    //                        1. Log in to the system as an existing consumer customer.\r
    //                        2. Cease the mobile plan of the account.\r
    //                        3. Verify the discount removal.\r
    //                        - **Expected Results:** The \u20ac20 Red Family Converged discount should be removed from the ceased mobile plan.\r
    //                        \r
    //                        **Test Case 15:**\r
    //                        - **Requirement ID:** ITANALYSIS-1947\r
    //                        - **Test Case Name:** Verify Change of Ownership for Converged Customer\r
    //                        - **Description:** Ensure that changing the ownership of a converged account triggers the correct discount.\r
    //                        - **Steps:**\r
    //                        1. Log in to the system as an existing consumer customer.\r
    //                        2. Change the ownership of the converged account.\r
    //                        3. Verify the discount applied.\r
    //                        - **Expected Results:** The new \u20ac15 Red Family Converged discount should be applied to the new owner\u2019s account.\r
    //                        \r
    //                        **Test Case 16:**\r
    //                        - **Requirement ID:** ITANALYSIS-1948\r
    //                        - **Test Case Name:** Verify Fixed Recommitment for Converged Customer\r
    //                        - **Description:** Ensure that recommitting to the same fixed plan for an existing converged customer triggers the correct discount.\r
    //                        - **Steps:**\r
    //                        1. Log in to the system as an existing consumer customer.\r
    //                        2. Recommit to the same fixed plan.\r
    //                        3. Verify the discount applied.\r
    //                        - **Expected Results:** The new \u20ac15 Red Family Converged discount should be applied to the recommitted fixed plan.\r
    //                        \r
    //                        **Test Case 17:**\r
    //                        - **Requirement ID:** ITANALYSIS-1949\r
    //                        - **Test Case Name:** Verify Mobile Recommitment for Converged Customer\r
    //                        - **Description:** Ensure that recommitting to the same mobile plan for an existing converged customer triggers the correct discount.\r
    //                        - **Steps:**\r
    //                        1. Log in to the system as an existing consumer customer.\r
    //                        2. Recommit to the same mobile plan.\r
    //                        3. Verify the discount applied.\r
    //                        - **Expected Results:** The new \u20ac15 Red Family Converged discount should be applied to the recommitted mobile plan.\r
    //                        \r
    //                        **Test Case 18:**\r
    //                        - **Requirement ID:** ITANALYSIS-1950\r
    //                        - **Test Case Name:** Verify Exclusion of Specific Mobile Plans from CPD Qualification\r
    //                        - **Description:** Ensure that specific mobile plans are excluded from CPD qualification.\r
    //                        - **Steps:**\r
    //                        1. Log in to the system as an existing consumer customer.\r
    //                        2. Attempt to add a new mobile plan that is excluded from CPD qualification.\r
    //                        3. Verify the discount applied.\r
    //                        - **Expected Results:** The excluded mobile plan should not qualify for any CPD discount.\r
    //                        \r
    //                        **Test Case 19:**\r
    //                        - **Requirement ID:** ITANALYSIS-1951\r
    //                        - **Test Case Name:** Verify Digital & Assisted Channel Alignment\r
    //                        - **Description:** Ensure that digital and assisted channels are aligned for Red Family CPD benefits.\r
    //                        - **Steps:**\r
    //                        1. Log in to the system via digital channel.\r
    //                        2. Add a new mobile line.\r
    //                        3. Verify the discount applied.\r
    //                        4. Log in to the system via assisted channel.\r
    //                        5. Add a new mobile line.\r
    //                        6. Verify the discount applied.\r
    //                        - **Expected Results:** The new \u20ac15 Red Family discount should be applied consistently across both digital and assisted channels.\r
    //                        \r
    //                        **Test Case 20:**\r
    //                        - **Requirement ID:** ITANALYSIS-1952\r
    //                        - **Test Case Name:** Verify Comms, Billing & Reporting\r
    //                        - **Description:** Ensure that communications, billing, and reporting are correctly updated for the new Red Family CPD benefits.\r
    //                        - **Steps:**\r
    //                        1. Log in to the system as an existing consumer customer.\r
    //                        2. Add a new mobile line.\r
    //                        3. Verify the welcome letter, contract summary, and billing invoice.\r
    //                        - **Expected Results:** The welcome letter, contract summary, and billing invoice should reflect the new \u20ac15 Red Family discount.\r
    //                        \r
    //                        **Test Case 21:**\r
    //                        - **Requirement ID:** ITANALYSIS-1953\r
    //                        - **Test Case Name:** Verify Adding Mobile BP Lines for New Customer\r
    //                        - **Description:** Ensure that adding new mobile BP lines for a new customer triggers the correct discount.\r
    //                        - **Steps:**\r
    //                        1. Register as a new consumer customer.\r
    //                        2. Add new mobile BP lines.\r
    //                        3. Verify the discount applied.\r
    //                        - **Expected Results:** The new \u20ac15 Red Family discount should be applied to the new mobile BP lines.\r
    //                        \r
    //                        **Test Case 22:**\r
    //                        - **Requirement ID:** ITANALYSIS-1959\r
    //                        - **Test Case Name:** Verify Portal Legacy & WEF Red Family Benefits\r
    //                        - **Description:** Ensure that the Red Family benefits are correctly applied in Portal Legacy and WEF.\r
    //                        - **Steps:**\r
    //                        1. Log in to the system via Portal Legacy.\r
    //                        2. Add a new mobile line.\r
    //                        3. Verify the discount applied.\r
    //                        4. Log in to the system via WEF.\r
    //                        5. Add a new mobile line.\r
    //                        6. Verify the discount applied.\r
    //                        - **Expected Results:** The new \u20ac15 Red Family discount should be applied consistently across both Portal Legacy and WEF.\r
    //                        \r
    //                        **Test Case 23:**\r
    //                        - **Requirement ID:** ITANALYSIS-1960\r
    //                        - **Test Case Name:** Verify Portal Legacy & WEF Converged Benefits\r
    //                        - **Description:** Ensure that the Converged benefits are correctly applied in Portal Legacy and WEF.\r
    //                        - **Steps:**\r
    //                        1. Log in to the system via Portal Legacy.\r
    //                        2. Add a new fixed line.\r
    //                        3. Verify the discount applied.\r
    //                        4. Log in to the system via WEF.\r
    //                        5. Add a new fixed line.\r
    //                        6. Verify the discount applied.\r
    //                        - **Expected Results:** The new \u20ac15 Red Family Converged discount should be applied consistently across both Portal Legacy and WEF.\r
    //                        \r
    //                        **Test Case 24:**\r
    //                        - **Requirement ID:** ITANALYSIS-1961\r
    //                        - **Test Case Name:** Verify MVA10 & OneApp Red Family Benefits\r
    //                        - **Description:** Ensure that the Red Family benefits are correctly applied in MVA10 and OneApp.\r
    //                        - **Steps:**\r
    //                        1. Log in to the system via MVA10.\r
    //                        2. Add a new mobile line.\r
    //                        3. Verify the discount applied.\r
    //                        4. Log in to the system via OneApp.\r
    //                        5. Add a new mobile line.\r
    //                        6. Verify the discount applied.\r
    //                        - **Expected Results:** The new \u20ac15 Red Family discount should be applied consistently across both MVA10 and OneApp.\r
    //                        \r
    //                        **Test Case 25:**\r
    //                        - **Requirement ID:** ITANALYSIS-1962\r
    //                        - **Test Case Name:** Verify MVA10 & OneApp Converged Benefits\r
    //                        - **Description:** Ensure that the Converged benefits are correctly applied in MVA10 and OneApp.\r
    //                        - **Steps:**\r
    //                        1. Log in to the system via MVA10.\r
    //                        2. Add a new fixed line.\r
    //                        3. Verify the discount applied.\r
    //                        4. Log in to the system via OneApp.\r
    //                        5. Add a new fixed line.\r
    //                        6. Verify the discount applied.\r
    //                        - **Expected Results:** The new \u20ac15 Red Family Converged discount should be applied consistently across both MVA10 and OneApp.\r
    //                        \r
    //                        **Test Case 26:**\r
    //                        - **Requirement ID:** ITANALYSIS-1963\r
    //                        - **Test Case Name:** Verify UFE Retail & Contact Centre Red Family Benefits\r
    //                        - **Description:** Ensure that the Red Family benefits are correctly applied in UFE Retail and Contact Centre.\r
    //                        - **Steps:**\r
    //                        1. Log in to the system via UFE Retail.\r
    //                        2. Add a new mobile line.\r
    //                        3. Verify the discount applied.\r
    //                        4. Log in to the system via Contact Centre.\r
    //                        5. Add a new mobile line.\r
    //                        6. Verify the discount applied.\r
    //                        - **Expected Results:** The new \u20ac15 Red Family discount should be applied consistently across both UFE Retail and Contact Centre.\r
    //                        \r
    //                        **Test Case 27:**\r
    //                        - **Requirement ID:** ITANALYSIS-1964\r
    //                        - **Test Case Name:** Verify UFE Retail & Contact Centre Converged Benefits\r
    //                        - **Description:** Ensure that the Converged benefits are correctly applied in UFE Retail and Contact Centre.\r
    //                        - **Steps:**\r
    //                        1. Log in to the system via UFE Retail.\r
    //                        2. Add a new fixed line.\r
    //                        3. Verify the discount applied.\r
    //                        4. Log in to the system via Contact Centre.\r
    //                        5. Add a new fixed line.\r
    //                        6. Verify the discount applied.\r
    //                        - **Expected Results:** The new \u20ac15 Red Family Converged discount should be applied consistently across both UFE Retail and Contact Centre.\r
    //                        \r
    //                        **Test Case 28:**\r
    //                        - **Requirement ID:** ITANALYSIS-1965\r
    //                        - **Test Case Name:** Verify Customer Comms - Welcome Letter/Contract Summary/Contract/Re-Contract\r
    //                        - **Description:** Ensure that customer communications are correctly updated for the new Red Family CPD benefits.\r
    //                        - **Steps:**\r
    //                        1. Log in to the system as an existing consumer customer.\r
    //                        2. Add a new mobile line.\r
    //                        3. Verify the welcome letter, contract summary, and contract.\r
    //                        - **Expected Results:** The welcome letter, contract summary, and contract should reflect the new \u20ac15 Red Family discount.\r
    //                        \r
    //                        **Test Case 29:**\r
    //                        - **Requirement ID:** ITANALYSIS-1966\r
    //                        - **Test Case Name:** Verify Billing & Invoice Validation\r
    //                        - **Description:** Ensure that billing and invoice validation are correctly updated for the new Red Family CPD benefits.\r
    //                        - **Steps:**\r
    //                        1. Log in to the system as an existing consumer customer.\r
    //                        2. Add a new mobile line.\r
    //                        3. Verify the billing invoice.\r
    //                        - **Expected Results:** The billing invoice should reflect the new \u20ac15 Red Family discount.\r
    //                        \r
    //                        **Test Case 30:**\r
    //                        - **Requirement ID:** ITANALYSIS-1967\r
    //                        - **Test Case Name:** Verify BI&A Reporting Enhancements\r
    //                        - **Description:** Ensure that BI&A reporting enhancements are correctly implemented for the new Red Family CPD benefits.\r
    //                        - **Steps:**\r
    //                        1. Log in to the BI&A reporting system.\r
    //                        2. Generate a report for Red Family discounts.\r
    //                        3. Verify the report.\r
    //                        - **Expected Results:** The report should reflect both the new \u20ac15 Red Family discount and the existing \u20ac20 Red Family discount.\r
    //                        \r
    //                        **Test Case 31:**\r
    //                        - **Requirement ID:** ITANALYSIS-1968\r
    //                        - **Test Case Name:** Verify Digital Content Updates - Anonymous User\r
    //                        - **Description:** Ensure that digital content updates are correctly implemented for anonymous users.\r
    //                        - **Steps:**\r
    //                        1. Access the digital portal as an anonymous user.\r
    //                        2. Navigate to the Red Family benefits section.\r
    //                        3. Verify the content.\r
    //                        - **Expected Results:** The content should reflect the new \u20ac15 Red Family discount.\r
    //                        \r
    //                        **Test Case 32:**\r
    //                      - **Requirement ID:** ITANALYSIS-1969\r
    //                      - **Test Case Name:** Validate Digital Content Updates for Logged-In Users\r
    //                      - **Description:** Verify that the digital content updates for the Red Family benefits are correctly displayed to logged-in users.\r
    //                      - **Steps:**\r
    //                      1. Log in to the digital portal.\r
    //                      2. Navigate to the Red Family benefits section.\r
    //                      3. Review the content displayed.\r
    //                      - **Expected Results:** The content accurately reflects the updated Red Family benefits for logged-in users.\r
    //                      \r
    //                      **Test Case 33:**\r
    //                      - **Requirement ID:** ITANALYSIS-1950\r
    //                      - **Test Case Name:** Validate Exclusion of Specific Mobile Plans from CPD Qualification\r
    //                      - **Description:** Verify that specific SIMO, MBB, and Always Connected plans are excluded from the Red Family CPD qualification rules.\r
    //                      - **Steps:**\r
    //                      1. Attempt to add a new subscription with a SIMO, MBB, or Always Connected plan.\r
    //                      2. Check if the subscription qualifies for the Red Family benefit.\r
    //                      - **Expected Results:** The subscription does not qualify for the Red Family benefit, and the exclusion is correctly enforced.\r
    //                      \r
    //                      **Test Case 34:**\r
    //                      - **Requirement ID:** ITANALYSIS-1951\r
    //                      - **Test Case Name:** Validate Digital & Assisted Channel Alignment for Red Family Benefits\r
    //                      - **Description:** Verify that the digital and assisted channels are aligned in offering the Red Family benefits.\r
    //                      - **Steps:**\r
    //                      1. Access the digital portal and assisted channels.\r
    //                      2. Perform actions that qualify for the Red Family benefits.\r
    //                      3. Compare the benefits offered in both channels.\r
    //                      - **Expected Results:** The Red Family benefits are consistently offered across both digital and assisted channels.\r
    //                      \r
    //                      **Test Case 35:**\r
    //                      - **Requirement ID:** ITANALYSIS-1952\r
    //                      - **Test Case Name:** Validate Comms, Billing & Reporting for Red Family Benefits\r
    //                      - **Description:** Verify that the communication, billing, and reporting systems are updated to reflect the Red Family benefits.\r
    //                      - **Steps:**\r
    //                      1. Complete an order that qualifies for the Red Family benefit.\r
    //                      2. Generate the necessary communications, billing, and reports.\r
    //                      3. Review the generated documents.\r
    //                      - **Expected Results:** The communications, billing, and reports accurately reflect the Red Family benefits.\r
    //                      \r
    //                      **Test Case 36:**\r
    //                      - **Requirement ID:** ITANALYSIS-1953\r
    //                      - **Test Case Name:** Validate New Mobile BP Customer Adding Mobile BP Lines\r
    //                      - **Description:** Verify that new Mobile BP customers can add Mobile BP lines that qualify for the Red Family benefit.\r
    //                      - **Steps:**\r
    //                      1. Create a new Mobile BP customer account.\r
    //                      2. Add new Mobile BP lines to the account.\r
    //                      3. Ensure the new lines qualify for the Red Family benefit.\r
    //                      - **Expected Results:** The new Mobile BP lines are added successfully, and the Red Family benefit is applied correctly.\r
    //                        """;

    @GetMapping("/")
    public String home() {
        return "index";
    }

    // Initialize session attributes when a new session starts
    @ModelAttribute("userSessionData")
    public Map<String, Object> initializeSession() {
        return new HashMap<>();  // Create an empty map to store session data
    }

    @PostMapping("/upload")
    @SuppressWarnings("CallToPrintStackTrace")
    public ResponseEntity<?> postMethodName(@RequestParam("file") MultipartFile file, @ModelAttribute("userSessionData") Map<String, Object> sessionData) {
        //TODO: process POST request

        Map<String, Object> res = new HashMap<>();
        if (file == null || file.isEmpty()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ResponseMessage("Please select a valid Docx file."));
        }

        // Now check the filename safely
        String fileName = file.getOriginalFilename();
        if (fileName == null || !fileName.endsWith(".docx")) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ResponseMessage("Please select a valid Docx file."));
        }

        try {
            // Ensure the upload directory exists
            Path path = Paths.get(UPLOAD_DIR);
            if (!Files.exists(path)) {
                Files.createDirectories(path);
            }

            // Save the file to the upload directory
            String filePath = UPLOAD_DIR + File.separator + fileName;
            String docName = filePath;
            Files.write(Paths.get(filePath), file.getBytes());

            // Store the uploaded file name in the session
            sessionData.put("docName", filePath);

            File wordFile = new File(filePath);
            res.put("success", true);
            return ResponseEntity.ok(res);

        } catch (IOException e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ResponseMessage("Failed to upload and convert file."));
        }

    }

    @PostMapping("/upload-and-convert")
    @SuppressWarnings("CallToPrintStackTrace")
    public ResponseEntity<?> uploadAndConvertFile(@RequestParam("file") MultipartFile file, @ModelAttribute("userSessionData") Map<String, Object> sessionData) {
        // First check if file is null or empty
        Map<String, Object> res = new HashMap<>();
        if (file == null || file.isEmpty()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ResponseMessage("Please select a valid PPT file."));
        }

        // Now check the filename safely
        String fileName = file.getOriginalFilename();
        if (fileName == null || !fileName.endsWith(".pptx")) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ResponseMessage("Please select a valid PPT file."));
        }

        try {
            // Ensure the upload directory exists
            Path path = Paths.get(UPLOAD_DIR);
            if (!Files.exists(path)) {
                Files.createDirectories(path);
            }

            // Save the file to the upload directory
            String filePath = UPLOAD_DIR + File.separator + fileName;
            Files.write(Paths.get(filePath), file.getBytes());

            // Now convert the uploaded PPTX file to Word (DOCX)
            String convertedFilePath = CONVERTED_DIR + File.separator + fileName.replace(".pptx", ".docx");
            sessionData.put("docName", convertedFilePath);

            // Call the conversion service
            File pptxFile = new File(filePath);
            File wordFile = conversionService.convertPptxToWord(pptxFile, convertedFilePath);
            res.put("success", true);
            return ResponseEntity.ok(res);

        } catch (IOException e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ResponseMessage("Failed to upload and convert file."));
        }
    }

    @PostMapping("/asklisa")
    @SuppressWarnings("CallToPrintStackTrace")
    public ResponseEntity<?> handlePromptMessage(@RequestBody(required = false) Map<String, String> requestBody, @ModelAttribute("userSessionData") Map<String, Object> sessionData) {
        // Extract message from the JSON body
        String message = requestBody != null ? requestBody.get("message") : null;

        if (message == null || message.trim().isEmpty()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ResponseMessage("Prompt message cannot be empty."));
        }

        message += "based on the document in the format  **Test Case 1:  - **Requirement ID:**  - **Test Case Name:**  - **Description:** - **Steps:** - **Expected Results:** ";
        String docName = (String) sessionData.get("docName");

        if (docName == null || docName.isEmpty()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new ResponseMessage("No document found in session. Please upload a document first."));
        }

        try {
            // Process the message

            String response = brainAutomationService.uploadFile(message, docName);
//             String response = """
//                     Below are the test cases derived strictly from the provided HLIA ITR-3955 (VeloCloud SDWAN) document.

// ---
// ### **Test Case 1:**
// - **Requirement ID:** VELO-01
// - **Test Case Name:** Single Ticket Generation for VCO Device Outage
// - **Description:** Validate that when an outage is detected on VCO for a device, only one ticket is generated in SNOW, not separate tickets for underlay and SD device.
// - **Steps:**
// 1. Simulate an underlay connectivity outage (e.g., IPVPN/DIA/Switched Ethernet) connected to an SD CPE.
// 2. Trigger a corresponding SD device alert in VCO.
// 3. Allow alerts/events to flow via TMF621 API through Harlock to SNOW.
// 4. Observe ticket creation behavior in SNOW.
// 5. Verify ticket correlation logic.
// - **Expected Results:**
// - Only one incident ticket is created in SNOW.
// - Ticket clearly indicates whether the issue is underlay connectivity or SD device related.
// - No duplicate tickets are generated for the same outage event.
// ---
// ### **Test Case 2:**
// - **Requirement ID:** VELO-02
// - **Test Case Name:** Auto-Relation of Underlay Outage to SD Overlay
// - **Description:** Validate that an underlay outage is automatically related to the SD overlay service in SNOW.
// - **Steps:**
// 1. Create an outage on an underlay service (IPVPN, DIA, Business Broadband).
// 2. Ensure underlay service is linked to SD CPE in inventory (CMDB via TMF638).
// 3. Allow event propagation to SNOW.
// 4. Review created SNOW ticket.
// - **Expected Results:**
// - SNOW ticket reflects impact on SD overlay service.
// - Underlay and overlay services are correctly related in CMDB.
// - No separate uncorrelated ticket is generated.
//                     """;
            sessionData.put("response", response);
            List<TestCase> testCases = testCaseParser.parseTestCases(response);
            sessionData.put("testCases", testCases);

            // Return response
            return ResponseEntity.status(HttpStatus.OK).body(new ResponseMessage(response));
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ResponseMessage("Error processing the prompt: " + e.getMessage()));
        }
    }

    @PostMapping("/edit-test-cases")
    @SuppressWarnings("CallToPrintStackTrace")

    public ResponseEntity<?> uploadFile(@RequestParam("file") MultipartFile file, @ModelAttribute("userSessionData") Map<String, Object> sessionData, Model model) {
        try {
            if (file.isEmpty()) {

                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ResponseMessage("File is empty"));
            }

            List<TestCase> testCases = processExcelFile(file);
            sessionData.put("testCases", testCases);
            //test = processExcelFile(file);
            // for (TestCase testCase : testCases) {
            //     System.out.println(testCase.toString());  // This will print each TestCase object
            // }

            return ResponseEntity.status(HttpStatus.OK).body(new ResponseMessage("success"));

        } catch (IOException e) {
            e.printStackTrace();

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ResponseMessage("Error processing the file: " + e.getMessage()));
        }
    }

    @GetMapping("/generated-test-cases")
    public String generatedTestCases(Model model, @ModelAttribute("userSessionData") Map<String, Object> sessionData) {
        // Process the message (e.g., generate test cases or prepare data)
        //String response = (String) sessionData.get("response"); uncomment

        // if (response == null || response.isEmpty()) {
        //     return ResponseEntity.status(HttpStatus.BAD_REQUEST)
        //             .body(new ResponseMessage("No document found in session. Please upload a document first."));
        // }
        //List<TestCase> testCases = testCaseParser.parseTestCases(response);
        //sessionData.put("testCases", testCases);
        List<TestCase> testCases = (List<TestCase>) sessionData.get("testCases");
        for (TestCase testCase : testCases) {
            System.out.println("Test Case No: " + testCase.getTestCaseNo());
            System.out.println("Requirement ID: " + testCase.getRequirementId());
            System.out.println("Test Case Name: " + testCase.getTestCaseName());
            System.out.println("Description: " + testCase.getDescription());
            System.out.println("Steps: " + testCase.getSteps());
            System.out.println("Expected Result: " + testCase.getExpectedResult());
            System.out.println();
        }
        //System.out.println(response);
        model.addAttribute("testCases", testCases);

        // Pass data to a template (e.g., Thymeleaf or return a JSON response)
        return "generatedTestCases"; // Name of the HTML/Thymeleaf template
    }

    @GetMapping("/update-test-cases")
    public String updateTestCases(Model model, @ModelAttribute("userSessionData") Map<String, Object> sessionData) {
        // Process the message (e.g., generate test cases or prepare data)
        @SuppressWarnings("unchecked")
        List<TestCase> testcases = (List<TestCase>) sessionData.get("testCases");
        for (TestCase testCase : testcases) {
            System.out.println(testCase.toString());  // This will print each TestCase object
        }

        //System.out.println(response);
        model.addAttribute("testCases", testcases);

        // Pass data to a template (e.g., Thymeleaf or return a JSON response)
        return "generatedTestCases"; // Name of the HTML/Thymeleaf template
    }

    // @GetMapping("/export")
    // public ResponseEntity<byte[]> exportTestCasesToExcel(@ModelAttribute("userSessionData") Map<String, Object> sessionData) throws IOException {
    //     ByteArrayOutputStream outputStream;
    //     try ( //List<TestCase> testCases = ExcelUtil.readTestCases(); // Read test cases from Excel or database
    //             @SuppressWarnings("unchecked") Workbook workbook = new XSSFWorkbook()) {
    //         org.apache.poi.ss.usermodel.Sheet sheet = workbook.createSheet("Test Cases");
    //         // Creating header row
    //         Row headerRow = sheet.createRow(0);
    //         String[] headers = {"Test Case ID", "Requirement ID", "Test Case Name", "Description", "Steps", "Expected Result"};
    //         for (int i = 0; i < headers.length; i++) {
    //             headerRow.createCell(i).setCellValue(headers[i]);
    //         }   // Writing test case data
    //         int rowIdx = 1;
    //         @SuppressWarnings("unchecked")
    //         List<TestCase> testCases = (List<TestCase>) sessionData.get("testCases");
    //         for (TestCase testCase : testCases) {
    //             Row row = sheet.createRow(rowIdx++);
    //             row.createCell(0).setCellValue(testCase.getTestCaseNo());
    //             row.createCell(1).setCellValue(testCase.getRequirementId());
    //             row.createCell(2).setCellValue(testCase.getTestCaseName());
    //             row.createCell(3).setCellValue(testCase.getDescription());
    //             String steps = String.join("\n", testCase.getSteps());  // Join steps with newline separator
    //             row.createCell(4).setCellValue(steps);  // Set the steps as a string
    //             row.createCell(5).setCellValue(testCase.getExpectedResult());
    //         }   // Convert workbook to byte array
    //         outputStream = new ByteArrayOutputStream();
    //         workbook.write(outputStream);
    //     }
    //     byte[] excelContent = outputStream.toByteArray();
    //     // Return Excel file as a downloadable response
    //     return ResponseEntity.ok()
    //             .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=test_cases.xlsx")
    //             .contentType(MediaType.APPLICATION_OCTET_STREAM)
    //             .body(excelContent);
    // }
    @GetMapping("/export")
    public ResponseEntity<byte[]> exportTestCasesToExcel(@ModelAttribute("userSessionData") Map<String, Object> sessionData) throws IOException {
        ByteArrayOutputStream outputStream;
        try (Workbook workbook = new XSSFWorkbook()) {
            Sheet sheet = workbook.createSheet("Test Cases");

            @SuppressWarnings("unchecked")
            List<TestCase> testCases = (List<TestCase>) sessionData.get("testCases");

            if (testCases == null || testCases.isEmpty()) {
                return ResponseEntity.badRequest().body("No test cases available for export.".getBytes());
            }

            // Extract channels from the first test case
            List<String> channelNames = new ArrayList<>(testCases.get(0).getChannels().keySet());

            // Creating header row
            Row headerRow = sheet.createRow(0);
            String[] headers = {"Test Case ID", "Requirement ID", "Test Case Name", "Description", "Steps", "Expected Result"};

            int colIdx = 0;
            for (String header : headers) {
                headerRow.createCell(colIdx++).setCellValue(header);
            }

            // Add channel names as headers
            for (String channel : channelNames) {
                headerRow.createCell(colIdx++).setCellValue(channel);
            }

            // Writing test case data
            int rowIdx = 1;
            for (TestCase testCase : testCases) {
                Row row = sheet.createRow(rowIdx++);
                colIdx = 0;
                row.createCell(colIdx++).setCellValue(testCase.getTestCaseNo());
                row.createCell(colIdx++).setCellValue(testCase.getRequirementId());
                row.createCell(colIdx++).setCellValue(testCase.getTestCaseName());
                row.createCell(colIdx++).setCellValue(testCase.getDescription());
                row.createCell(colIdx++).setCellValue(String.join("\n", testCase.getSteps())); // Steps
                //row.createCell(colIdx++).setCellValue(testCase.getExpectedResult());
                row.createCell(colIdx++).setCellValue(String.join("\n", testCase.getExpectedResult()));

                // Populate channel values
                for (String channel : channelNames) {
                    boolean isSelected = testCase.getChannels().getOrDefault(channel, false);
                    row.createCell(colIdx++).setCellValue(isSelected ? "No Run" : "False");
                }
            }

            // Convert workbook to byte array
            outputStream = new ByteArrayOutputStream();
            workbook.write(outputStream);
        }

        byte[] excelContent = outputStream.toByteArray();

        // Return Excel file as a downloadable response
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=test_cases.xlsx")
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(excelContent);
    }

    @PostMapping("/testcases/update")
    public ResponseEntity<ResponseMessage> updateTestCases(@RequestBody List<TestCase> updatedtestCases, @ModelAttribute("userSessionData") Map<String, Object> sessionData) {

        try {
            //testCaseService.updateTestCases(testCases);  // Process the update
            sessionData.put("testCases", updatedtestCases);

            //
            for (TestCase testCase : updatedtestCases) {
                System.out.println(testCase.toString());  // This will print each TestCase object
            }
            return ResponseEntity.ok(new ResponseMessage("Test cases updated successfully"));
        } catch (Exception e) {

            return ResponseEntity.ok(new ResponseMessage("Test cases not updated!!"));
        }
    }

    // private List<TestCase> processExcelFile(MultipartFile file) throws IOException {
    //     List<TestCase> temp = new ArrayList<>();
    //     // Read the Excel file
    //     try (Workbook workbook = new XSSFWorkbook(file.getInputStream())) {
    //         Sheet sheet = workbook.getSheetAt(0); // Assuming first sheet
    //         // Skip the first row (header)
    //         for (int i = 1; i < sheet.getPhysicalNumberOfRows(); i++) {
    //             Row row = sheet.getRow(i);
    //             TestCase testCase = new TestCase();
    //             testCase.setTestCaseNo(row.getCell(0).getStringCellValue());
    //             testCase.setRequirementId(row.getCell(1).getStringCellValue());
    //             testCase.setTestCaseName(row.getCell(2).getStringCellValue());
    //             testCase.setDescription(row.getCell(3).getStringCellValue());
    //             // Assuming steps are in the 5th column and are stored as comma-separated values
    //             String stepsCellValue = row.getCell(4).getStringCellValue();
    //             List<String> steps = Arrays.asList(stepsCellValue.split("\n"));
    //             testCase.setSteps(steps);
    //             testCase.setExpectedResult(row.getCell(5).getStringCellValue());
    //             temp.add(testCase);
    //         }
    //     }
    //     return temp;
    // }
    private List<TestCase> processExcelFile(MultipartFile file) throws IOException {
        List<TestCase> temp = new ArrayList<>();

        // Read the Excel file
        try (Workbook workbook = new XSSFWorkbook(file.getInputStream())) {
            Sheet sheet = workbook.getSheetAt(0); // Assuming first sheet
            Row headerRow = sheet.getRow(0); // Get the header row

            // Identify channel columns dynamically
            int totalColumns = headerRow.getPhysicalNumberOfCells();
            int fixedColumns = 6; // The first 6 columns are fixed attributes
            List<String> channelNames = new ArrayList<>();

            for (int colIdx = fixedColumns; colIdx < totalColumns; colIdx++) {
                channelNames.add(headerRow.getCell(colIdx).getStringCellValue());
            }

            // Process each row (skip header row)
            for (int i = 1; i < sheet.getPhysicalNumberOfRows(); i++) {
                Row row = sheet.getRow(i);
                if (row == null) {
                    continue;
                }

                TestCase testCase = new TestCase();
                testCase.setTestCaseNo(row.getCell(0).getStringCellValue());
                testCase.setRequirementId(row.getCell(1).getStringCellValue());
                testCase.setTestCaseName(row.getCell(2).getStringCellValue());
                testCase.setDescription(row.getCell(3).getStringCellValue());

                // Read steps from 5th column (newline-separated)
                String stepsCellValue = row.getCell(4).getStringCellValue();
                List<String> steps = Arrays.asList(stepsCellValue.split("\n"));
                testCase.setSteps(steps);

                //testCase.setExpectedResult(row.getCell(5).getStringCellValue());
                String expectedResultCellValue = row.getCell(5).getStringCellValue();
                List<String> ExpectedResult = Arrays.asList(expectedResultCellValue.split("\n"));
                testCase.setExpectedResult(ExpectedResult);
                // Process channel values
                Map<String, Boolean> channels = new HashMap<>();
                for (int j = 0; j < channelNames.size(); j++) {
                    String channelValue = row.getCell(fixedColumns + j).getStringCellValue().trim();
                    channels.put(channelNames.get(j), !"False".equalsIgnoreCase(channelValue)); // Anything except "False" is treated as true
                }
                testCase.setChannels(channels);

                temp.add(testCase);
            }
        }

        return temp;
    }

    @PostMapping("/getReport")
    public ResponseEntity<?> getReport(@RequestParam("file") MultipartFile file, Model model, @ModelAttribute("userSessionData") Map<String, Object> sessionData) {
        try {
            reportData = processReportFile(file); // Process the file and extract required data
            sessionData.put("reportData", reportData);
            System.out.println(reportData);
            return ResponseEntity.ok().build(); // Indicate success
        } catch (IOException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error processing report");
        }
    }

    @GetMapping("/report")
    public String showReportPage(Model model, @ModelAttribute("userSessionData") Map<String, Object> sessionData) {

        System.out.println(reportData);
        if (reportData != null) {

            model.addAttribute("reportData", reportData);
            model.addAttribute("defects", reportData.getDefects());

            // Clear after use
        }
        return "report"; // Load the report.html Thymeleaf template
    }

    // 
    public ReportData processReportFile(MultipartFile file) throws IOException {
        Workbook workbook = new XSSFWorkbook(file.getInputStream());
        Sheet sheet = workbook.getSheetAt(0);
        Sheet sheet2 = workbook.getSheetAt(1);
        Sheet sheet3 = workbook.getSheetAt(2);
        Map<String, Integer> statusCounts = new HashMap<>(); // For pie chart
        Map<String, Map<String, Integer>> channelWiseStatusCounts = new HashMap<>(); // For bar chart
        Map<String, Integer> defectStatusCount = new HashMap<>();
        Map<String, Integer> severityCount = new HashMap<>();
        Map<String, Integer> applicationCount = new HashMap<>();
        List<String> channelNames = new ArrayList<>();
        List<Defect> defectList = new ArrayList<>();

        String itrName = "";
        String rag = "";
        List<String> highlights = new ArrayList<>();
        List<String> risks = new ArrayList<>();

        if (sheet.getPhysicalNumberOfRows() < 2) {
            workbook.close();
            return new ReportData(statusCounts, channelWiseStatusCounts, defectList, defectStatusCount, severityCount, applicationCount, itrName, highlights, risks, rag);
        }

        // Identify channel columns using the header row (first row)
        Row headerRow = sheet.getRow(0);
        for (int col = 6; col < headerRow.getPhysicalNumberOfCells(); col++) {
            Cell cell = headerRow.getCell(col);
            if (cell != null && cell.getCellType() == CellType.STRING) {
                String channelName = cell.getStringCellValue().trim();
                if (!channelName.isEmpty()) {
                    channelNames.add(channelName);
                    channelWiseStatusCounts.put(channelName, new HashMap<>());
                }
            }
        }

        System.out.println("Detected Channels: " + channelNames);

        // Read row data and store counts per channel and overall status counts
        for (int i = 1; i < sheet.getPhysicalNumberOfRows(); i++) {
            Row row = sheet.getRow(i);
            if (row != null) {
                for (int colIndex = 6; colIndex < 6 + channelNames.size(); colIndex++) {
                    Cell channelCell = row.getCell(colIndex);
                    if (channelCell != null && channelCell.getCellType() == CellType.STRING) {
                        String status = channelCell.getStringCellValue().trim();
                        if (!status.equalsIgnoreCase("False")) { // Exclude "False" statuses
                            // Update overall status counts for pie chart
                            statusCounts.put(status, statusCounts.getOrDefault(status, 0) + 1);

                            // Update channel-wise status counts for bar chart
                            String channelName = channelNames.get(colIndex - 6);
                            Map<String, Integer> statusMap = channelWiseStatusCounts.get(channelName);
                            statusMap.put(status, statusMap.getOrDefault(status, 0) + 1);
                        }
                    }
                }
            }
        }
        if (sheet2.getPhysicalNumberOfRows() > 1) {
            for (int i = 1; i < sheet2.getPhysicalNumberOfRows(); i++) {
                Row row = sheet2.getRow(i);
                if (row != null) {
                    String defectId = getCellValue(row, 0);
                    String detectedOnDate = getCellValue(row, 1);
                    String status = getCellValue(row, 2);
                    String severity = getCellValue(row, 3);
                    String application = getCellValue(row, 4);
                    String summary = getCellValue(row, 5);
                    String latestUpdate = getCellValue(row, 6);
                    String deploymentCritical = getCellValue(row, 7);
                    String scenariosBlocked = getCellValue(row, 8);

                    Defect defect = new Defect(defectId, detectedOnDate, status, severity,
                            application, summary, latestUpdate,
                            deploymentCritical, scenariosBlocked);
                    defectList.add(defect);
                    defectStatusCount.put(status, defectStatusCount.getOrDefault(status, 0) + 1);
                    severityCount.put(severity, severityCount.getOrDefault(severity, 0) + 1);

                    if ("Open".equalsIgnoreCase(status)) { // Only count open defects by application
                        applicationCount.put(application, applicationCount.getOrDefault(application, 0) + 1);
                    }
                }
            }
        }

        Row secondRow = sheet3.getRow(1);
        if (secondRow != null) {
            itrName = getCellValue(secondRow, 0); // Assuming ITR Name is in column 0
            rag = getCellValue(secondRow, 3); // Assuming RAG value is in column 4
        }

        for (int rowIndex = 1; rowIndex <= sheet3.getLastRowNum(); rowIndex++) {
            Row row = sheet3.getRow(rowIndex);
            if (row != null) {
                String h = getCellValue(row, 1); // Column 0 - Highlights
                String r = getCellValue(row, 2); // Column 1 - Risks
                System.out.println(h + " - " + r);
                if (!h.isEmpty()) {
                    highlights.add(h);
                }
                if (!r.isEmpty()) {
                    risks.add(r);
                }
            }
        }

        System.out.println("Final Status Counts (Pie Chart): " + statusCounts);
        System.out.println("Final Channel-wise Status Counts (Bar Chart): " + channelWiseStatusCounts);

        workbook.close();
        return new ReportData(statusCounts, channelWiseStatusCounts, defectList, defectStatusCount, severityCount, applicationCount, itrName, highlights, risks, rag);
    }

    @GetMapping("/export/qc")
    public ResponseEntity<byte[]> exportQCTestCasesToExcel(
            @ModelAttribute("userSessionData") Map<String, Object> sessionData,
            @RequestParam String designer,
            @RequestParam String subject,
            @RequestParam String itrName // ITR Name input
    ) throws IOException {

        ByteArrayOutputStream outputStream;
        try (Workbook workbook = new XSSFWorkbook()) {
            org.apache.poi.ss.usermodel.Sheet sheet = workbook.createSheet("QC Test Cases");

            // Creating header row
            Row headerRow = sheet.createRow(0);
            String[] headers = {"", "", "Description", "Step Number", "Steps", "Expected Result", "", "Designer", "Test Name", "Subject", "Type", "Status", "", "Test Type", "Test Complexity", "Test Priority", "CTDA Used", "CTDA Model Name", "L1 COBRA MAPPING"};
            for (int i = 0; i < headers.length; i++) {
                headerRow.createCell(i).setCellValue(headers[i]);
            }

            @SuppressWarnings("unchecked")
            List<TestCase> testCases = (List<TestCase>) sessionData.get("testCases");

            int testCaseCounter = 1; // Unique counter for numbering test cases
            int rowIdx = 1;
            for (TestCase testCase : testCases) {
                for (Map.Entry<String, Boolean> channelEntry : testCase.getChannels().entrySet()) {
                    if (channelEntry.getValue()) { // Process only selected channels
                        String channel = channelEntry.getKey();
                        String formattedTestCaseName = String.format("%s_TC%03d_%s_%s",
                                itrName, testCaseCounter++, channel, testCase.getTestCaseName());
                        // TC number is now a unique sequential value

                        List<String> steps = testCase.getSteps();
                        int stepsSize = steps.size();
                        List<String> results = testCase.getExpectedResult();
                        int resultSize = results.size();

                        for (int stepIdx = 0; stepIdx < stepsSize; stepIdx++) {
                            Row row = sheet.createRow(rowIdx++);

                            if (stepIdx == 0) {
                                row.createCell(2).setCellValue(testCase.getDescription());
                                for (int resultIdx = 0; resultIdx < resultSize; resultIdx++) {
                                    row.createCell(5).setCellValue(results.get(resultIdx));
                                }

                            }

                            row.createCell(3).setCellValue(stepIdx + 1);
                            row.createCell(4).setCellValue(steps.get(stepIdx));
                            row.createCell(7).setCellValue(designer);
                            row.createCell(8).setCellValue(formattedTestCaseName);
                            row.createCell(9).setCellValue(subject);
                            row.createCell(10).setCellValue("Manual");
                            row.createCell(11).setCellValue("Design");
                            row.createCell(13).setCellValue("Manual Test Scenario");
                            row.createCell(14).setCellValue("2 -Medium");
                            row.createCell(15).setCellValue("3 -Medium");
                            row.createCell(16).setCellValue("No");
                            row.createCell(17).setCellValue("NA");
                            row.createCell(18).setCellValue("NA");
                        }
                    }
                }
            }

            outputStream = new ByteArrayOutputStream();
            workbook.write(outputStream);
        }

        byte[] excelContent = outputStream.toByteArray();

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=qc_test_cases.xlsx")
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(excelContent);
    }

    // @PostMapping("/edit-test-cases")
    // @SuppressWarnings("CallToPrintStackTrace")
    // public ModelAndView uploadFile(@RequestParam("file") MultipartFile file, Model model) {
    //     try {
    //         if (file.isEmpty()) {
    //             model.addAttribute("error", "Please upload a valid Excel file.");
    //             return new ModelAndView("error"); // Redirect to an error page
    //         }
    //         testCases = processExcelFile(file);
    //         for (TestCase testCase : testCases) {
    //             System.out.println(testCase.toString());  // This will print each TestCase object
    //         }
    //         // Add the test cases to the model so that they can be accessed on the webpage
    //         model.addAttribute("testCases", testCases);
    //         // Return the ModelAndView to redirect to the generate-test-cases page
    //         return new ModelAndView("generatedTestCases"); // Replace with the actual name of your view
    //     } catch (IOException e) {
    //         e.printStackTrace();
    //         Map<String, String> res = new HashMap<>();
    //         res.put("message", "Error processing the Excel file.");
    //         model.addAttribute("error", "Error processing the file. Please try again.");
    //         return new ModelAndView("error"); // Replace with your error view
    //     }
    // }
    private String getCellValue(Cell cell) {
        if (cell == null) {
            return "";
        }
        return switch (cell.getCellType()) {
            case STRING ->
                cell.getStringCellValue().trim();
            case NUMERIC ->
                String.valueOf((int) cell.getNumericCellValue());
            case BOOLEAN ->
                String.valueOf(cell.getBooleanCellValue());
            default ->
                "";
        };
    }

    private String getCellValue(Row row, int colIndex) {
        if (row == null) {
            return ""; // Prevent NullPointerException

        }
        Cell cell = row.getCell(colIndex); // Extract the cell
        return (cell != null) ? cell.toString().trim() : ""; // Return the cell value safely
    }

    // Helper class to structure the response
    public static class ResponseMessage {

        private String message;

        public ResponseMessage(String message) {
            this.message = message;
        }

        public String getMessage() {
            return message;
        }

        public void setMessage(String message) {
            this.message = message;
        }
    }

    @GetMapping("/getUploadedFile")

    public String getUploadedFile(@ModelAttribute("userSessionData") Map<String, Object> sessionData) {
        return sessionData.getOrDefault("docName", "No file uploaded").toString();
    }

    @GetMapping("/getReport")
    public String getReport() {
        return "report";
    }

    // Clear session data when the user logs out
    @GetMapping("/clearSession")
    public void clearSession(HttpSession session) {
        session.invalidate();  // Destroy session
        //return "sessionCleared"; // Redirect to session cleared page
    }
}
