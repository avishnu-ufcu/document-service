package org.ufcu.document_service.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DocumentSignResponse {

    @JsonProperty("signatureId")
    private Long signatureId;

    @JsonProperty("caseId")
    private String caseId;

    @JsonProperty("customerId")
    private String customerId;

    @JsonProperty("signatureType")
    private String signatureType;

    @JsonProperty("signedAt")
    private LocalDateTime signedAt;

    @JsonProperty("status")
    private String status;

    @JsonProperty("timestamp")
    private LocalDateTime timestamp;
}
