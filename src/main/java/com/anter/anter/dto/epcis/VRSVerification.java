package com.anter.anter.dto.epcis;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Data
@AllArgsConstructor
@NoArgsConstructor
public class VRSVerification {
    private String requestedBy;
    private String verificationResult;
    private String verificationTime;
    private String requestedForSerial;
}
