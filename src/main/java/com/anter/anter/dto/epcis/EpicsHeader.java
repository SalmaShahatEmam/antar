package com.anter.anter.dto.epcis;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Data
@AllArgsConstructor
@NoArgsConstructor
public class EpicsHeader {
    private String senderId;
    private String receiverId;
    private String creationDate;
    private String recordRetention;
    private String documentId;
}
