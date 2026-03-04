package com.anter.anter.service.commentService.impl;

import com.anter.anter.annotaion.Audited;
import com.anter.anter.config.jwt.TokenHandler;
import com.anter.anter.dto.user.comment.CommentDto;
import com.anter.anter.dto.user.messageModel.MessageToAll;
import com.anter.anter.mapper.CommentMapper;
import com.anter.anter.model.users.Comment;
import com.anter.anter.jpaRepo.AccountRepo;
import com.anter.anter.jpaRepo.CommentRepo;
import com.anter.anter.service.commentService.CommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.*;
@Service
public class CommentServiceImpl implements CommentService {
@Autowired
    private CommentRepo commentRepo;
@Autowired
private CommentMapper commentMapper;
@Autowired
private AccountRepo accountRepo;
@Autowired
private TokenHandler tokenHandler;
    @Audited(
            successActionType = "CREATE COMMENT",
            successGetReason = "'Created comment with name: ' + #commentDto.email",
            failureGetReason = "'Tried to create duplicated comment: ' + #commentDto.email",
            failedActionType = "FAILED CREATE COMMENT")
    @Override
    public MessageToAll addComment(String key, CommentDto commentDto) {
        try{
            String tokenParse = key.substring(7);
        String email =    tokenHandler.getEmail(tokenParse);
         Comment comment = commentMapper.mapToCore(commentDto);
         comment.setEmail(email);
            commentRepo.save(comment);
            return new MessageToAll<>("Thanks you for submitting comment",comment);
        }catch (Exception e){
            throw  new RuntimeException("Error add comment",e.getCause());
        }
    }

    @Override
    public List<CommentDto> getComments() {
        try{
        List<Comment> commentList =  commentRepo.findAll();
        return commentMapper.mapToListDto(commentList);
    }catch (Exception e){
            throw new RuntimeException("Error get comments",e.getCause());
        }}
}
