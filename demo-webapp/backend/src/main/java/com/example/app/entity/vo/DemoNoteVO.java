package com.example.app.entity.vo;

import com.example.app.entity.DemoNote;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;

public class DemoNoteVO {
    private Long id;
    private String title;
    private String content;
    private String summary;
    private String tone;
    private Integer wordCount;
    private Integer charCount;
    private BigDecimal score;
    private List<String> keywords;
    private LocalDateTime createdAt;

    public static DemoNoteVO from(DemoNote note, ObjectMapper objectMapper) {
        DemoNoteVO vo = new DemoNoteVO();
        vo.id = note.getId();
        vo.title = note.getTitle();
        vo.content = note.getContent();
        vo.summary = note.getSummary();
        vo.tone = note.getTone();
        vo.wordCount = note.getWordCount();
        vo.charCount = note.getCharCount();
        vo.score = note.getScore();
        vo.createdAt = note.getCreatedAt();
        vo.keywords = parseKeywords(note.getKeywordsJson(), objectMapper);
        return vo;
    }

    private static List<String> parseKeywords(String value, ObjectMapper objectMapper) {
        if (value == null || value.isEmpty()) {
            return Collections.emptyList();
        }
        try {
            return objectMapper.readValue(value, new TypeReference<List<String>>() {});
        } catch (Exception exception) {
            return Collections.emptyList();
        }
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getContent() {
        return content;
    }

    public String getSummary() {
        return summary;
    }

    public String getTone() {
        return tone;
    }

    public Integer getWordCount() {
        return wordCount;
    }

    public Integer getCharCount() {
        return charCount;
    }

    public BigDecimal getScore() {
        return score;
    }

    public List<String> getKeywords() {
        return keywords;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
