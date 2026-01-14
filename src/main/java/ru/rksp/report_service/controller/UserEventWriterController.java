package ru.rksp.report_service.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import ru.rksp.report_service.dto.UserEventRequest;
import ru.rksp.report_service.service.UserEventWriterService;

import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@Validated
public class UserEventWriterController {

    private final UserEventWriterService writerService;

    @PostMapping("/events")
    public ResponseEntity<Map<String, Object>> write(@Valid @RequestBody List<UserEventRequest> events) {
        int inserted = writerService.writeEvents(events);
        return ResponseEntity.status(201).body(Map.of("inserted", inserted));
    }
}
