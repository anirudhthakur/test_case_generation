package com.test_case_generation.vfie.service;

//import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xslf.usermodel.XMLSlideShow;
import org.apache.poi.xslf.usermodel.XSLFShape;
import org.apache.poi.xslf.usermodel.XSLFSlide;
import org.apache.poi.xslf.usermodel.XSLFTable;
import org.apache.poi.xslf.usermodel.XSLFTableCell;
import org.apache.poi.xslf.usermodel.XSLFTableRow;
import org.apache.poi.xslf.usermodel.XSLFTextParagraph;
import org.apache.poi.xslf.usermodel.XSLFTextRun;
import org.apache.poi.xslf.usermodel.XSLFTextShape;
import org.apache.poi.xwpf.usermodel.ParagraphAlignment;
import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.apache.poi.xwpf.usermodel.XWPFParagraph;
import org.apache.poi.xwpf.usermodel.XWPFRun;
import org.apache.poi.xwpf.usermodel.XWPFTable;
import org.apache.poi.xwpf.usermodel.XWPFTableCell;
import org.apache.poi.xwpf.usermodel.XWPFTableRow;
import org.springframework.stereotype.Service;


@Service
public class PptxToWordConversionService {
    
    public File convertPptxToWord(File pptxFile, String outputFilePath) throws IOException {
        File wordFile;

        // Open PPTX file
        try (XMLSlideShow ppt = new XMLSlideShow(new FileInputStream(pptxFile)); XWPFDocument wordDoc = new XWPFDocument()) {

            for (XSLFSlide slide : ppt.getSlides()) {

                // Convert slide title to Word (if any)
                if (slide.getTitle() != null) {
                    addTitleToWord(wordDoc, slide.getTitle());
                }

                // Process the shapes (text, tables, images, etc.)
                for (XSLFShape shape : slide.getShapes()) {
                    switch (shape) {
                        case XSLFTextShape textShape -> // Handle text and paragraphs
                            addTextToWord(wordDoc, textShape);
                        // case XSLFPictureShape pictureShape -> // Handle images
                        //     addImageToWord(wordDoc, pictureShape);
                        case XSLFTable tableShape -> // Handle tables
                            addTableToWord(wordDoc, tableShape);
                        default -> {
                        }
                    }
                    // Add more conditions for other shapes like tables, charts, etc.
                }

                // Add page break between slides in Word
                wordDoc.createParagraph().setPageBreak(true);
            }

            // Save the Word document
            wordFile = new File(outputFilePath);
            try (FileOutputStream fos = new FileOutputStream(wordFile)) {
                wordDoc.write(fos);
            }
        }

        return wordFile;
    }

    private void addTitleToWord(XWPFDocument wordDoc, String titleText) {
        XWPFParagraph titleParagraph = wordDoc.createParagraph();
        titleParagraph.setAlignment(ParagraphAlignment.CENTER);
        XWPFRun titleRun = titleParagraph.createRun();
        titleRun.setText(titleText);
        titleRun.setBold(true);
        titleRun.setFontSize(16);
    }

    private void addTextToWord(XWPFDocument wordDoc, XSLFTextShape textShape) {
        XWPFParagraph paragraph = wordDoc.createParagraph();

        // Iterate through each paragraph in the text shape
        for (XSLFTextParagraph pptParagraph : textShape.getTextParagraphs()) {
            XWPFRun run = paragraph.createRun();

            // Iterate through each run (portion of text with the same style)
            for (XSLFTextRun pptRun : pptParagraph.getTextRuns()) {
                String text = pptRun.getRawText();  // Correct method to get text from XSLFTextRun
                if (text != null && !text.isEmpty()) {
                    run.setText(text);

                    // Check for bold, italic, and font size
                    if (pptRun.isBold()) {
                        run.setBold(true);
                    }
                    if (pptRun.isItalic()) {
                        run.setItalic(true);
                    }
                    if (pptRun.getFontSize() != null) {
                        run.setFontSize(pptRun.getFontSize().intValue());
                    }
                }
            }
            paragraph.setSpacingAfter(200); // Adjust spacing after the paragraph if necessary
        }
    }

    // private void addImageToWord(XWPFDocument wordDoc, XSLFPictureShape pictureShape) throws IOException {
    //     // Extract image bytes from the shape
    //     byte[] imageData = pictureShape.getPictureData().getData();
        
    //     // Determine the image type from the file extension (you can also add more types if needed)
    //     String imageFileName = pictureShape.getPictureData().getFileName();
    //     int pictureType = getPictureType(imageFileName);
    
    //     // Add image to the Word document by using InputStream
    //     XWPFPictureData pictureData = wordDoc.addPictureData(imageData, pictureType);
        
    //     // Create a picture in the Word document
    //     int pictureIndex = wordDoc.getNextPicNameNumber(pictureType);
    //     XWPFPicture pic = wordDoc.createPicture(pictureData, pictureIndex);
    
    //     // Set image size (optional, based on PPTX size or custom size)
    //     double width = pictureShape.getAnchor().getWidth();
    //     double height = pictureShape.getAnchor().getHeight();
    
    //     // Create a paragraph to contain the image
    //     XWPFParagraph imageParagraph = wordDoc.createParagraph();
    //     imageParagraph.setAlignment(ParagraphAlignment.CENTER);
    //     XWPFRun run = imageParagraph.createRun();
    
    //     // Add picture using the InputStream
    //     try (ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(imageData)) {
    //         run.addPicture(byteArrayInputStream, pictureType, imageFileName, (int) width, (int) height);
    //     }
    // }
    
    /**
     * Helper method to map picture file name or extension to Word picture type
     */
    // private int getPictureType(String imageFileName) {
    //     if (imageFileName.endsWith(".jpg") || imageFileName.endsWith(".jpeg")) {
    //         return XWPFPictureData.PICTURE_TYPE_JPEG;
    //     } else if (imageFileName.endsWith(".png")) {
    //         return XWPFPictureData.PICTURE_TYPE_PNG;
    //     } else if (imageFileName.endsWith(".gif")) {
    //         return XWPFPictureData.PICTURE_TYPE_GIF;
    //     } else if (imageFileName.endsWith(".bmp")) {
    //         return XWPFPictureData.PICTURE_TYPE_BMP;
    //     } else {
    //         throw new IllegalArgumentException("Unsupported image format: " + imageFileName);
    //     }
    // }
    
    

    private void addTableToWord(XWPFDocument wordDoc, XSLFTable pptTable) {
        XWPFTable table = wordDoc.createTable();

        // Add rows and cells
        for (XSLFTableRow pptRow : pptTable.getRows()) {
            XWPFTableRow tableRow = table.createRow();
            for (XSLFTableCell pptCell : pptRow.getCells()) {
                XWPFTableCell tableCell = tableRow.addNewTableCell();
                tableCell.setText(pptCell.getText());
            }
        }
    }

}




    

