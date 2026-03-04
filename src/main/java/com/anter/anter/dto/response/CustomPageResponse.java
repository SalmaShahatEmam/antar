package com.anter.anter.dto.response;

import com.anter.anter.dto.admin.PageableInfo;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.domain.Page;

import java.util.List;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class CustomPageResponse<T> {
    private List<T> content;
    private PageableInfo pageable;
    private int totalPages;
    private long totalElements;
    private int numberOfElements;
    private boolean isFirst;
    private boolean isLast;
    private boolean isEmpty;
    private boolean isSortedByEmail;

    public CustomPageResponse(Page<T> page) {
        this.content = page.getContent();
        this.pageable = new PageableInfo(page.getNumber(), page.getSize(), page.getPageable().getOffset());
        this.totalPages = page.getTotalPages();
        this.totalElements = page.getTotalElements();
        this.numberOfElements = page.getNumberOfElements();
        this.isFirst = page.isFirst();
        this.isLast = page.isLast();
        this.isEmpty = page.isEmpty();
        this.isSortedByEmail = page.getSort().isSorted();
    }
    public CustomPageResponse(Page<T> page,List<T> content) {
        this.content = content;
        this.pageable = new PageableInfo(page.getNumber(), page.getSize(), page.getPageable().getOffset());
        this.totalPages = page.getTotalPages();
        this.totalElements = page.getTotalElements();
        this.numberOfElements = page.getNumberOfElements();
        this.isFirst = page.isFirst();
        this.isLast = page.isLast();
        this.isEmpty = page.isEmpty();
    }
}