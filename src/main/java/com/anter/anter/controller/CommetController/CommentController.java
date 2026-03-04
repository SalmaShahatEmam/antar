package com.anter.anter.controller.CommetController;

import com.anter.anter.config.jwt.TokenHandler;
import com.anter.anter.dto.user.comment.CommentDto;
import com.anter.anter.dto.user.messageModel.MessageToAll;
import com.anter.anter.service.commentService.CommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.*;
@RequestMapping("/comments")
@RestController
public class CommentController {
    @Autowired
    private CommentService commentService;
    @Autowired
    private TokenHandler tokenHandler;

    @PostMapping("/add_comment")
    public ResponseEntity<MessageToAll> addComment(@RequestHeader("Authorization") String key,@RequestBody CommentDto commentDto){

        return ResponseEntity.created(URI.create("/comments/add_comment")).body(commentService.addComment(key,commentDto));
    }
    @GetMapping("/get_comments")
    public ResponseEntity<List<CommentDto>> getComments(){
        return  ResponseEntity.ok(commentService.getComments());
    }
}
