package com.example.accessing_data_jpa2.service;

import com.example.accessing_data_jpa2.dto.IncidentDTO;
import com.example.accessing_data_jpa2.model.Incident;
import com.example.accessing_data_jpa2.repository.IncidentRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class IncidentService {
    private static final Logger log = LoggerFactory.getLogger(IncidentService.class);
    @Autowired
    private IncidentRepository incidentRepository;

    public List<IncidentDTO> getAllIncidents() {
        List<Incident> in = incidentRepository.findAll();
        List<IncidentDTO> indto = in.stream()
                .map(i -> new IncidentDTO(i.getTitol(), i.getDescripcio(), i.getEstat(), i.getDataObertura().toString()))
                .toList();
        return indto;

    }
}
