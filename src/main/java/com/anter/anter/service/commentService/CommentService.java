package com.anter.anter.service.commentService;

import com.anter.anter.dto.user.comment.CommentDto;
import com.anter.anter.dto.user.messageModel.MessageToAll;

import java.util.List;

public interface CommentService {
    MessageToAll addComment(String key, CommentDto commentDto);

    List<CommentDto> getComments();
}
