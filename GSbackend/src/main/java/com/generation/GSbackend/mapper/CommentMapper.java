package com.generation.GSbackend.mapper;

import java.util.List;
import org.mapstruct.Mapper;
import com.generation.GSbackend.dto.CommentDTO;
import com.generation.GSbackend.model.Comment;

@Mapper(componentModel = "spring", uses = { ProductMapper.class })
public interface CommentMapper {

  CommentDTO toDTO(Comment comment);
    List<CommentDTO> toDTOS(List<Comment> comments);

 
    Comment toEntity(CommentDTO commentDTO);
    List<Comment> toEntities(List<CommentDTO> commentDTOs);

}
