package com.cems.controller;

import com.cems.model.Setup;
import com.cems.service.SetupService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/setup")
@PreAuthorize("hasRole('ADMIN')")
public class SetupController {
    
    @Autowired
    private SetupService setupService;
    
    @GetMapping
    public ResponseEntity<List<Setup>> getAllConfig() {
        return ResponseEntity.ok(setupService.getAllConfig());
    }
    
    @GetMapping("/{key}")
    public ResponseEntity<String> getConfigValue(@PathVariable String key) {
        return ResponseEntity.ok(setupService.getConfigValue(key));
    }
    
    @PostMapping
    public ResponseEntity<?> setConfigValue(@RequestParam String key,
                                           @RequestParam String value,
                                           @RequestParam(required = false) String description) {
        setupService.setConfigValue(key, value, description);
        return ResponseEntity.ok().build();
    }
}
