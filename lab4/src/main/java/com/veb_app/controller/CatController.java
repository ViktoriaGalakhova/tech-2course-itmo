package com.veb_app.controller;

import com.veb_app.dto.CatDto;
import com.veb_app.entity.Owner;
import com.veb_app.entity.Cat;
import com.veb_app.entity.Color;
import com.veb_app.service.CatService;
import org.springframework.data.domain.*;
import org.springframework.security.access.prepost.PreAuthorize;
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
        Page<Cat> cats = color==null
                ? service.findAll(pr)
                : service.findByColor(color, pr);
        return cats.map(this::toDto);
    }

    @GetMapping("/{id}")
    public CatDto getOne(@PathVariable Long id) {
        return service.findById(id)
                .map(this::toDto)
                .orElseThrow();
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN') or @catService.isOwner(authentication.name, #dto.ownerId)")
    public CatDto create(@RequestBody CatDto dto) {
        Cat c = new Cat();
        c.setName(dto.getName());
        c.setBirthDate(dto.getBirthDate());
        c.setBreed(dto.getBreed());
        c.setColor(Color.valueOf(dto.getColor()));
        // устанавливаем владельца только по id
        Owner o = new Owner(); o.setId(dto.getOwnerId());
        c.setOwner(o);
        Cat saved = service.save(c);
        return toDto(saved);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN') or @catService.isOwner(authentication.name, #id)")
    public CatDto update(@PathVariable Long id, @RequestBody CatDto dto) {
        Cat c = service.findById(id).orElseThrow();
        c.setName(dto.getName());
        c.setBirthDate(dto.getBirthDate());
        c.setBreed(dto.getBreed());
        c.setColor(Color.valueOf(dto.getColor()));
        Cat upd = service.save(c);
        return toDto(upd);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN') or @catService.isOwner(authentication.name, #id)")
    public void delete(@PathVariable Long id) {
        service.deleteById(id);
    }

    private CatDto toDto(Cat c) {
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