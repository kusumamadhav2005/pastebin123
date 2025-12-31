package com.example.pastebin.controller;

import com.example.pastebin.model.paste;
import com.example.pastebin.service.PasteService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

@RestController
public class PasteViewController {

    private final PasteService service;

    public PasteViewController(PasteService service) {
        this.service = service;
    }

    @GetMapping(value = "/p/{id}", produces = MediaType.TEXT_HTML_VALUE)
    public String view(@PathVariable String id, HttpServletRequest request) {

        paste paste = service.getValidPaste(id, request);

        return """
                <html>
                <body>
                    <pre>%s</pre>
                </body>
                </html>
                """.formatted(paste.getContent());
    }
}
