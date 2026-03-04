package com.anter.anter.mapper;

import com.anter.anter.dto.user.comment.CommentDto;
import com.anter.anter.model.users.Comment;
import org.mapstruct.*;
import java.util.*;

@Mapper(componentModel = "spring")
public interface CommentMapper {
    @Mapping(target = "email",ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "updatedBy", ignore = true)
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    Comment mapToCore(CommentDto commentDto);
    @Named("dto comment")
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    CommentDto mapToDto(Comment commentDto);
    @IterableMapping(qualifiedByName = "dto comment")
    List<CommentDto> mapToListDto(List<Comment> commentList);

}
