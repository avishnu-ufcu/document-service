package org.ufcu.document_service.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.ufcu.document_service.dto.DocumentSignRequest;
import org.ufcu.document_service.dto.DocumentSignResponse;
import org.ufcu.document_service.dto.DocumentUploadRequest;
import org.ufcu.document_service.dto.DocumentUploadResponse;
import org.ufcu.document_service.service.DocumentService;

@RestController
@RequestMapping("/api/v1/documents/retail")
@RequiredArgsConstructor
public class DocumentController {

    @Autowired
    private final DocumentService documentService;

    @PostMapping("/upload")
    public ResponseEntity<DocumentUploadResponse> uploadDocuments(
            @RequestBody DocumentUploadRequest request) {
        DocumentUploadResponse response = documentService.uploadDocuments(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PostMapping("/sign")
    public ResponseEntity<DocumentSignResponse> signDocument(
            @RequestBody DocumentSignRequest request) {
        DocumentSignResponse response = documentService.signDocument(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}