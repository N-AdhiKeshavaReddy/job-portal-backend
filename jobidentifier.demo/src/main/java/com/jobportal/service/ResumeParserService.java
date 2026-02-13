package com.jobportal.service;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.apache.poi.xwpf.extractor.XWPFWordExtractor;
import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.*;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class ResumeParserService {

    private final Set<String> skillDictionary;

    public ResumeParserService() {
        this.skillDictionary = loadSkills();
    }

    public List<String> extractSkills(MultipartFile file) {

        String resumeText = extractText(file).toLowerCase();

        if (resumeText.isEmpty()) {
            return Collections.emptyList();
        }

        return skillDictionary.stream()
                .filter(skill -> resumeText.contains(skill.toLowerCase()))
                .map(String::toUpperCase)
                .sorted()
                .collect(Collectors.toList());
    }

    // ================= HELPERS =================

    private String extractText(MultipartFile file) {

        try {
            String filename = file.getOriginalFilename();

            if (filename == null) return "";

            if (filename.endsWith(".pdf")) {
                return extractFromPdf(file);
            }

            if (filename.endsWith(".docx")) {
                return extractFromDocx(file);
            }

        } catch (Exception e) {
            throw new RuntimeException("Failed to parse resume", e);
        }

        return "";
    }

    private String extractFromPdf(MultipartFile file) throws Exception {
        try (PDDocument document = PDDocument.load(file.getInputStream())) {
            PDFTextStripper stripper = new PDFTextStripper();
            return stripper.getText(document);
        }
    }

    private String extractFromDocx(MultipartFile file) throws Exception {
        try (InputStream is = file.getInputStream();
             XWPFDocument doc = new XWPFDocument(is);
             XWPFWordExtractor extractor = new XWPFWordExtractor(doc)) {
            return extractor.getText();
        }
    }

    private Set<String> loadSkills() {
        try {
            ClassPathResource resource = new ClassPathResource("skills.txt");

            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(resource.getInputStream())
            );

            return reader.lines()
                    .map(String::trim)
                    .filter(line -> !line.isEmpty())
                    .collect(Collectors.toSet());

        } catch (IOException e) {
            throw new RuntimeException("Failed to load skills dictionary", e);
        }
    }
}
