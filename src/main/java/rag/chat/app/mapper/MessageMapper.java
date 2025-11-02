package rag.chat.app.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import rag.chat.app.dto.MessageDto;
import rag.chat.app.entity.ChatMessage;

@Mapper(componentModel = "spring")
public interface MessageMapper {

    @Mapping(source = "session.id", target = "sessionId")
    MessageDto toDto(ChatMessage message);
}

