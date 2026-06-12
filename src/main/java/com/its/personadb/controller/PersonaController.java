package com.its.personadb.controller;

import com.its.personadb.dto.PersonaDTO;
import com.its.personadb.service.PersonaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/persona")
public class PersonaController {

    @Autowired
    private PersonaService personaService;

    @GetMapping("/elenco")
    public ResponseEntity<List<PersonaDTO>> getAll() {
        return ResponseEntity.ok(personaService.getAll());
    }

    @GetMapping("/cerca-persona/{id}")
    public ResponseEntity<PersonaDTO> findbyId(@PathVariable Long id){
        return ResponseEntity.ok(personaService.findById(id));
    }

    @PostMapping("/inserisci-persona")
    public ResponseEntity<PersonaDTO> insert(@RequestBody PersonaDTO dto){
        return ResponseEntity.ok(personaService.insert(dto));
        }

    @PutMapping("/modifica")
    public ResponseEntity<PersonaDTO> update(@RequestBody PersonaDTO dto) {
        return ResponseEntity.ok(personaService.modifica(dto));
    }

    @DeleteMapping("/elimina/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        return ResponseEntity.ok(personaService.delete(id));
    }
    }

