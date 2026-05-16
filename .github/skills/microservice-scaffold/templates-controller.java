// REST Controller Template for Spring Boot Microservice
// Replace {{ENTITY_NAME}}, {{Entity_name_lower}}, {{entity_name_kebab}} with actual values

package com.microservice.{{service}}.controller;

import com.microservice.{{service}}.dto.{{ENTITY_NAME}}DTO;
import com.microservice.{{service}}.dto.Create{{ENTITY_NAME}}Request;
import com.microservice.{{service}}.service.{{ENTITY_NAME}}Service;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST Controller for {{ENTITY_NAME}} management endpoints
 */
@RestController
@RequestMapping("/api/v1/{{entity_name_kebab}}")
@RequiredArgsConstructor
public class {{ENTITY_NAME}}Controller {

    private final {{ENTITY_NAME}}Service {{Entity_name_lower}}Service;

    /**
     * GET /api/v1/{{entity_name_kebab}} - Get all {{entity_name_kebab}}
     */
    @GetMapping
    public ResponseEntity<List<{{ENTITY_NAME}}DTO>> getAll() {
        List<{{ENTITY_NAME}}DTO> items = {{Entity_name_lower}}Service.getAll();
        return ResponseEntity.ok(items);
    }

    /**
     * GET /api/v1/{{entity_name_kebab}}/{id} - Get by ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<{{ENTITY_NAME}}DTO> getById(@PathVariable Long id) {
        {{ENTITY_NAME}}DTO item = {{Entity_name_lower}}Service.getById(id);
        return ResponseEntity.ok(item);
    }

    /**
     * POST /api/v1/{{entity_name_kebab}} - Create new
     */
    @PostMapping
    public ResponseEntity<{{ENTITY_NAME}}DTO> create(@RequestBody Create{{ENTITY_NAME}}Request request) {
        {{ENTITY_NAME}}DTO item = {{Entity_name_lower}}Service.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(item);
    }

    /**
     * PUT /api/v1/{{entity_name_kebab}}/{id} - Update
     */
    @PutMapping("/{id}")
    public ResponseEntity<{{ENTITY_NAME}}DTO> update(
            @PathVariable Long id,
            @RequestBody Create{{ENTITY_NAME}}Request request) {
        {{ENTITY_NAME}}DTO item = {{Entity_name_lower}}Service.update(id, request);
        return ResponseEntity.ok(item);
    }

    /**
     * DELETE /api/v1/{{entity_name_kebab}}/{id} - Delete
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        {{Entity_name_lower}}Service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
