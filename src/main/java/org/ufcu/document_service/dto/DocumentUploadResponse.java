package org.ufcu.document_service.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DocumentUploadResponse {

    @JsonProperty("caseId")
    private String caseId;

    @JsonProperty("customerId")
    private String customerId;


    @JsonProperty("uploadedCount")
    private Integer uploadedCount;

    @JsonProperty("timestamp")
    private LocalDateTime timestamp;
}
