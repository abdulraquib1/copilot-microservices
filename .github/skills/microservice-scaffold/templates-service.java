// Service Template for Spring Boot Microservice
// Replace {{ENTITY_NAME}}, {{Entity_name_lower}}, {{entity_name_kebab}} with actual values

package com.microservice.{{service}}.service;

import com.microservice.{{service}}.dto.{{ENTITY_NAME}}DTO;
import com.microservice.{{service}}.dto.Create{{ENTITY_NAME}}Request;
import com.microservice.{{service}}.exception.ResourceNotFoundException;
import com.microservice.{{service}}.model.{{ENTITY_NAME}};
import com.microservice.{{service}}.repository.{{ENTITY_NAME}}Repository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Service layer for {{ENTITY_NAME}} business logic
 */
@Service
@RequiredArgsConstructor
@Transactional
public class {{ENTITY_NAME}}Service {

    private final {{ENTITY_NAME}}Repository {{entity_name_kebab}}Repository;

    /**
     * Get all {{entity_name_kebab}}
     */
    public List<{{ENTITY_NAME}}DTO> getAll() {
        return {{entity_name_kebab}}Repository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    /**
     * Get {{entity_name_kebab}} by ID
     */
    public {{ENTITY_NAME}}DTO getById(Long id) {
        {{ENTITY_NAME}} item = {{entity_name_kebab}}Repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                    "{{ENTITY_NAME}} not found with id: " + id));
        return convertToDTO(item);
    }

    /**
     * Create new {{entity_name_kebab}}
     */
    public {{ENTITY_NAME}}DTO create(Create{{ENTITY_NAME}}Request request) {
        {{ENTITY_NAME}} item = new {{ENTITY_NAME}}();
        item.setName(request.getName());

        {{ENTITY_NAME}} saved = {{entity_name_kebab}}Repository.save(item);
        return convertToDTO(saved);
    }

    /**
     * Update {{entity_name_kebab}}
     */
    public {{ENTITY_NAME}}DTO update(Long id, Create{{ENTITY_NAME}}Request request) {
        {{ENTITY_NAME}} item = {{entity_name_kebab}}Repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                    "{{ENTITY_NAME}} not found with id: " + id));

        item.setName(request.getName());

        {{ENTITY_NAME}} updated = {{entity_name_kebab}}Repository.save(item);
        return convertToDTO(updated);
    }

    /**
     * Delete {{entity_name_kebab}}
     */
    public void delete(Long id) {
        if (!{{entity_name_kebab}}Repository.existsById(id)) {
            throw new ResourceNotFoundException(
                "{{ENTITY_NAME}} not found with id: " + id);
        }
        {{entity_name_kebab}}Repository.deleteById(id);
    }

    /**
     * Convert {{ENTITY_NAME}} entity to {{ENTITY_NAME}}DTO
     */
    private {{ENTITY_NAME}}DTO convertToDTO({{ENTITY_NAME}} item) {
        {{ENTITY_NAME}}DTO dto = new {{ENTITY_NAME}}DTO();
        dto.setId(item.getId());
        dto.setName(item.getName());
        dto.setCreatedAt(item.getCreatedAt());
        dto.setUpdatedAt(item.getUpdatedAt());
        return dto;
    }
}
