package com.example.pastebin.controller;

import com.example.pastebin.dto.CreatePasteRequest;
import com.example.pastebin.dto.CreatePasteResponse;
import com.example.pastebin.dto.PasteResponce;
import com.example.pastebin.model.paste;
import com.example.pastebin.repository.pasterepository;
import com.example.pastebin.service.PasteService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;

@RestController
@RequestMapping("/api/pastes")
public class PasteController {

    private final pasterepository repository;
    private final PasteService service;

    @Value("${app.base-url:http://localhost:8080}")
    private String baseUrl;

    public PasteController(pasterepository repository, PasteService service) {
        this.repository = repository;
        this.service = service;
    }

    @PostMapping
    public CreatePasteResponse create(@Valid @RequestBody CreatePasteRequest request) {

        paste paste = new paste();
        paste.setContent(request.getContent());
        paste.setCreatedAt(Instant.now());
        paste.setViewsUsed(0);
        paste.setMaxViews(request.getMax_views());

        if (request.getTtl_seconds() != null) {
            paste.setExpiresAt(
                    Instant.now().plusSeconds(request.getTtl_seconds())
            );
        }

        repository.save(paste);

        return new CreatePasteResponse(
                paste.getId(),
                baseUrl + "/p/" + paste.getId()
        );
    }

    @GetMapping("/{id}")
    public PasteResponce getPaste(
            @PathVariable String id,
            HttpServletRequest request) {

        paste paste = service.getValidPaste(id, request);

        Integer remainingViews =
                paste.getMaxViews() == null
                        ? null
                        : paste.getMaxViews() - paste.getViewsUsed();

        return new PasteResponce(
                paste.getContent(),
                remainingViews,
                paste.getExpiresAt()
        );
    }
}
