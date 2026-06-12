package com.its.personadb.service.serviceImpl;

import com.its.personadb.dto.PersonaDTO;
import com.its.personadb.entity.Persona;
import com.its.personadb.repository.PersonaRepository;
import com.its.personadb.service.PersonaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class PersonaServiceImpl implements PersonaService {

@Autowired
    private PersonaRepository personaRepository;

    public List<PersonaDTO> getAll() {
    List<PersonaDTO> listaPersonaDTO = new ArrayList<>();
    List<Persona> persone = personaRepository.findAll();

    for (Persona p : persone){
        PersonaDTO dto = new PersonaDTO();
        dto.setId(p.getId());
        dto.setNome(p.getNome());
        dto.setCognome(p.getCognome());

        listaPersonaDTO.add(dto);
    }
    return listaPersonaDTO;
}

    @Override
    public PersonaDTO findById(Long id) {

        Optional<Persona> optional = personaRepository.findById(id);

        if (optional.isEmpty()) {
            return null;
        }
        Persona p = optional.get();

        PersonaDTO dto = new PersonaDTO();
        dto.setId(p.getId());
        dto.setNome(p.getNome());
        dto.setCognome(p.getCognome());

        return dto;
    }

@Override
    public PersonaDTO insert(PersonaDTO dto) {
    if (dto.getNome() != null) {
        dto.setNome(dto.getNome().toUpperCase());
    }

    Persona p = new Persona();
    p.setNome(dto.getNome());
    p.setCognome(dto.getCognome());

    personaRepository.save(p);
    dto.setId(p.getId());
    return dto;
}
    @Override
    public PersonaDTO modifica(PersonaDTO dto) {

        Optional<Persona> personaOpt = personaRepository.findById(dto.getId());

        if (personaOpt.isEmpty()) {
            return null;
        }

        Persona persona = personaOpt.get();

        persona.setNome(dto.getNome().toUpperCase());
        persona.setCognome(dto.getCognome().toUpperCase());

        Persona p = personaRepository.save(persona);

        PersonaDTO result = new PersonaDTO();
        result.setId(p.getId());
        result.setNome(p.getNome());
        result.setCognome(p.getCognome());

        return result;
    }

    @Override
    public String delete(Long id) {
        if (personaRepository.existsById(id)) {
            personaRepository.deleteById(id);
            return "Persona eliminata";
        } else{
            return "Persona non trovata";
        }
    }

}
