package com.example.backend.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.*;

import com.example.backend.dto.LangFlowTextRequestDTO;
import com.example.backend.service.LangFlowService;

import java.util.List;

@RestController
@RequestMapping("/langflow-ia")
@Tag(name = "LangFlow client", description = "Rota para comunicacao com o LangFlow")
public class LangFlowController {

    private final LangFlowService service;

    public LangFlowController(LangFlowService service) {
        this.service = service;
    }

    @PostMapping("/resume")
    public String resume(@RequestBody LangFlowTextRequestDTO request) {
        return service.resume(request.getText());
    }

}
