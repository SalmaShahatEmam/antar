package com.anter.anter.dto.epcis;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Event {
    private String type;
    private String eventTime;
    private String eventTimeZoneOffset;
    private List<String> epcList;
    private String action;
    private String bizStep;
    private String disposition;
    private ReadPoint readPoint;
    private List<BizTransaction> bizTransactionList;
    private ILMD ilmd;
    private VRSVerification vrsVerification;
    @JsonProperty("cbv:distributorRole")
    private String distributorRole;
}
