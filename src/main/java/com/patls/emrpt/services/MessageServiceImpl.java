package com.patls.emrpt.services;

import com.patls.emrpt.dto.MessageDto;
import com.patls.emrpt.entities.Message.MessageStatus;
import com.patls.emrpt.mappers.MessageMapper;
import com.patls.emrpt.repositories.MessageRepository;
import com.patls.emrpt.services.MessageService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.UUID;


@RequiredArgsConstructor
@Service("messageService")
public class MessageServiceImpl implements MessageService {

    private final MessageRepository repo;
    private final MessageMapper mapper;

    @Override
    public MessageDto createMessage(MessageDto dto) {
        var m = mapper.toEntity(dto);
        var saved = repo.save(m);
        return mapper.toDto(saved);
    }

    @Override
    public MessageDto updateMessage(UUID id, MessageDto dto) {
        var existing = repo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Message not found: " + id));
        var toUpdate = mapper.toEntity(dto);
        toUpdate.setId(existing.getId());
        var updated = repo.save(toUpdate);
        return mapper.toDto(updated);
    }

    @Override
    public void deleteMessage(UUID id) {
        repo.deleteById(id);
    }

    @Override
    public MessageDto getMessageById(UUID id) {
        return repo.findById(id)
                .map(mapper::toDto)
                .orElseThrow(() -> new IllegalArgumentException("Message not found: " + id));
    }

    @Override
    public Page<MessageDto> getAllMessages(Pageable pageable) {
        return repo.findAll(pageable).map(mapper::toDto);
    }

    @Override
    public Page<MessageDto> getBySender(UUID senderId, Pageable pageable) {
        return repo.findBySenderId(senderId, pageable).map(mapper::toDto);
    }

    @Override
    public Page<MessageDto> getByRecipient(UUID recipientId, Pageable pageable) {
        return repo.findByRecipientId(recipientId, pageable).map(mapper::toDto);
    }

    @Override
    public Page<MessageDto> getUnreadMessages(Pageable pageable) {
        return repo.findByIsReadFalse(pageable).map(mapper::toDto);
    }

    @Override
    public Page<MessageDto> getByStatus(MessageStatus status, Pageable pageable) {
        return repo.findByStatus(status, pageable).map(mapper::toDto);
    }

    @Override
    public Page<MessageDto> getDrafts(Pageable pageable) {
        return repo.findByIsDraftTrue(pageable).map(mapper::toDto);
    }
}
