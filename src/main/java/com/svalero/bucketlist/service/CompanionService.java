package com.svalero.bucketlist.service;

import com.svalero.bucketlist.domain.Companion;
import com.svalero.bucketlist.exception.CompanionAlreadyExistsException;
import com.svalero.bucketlist.exception.CompanionNotFoundException;
import com.svalero.bucketlist.repository.CompanionRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CompanionService {

    @Autowired
    private CompanionRepository companionRepository;
    @Autowired
    private ModelMapper modelMapper;

    public List<Companion> getCompanion() {
        List<Companion> companions = companionRepository.findAll();
        return companions;
    }

    public Companion getCompanion(long companionId) throws CompanionNotFoundException {
        Companion companion = companionRepository.findById(companionId)
                .orElseThrow(CompanionNotFoundException::new);
        return companion;
    }

    public Companion addCompanion(Companion companion) throws CompanionAlreadyExistsException {
        Companion exitingCompanion = companionRepository.findByName(companion.getName());
        if (exitingCompanion != null) {
            throw new CompanionAlreadyExistsException();
        }

        return companionRepository.save(companion);
    }

    public void deleteCompanion(long companionId) throws CompanionNotFoundException {
        Companion companion = companionRepository.findById(companionId)
                .orElseThrow(CompanionNotFoundException::new);
        companionRepository.delete(companion);
    }

    public Companion updateCompanion(long companionId, Companion companion) throws CompanionNotFoundException, CompanionAlreadyExistsException {
        Companion oldCompanion = companionRepository.findById(companionId)
                .orElseThrow(CompanionNotFoundException::new);
        Companion newCompanion = companionRepository.findByName(companion.getName());
        if (newCompanion != null && !oldCompanion.getName().equals(companion.getName())) {
            throw new CompanionAlreadyExistsException();
        }

        modelMapper.map(companion, oldCompanion);
        Companion updatedCompanion = companionRepository.save(oldCompanion);
        return updatedCompanion;

    }
}
