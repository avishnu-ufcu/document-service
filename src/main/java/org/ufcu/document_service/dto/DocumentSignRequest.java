package org.ufcu.document_service.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DocumentSignRequest {

    @JsonProperty("caseId")
    private String caseId;

    @JsonProperty("customerId")
    private String customerId;

    @JsonProperty("documentId")
    private String documentId;

    @JsonProperty("signatureType")
    private String signatureType;

    @JsonProperty("agreedTerms")
    private List<String> agreedTerms;
}
