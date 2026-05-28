package com.example.app.service;

import com.example.app.common.BusinessException;
import com.example.app.entity.DemoNote;
import com.example.app.entity.dto.CreateDemoNoteRequest;
import com.example.app.entity.dto.PythonCallRequest;
import com.example.app.entity.vo.DemoNoteVO;
import com.example.app.entity.vo.PythonCallResult;
import com.example.app.mapper.DemoNoteMapper;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;

@Service
public class DemoNoteService {
    private final DemoNoteMapper demoNoteMapper;
    private final PythonBridgeService pythonBridgeService;
    private final ObjectMapper objectMapper;

    public DemoNoteService(DemoNoteMapper demoNoteMapper, PythonBridgeService pythonBridgeService, ObjectMapper objectMapper) {
        this.demoNoteMapper = demoNoteMapper;
        this.pythonBridgeService = pythonBridgeService;
        this.objectMapper = objectMapper;
    }

    public List<DemoNoteVO> findRecent() {
        return demoNoteMapper.findRecent(20).stream()
                .map(note -> DemoNoteVO.from(note, objectMapper))
                .collect(Collectors.toList());
    }

    public DemoNoteVO create(CreateDemoNoteRequest request) {
        PythonCallRequest pythonRequest = new PythonCallRequest();
        pythonRequest.setModule("text_analyzer");
        pythonRequest.setFunction("handle");
        Map<String, Object> payload = new LinkedHashMap<>();
        payload.put("title", request.getTitle());
        payload.put("content", request.getContent());
        pythonRequest.setPayload(payload);

        PythonCallResult result = pythonBridgeService.call(pythonRequest);
        if (!result.isSuccess()) {
            throw new BusinessException("Python analysis failed: " + result.getStderr());
        }

        Map<?, ?> analysis = objectMapper.convertValue(result.getData(), Map.class);
        DemoNote note = new DemoNote();
        note.setTitle(request.getTitle());
        note.setContent(request.getContent());
        note.setSummary(asString(analysis.get("summary")));
        note.setTone(asString(analysis.get("tone")));
        note.setWordCount(asInt(analysis.get("wordCount")));
        note.setCharCount(asInt(analysis.get("charCount")));
        note.setScore(BigDecimal.valueOf(asDouble(analysis.get("score"))));
        try {
            note.setKeywordsJson(objectMapper.writeValueAsString(analysis.get("keywords")));
        } catch (Exception exception) {
            note.setKeywordsJson("[]");
        }
        demoNoteMapper.insert(note);
        return DemoNoteVO.from(note, objectMapper);
    }

    private String asString(Object value) {
        return value == null ? "" : String.valueOf(value);
    }

    private int asInt(Object value) {
        return value instanceof Number ? ((Number) value).intValue() : 0;
    }

    private double asDouble(Object value) {
        return value instanceof Number ? ((Number) value).doubleValue() : 0D;
    }
}
