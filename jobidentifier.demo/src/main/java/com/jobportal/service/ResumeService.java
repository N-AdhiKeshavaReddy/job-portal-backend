package com.jobportal.service;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStream;
import java.util.HashSet;
import java.util.Set;

@Service
public class ResumeService {

    private static final Set<String> SKILLS = Set.of(
            "java", "spring", "spring boot", "hibernate",
            "mysql", "sql", "rest", "docker",
            "aws", "git", "react", "javascript"
    );

    public Set<String> extractSkills(MultipartFile file) throws Exception {

        String text = extractText(file).toLowerCase();
        Set<String> found = new HashSet<>();

        for (String skill : SKILLS) {
            if (text.contains(skill)) {
                found.add(skill.toUpperCase());
            }
        }
        return found;
    }

    private String extractText(MultipartFile file) throws Exception {
        try (InputStream is = file.getInputStream();
             PDDocument document = PDDocument.load(is)) {

            PDFTextStripper stripper = new PDFTextStripper();
            return stripper.getText(document);
        }
    }
    public Set<String> extractSkillsFromText(String text) {

        String normalized = text.toLowerCase();
        Set<String> extracted = new HashSet<>();

        for (String skill : SKILLS) {
            if (normalized.contains(skill)) {
                extracted.add(skill.toUpperCase());
            }
        }
        return extracted;
    }

}
