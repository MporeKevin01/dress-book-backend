package com.dressbookbackend.controller;

import com.dressbookbackend.entity.Alteration;
import com.dressbookbackend.service.AlterationService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/alterations")
public class AlterationController {

    private final AlterationService service;

    public AlterationController(AlterationService service) {
        this.service = service;
    }

    // E1 - SAVE ALTERATION
    @PostMapping("/save")
    public String save(
            @RequestParam UUID tailoringOrderId,
            @RequestBody Alteration alteration) {
        return service.save(tailoringOrderId, alteration);
    }

    // E2 - ALTERATION HISTORY
    @GetMapping("/customer/{phone}")
    public List<Alteration> history(@PathVariable String phone) {
        return service.history(phone);
    }

    // E3 - DELETE ALTERATION
    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable UUID id) {
        return service.delete(id);
    }
}