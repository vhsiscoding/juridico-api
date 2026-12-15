package com.victor.juridicoapi.processo;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/processos")
public class ProcessoController {

    private final ProcessoRepository repository;

    public ProcessoController(ProcessoRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Processo> listar() {
        return repository.findAll();
    }

    @PostMapping
    public Processo criar(@RequestBody Processo processo) {
        return repository.save(processo);
    }
}