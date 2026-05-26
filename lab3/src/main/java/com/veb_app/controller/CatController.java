package com.veb_app.controller;

import com.veb_app.dto.CatDto;
import com.veb_app.entity.Cat;
import com.veb_app.entity.Color;
import com.veb_app.service.CatService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cats")
public class CatController {
    private final CatService service;
    public CatController(CatService service) { this.service = service; }

    @GetMapping
    public Page<CatDto> listCats(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) Color color) {

        PageRequest pr = PageRequest.of(page, size);
        Page<Cat> cats = (color == null) ? service.findAll(pr) : service.findByColor(color, pr);

        return cats.map(c -> {
            CatDto dto = new CatDto();
            dto.setId(c.getId());
            dto.setName(c.getName());
            dto.setBirthDate(c.getBirthDate());
            dto.setBreed(c.getBreed());
            dto.setColor(c.getColor().name());
            dto.setOwnerId(c.getOwner().getId());
            return dto;
        });
    }

    @GetMapping("/{id}")
    public CatDto getOne(@PathVariable Long id) {
        Cat c = service.findById(id).orElseThrow();
        CatDto dto = new CatDto();
        dto.setId(c.getId());
        dto.setName(c.getName());
        dto.setBirthDate(c.getBirthDate());
        dto.setBreed(c.getBreed());
        dto.setColor(c.getColor().name());
        dto.setOwnerId(c.getOwner().getId());
        return dto;
    }
}