package com.anter.anter.dto.admin;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class PageableInfo {
    private int pageNumber;
    private int pageSize;
    private long offset;

}
