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
public class EPCISDocument {
    @JsonProperty("@context")
    private String context;
    private String type;
    private EpicsHeader epcisHeader;
    private EpicsBody epcisBody;

}
