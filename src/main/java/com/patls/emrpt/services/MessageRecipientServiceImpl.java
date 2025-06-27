package com.patls.emrpt.services;

import com.patls.emrpt.dto.MessageRecipientDto;
import com.patls.emrpt.entities.MessageRecipient;
import com.patls.emrpt.entities.MessageRecipient.RecipientType;
import com.patls.emrpt.mappers.MessageRecipientMapper;
import com.patls.emrpt.repositories.MessageRecipientRepository;
import com.patls.emrpt.services.MessageRecipientService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class MessageRecipientServiceImpl implements MessageRecipientService {

    private final MessageRecipientRepository repo;
    private final MessageRecipientMapper mapper;

    @Override
    public MessageRecipientDto createRecipient(MessageRecipientDto dto) {
        MessageRecipient mr = mapper.toEntity(dto);
        MessageRecipient saved = repo.save(mr);
        return mapper.toDto(saved);
    }

    @Override
    public MessageRecipientDto updateRecipient(UUID id, MessageRecipientDto dto) {
        MessageRecipient existing = repo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("MessageRecipient not found: " + id));
        MessageRecipient toUpdate = mapper.toEntity(dto);
        toUpdate.setId(existing.getId());
        MessageRecipient updated = repo.save(toUpdate);
        return mapper.toDto(updated);
    }

    @Override
    public void deleteRecipient(UUID id) {
        repo.deleteById(id);
    }

    @Override
    public MessageRecipientDto getRecipientById(UUID id) {
        return repo.findById(id)
                .map(mapper::toDto)
                .orElseThrow(() -> new IllegalArgumentException("MessageRecipient not found: " + id));
    }

    @Override
    public Page<MessageRecipientDto> getAllRecipients(Pageable pageable) {
        return repo.findAll(pageable).map(mapper::toDto);
    }

    @Override
    public Page<MessageRecipientDto> getByMessage(UUID messageId, Pageable pageable) {
        return repo.findByMessageId(messageId, pageable).map(mapper::toDto);
    }

    @Override
    public Page<MessageRecipientDto> getByRecipient(UUID recipientId, Pageable pageable) {
        return repo.findByRecipientId(recipientId, pageable).map(mapper::toDto);
    }

    @Override
    public Page<MessageRecipientDto> getByType(RecipientType type, Pageable pageable) {
        return repo.findByRecipientType(type, pageable).map(mapper::toDto);
    }

    @Override
    public Page<MessageRecipientDto> getUnreadRecipients(Pageable pageable) {
        return repo.findByReadAtIsNull(pageable).map(mapper::toDto);
    }
}

