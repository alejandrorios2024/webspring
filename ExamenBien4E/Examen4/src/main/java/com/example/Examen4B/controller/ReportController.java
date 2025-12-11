package com.example.Examen4B.controller;


import com.example.Examen4B.dto.CreateReportDTO;
import com.example.Examen4B.model.Report;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;


@RestController
@RequestMapping("/user")
public class ReportController   {
    private final ReportController report;
    public ReportController(ReportController report) {
        this.report = report;
    }

    //obtener por id
    @GetMapping("/{id}")
    public ResponseEntity<Object> getById(@PathVariable("id")Long id){
        return report.findById(id)
                .map(u -> ResponseEntity.ok((Object)u))
                .orElse(
                  ResponseEntity.status(HttpStatus.NOT_FOUND)
                          .body(Map.of("error", "usuario no encontrado"))
                );
    }

    //obtener con query
    @GetMapping
    public List<Report> report(
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "10") int size,
        @RequestParam(requeried = false) String search
    ){return report.findAll(page, size, search);}

    //crear reporte
    @PostMapping
    public ResponseEntity<Object> create(@RequestBody Report report){
        report created = service.save(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    //actualizar usuario
    @PutMapping("{/id}")
    public ResponseEntity<Object> update(@RequestBody Report report){
        @Valid (CreateReportDTO dto){
            return service.update(id, dto)
                    .map(u- > ResponseEntity.ok((Object)u))
                    .orElse(
                      ResponseEntity.status(HttpStatus.NOT_FOUND)
                              .body(Map.of("reporte encontrado"))
                    );
        }
    }



}
