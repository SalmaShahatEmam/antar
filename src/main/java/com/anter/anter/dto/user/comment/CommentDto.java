package com.anter.anter.dto.user.comment;

import lombok.Data;

@Data
public class CommentDto {
    private Long id;
    private String email;
    private String comment;
    private double rate;
}
