package org.ufcu.document_service.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DocumentUploadRequest {

    @JsonProperty("caseId")
    private String caseId;

    @JsonProperty("customerId")
    private String customerId;

    @JsonProperty("documents")
    private List<DocumentDetail> documents;

    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class DocumentDetail {

        @JsonProperty("documentType")
        private String documentType;

        @JsonProperty("fileName")
        private String fileName;

        @JsonProperty("fileContent")
        private String fileContent;

        @JsonProperty("mimeType")
        private String mimeType;
    }
}
