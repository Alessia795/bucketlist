package com.svalero.bucketlist.service;

import com.svalero.bucketlist.domain.Memory;
import com.svalero.bucketlist.exception.MemoryAlreadyExistsException;
import com.svalero.bucketlist.exception.MemoryNotFoundException;
import com.svalero.bucketlist.repository.MemoryRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MemoryService {

    @Autowired
    private MemoryRepository memoryRepository;
    @Autowired
    private ModelMapper modelMapper;

    public List<Memory> getMemory() {
        List<Memory> memories = memoryRepository.findAll();
        return memories;
    }

    public Memory getMemory(long memoryId) throws MemoryNotFoundException {
        Memory memory = memoryRepository.findById(memoryId)
                .orElseThrow(MemoryNotFoundException::new);
        return memory;
    }

    public Memory addMemory(Memory memory) throws MemoryAlreadyExistsException {
        Memory exitingMemory = memoryRepository.findByNote(memory.getNote());
        if (exitingMemory != null) {
            throw new MemoryAlreadyExistsException();
        }

        return memoryRepository.save(memory);
    }

    public void deleteMemory(long memoryId) throws MemoryNotFoundException {
        Memory memory = memoryRepository.findById(memoryId)
                .orElseThrow(MemoryNotFoundException::new);
        memoryRepository.delete(memory);
    }

    public Memory updateMemory(long memoryId, Memory memory) throws MemoryNotFoundException, MemoryAlreadyExistsException {
        Memory oldMemory = memoryRepository.findById(memoryId)
                .orElseThrow(MemoryNotFoundException::new);
        Memory newMemory = memoryRepository.findByNote(memory.getNote());
        if (newMemory != null && !oldMemory.getNote().equals(memory.getNote())) {
            throw new MemoryAlreadyExistsException();
        }

        modelMapper.map(memory, oldMemory);
        Memory updatedMemory = memoryRepository.save(oldMemory);
        return updatedMemory;

    }
}
