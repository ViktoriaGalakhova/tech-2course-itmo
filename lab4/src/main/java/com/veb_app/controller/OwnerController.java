// OwnerController.java
package com.veb_app.controller;

import com.veb_app.dto.OwnerDto;
import com.veb_app.entity.Owner;
import com.veb_app.service.OwnerService;
import org.springframework.web.bind.annotation.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/owners")
public class OwnerController {
    private final OwnerService service;
    public OwnerController(OwnerService service) { this.service = service; }

    @GetMapping("/{id}")
    public OwnerDto getOne(@PathVariable Long id) {
        Owner o = service.findById(id).orElseThrow();
        OwnerDto dto = new OwnerDto();
        dto.setId(o.getId());
        dto.setName(o.getName());
        dto.setBirthDate(o.getBirthDate());
        dto.setCatIds(o.getCats().stream().map(c->c.getId()).collect(Collectors.toList()));
        return dto;
    }
}
