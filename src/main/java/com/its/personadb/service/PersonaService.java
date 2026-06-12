package com.its.personadb.service;

import com.its.personadb.dto.PersonaDTO;

import java.util.List;

public interface PersonaService {

    List<PersonaDTO> getAll();
    PersonaDTO findById(Long dto);
    PersonaDTO insert(PersonaDTO dto);
    String delete(Long id);
    PersonaDTO modifica(PersonaDTO dto);
}
