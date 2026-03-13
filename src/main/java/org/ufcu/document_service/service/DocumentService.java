package org.ufcu.document_service.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.ufcu.document_service.domain.Document;
import org.ufcu.document_service.domain.DocumentSignature;
import org.ufcu.document_service.dto.DocumentUploadRequest;
import org.ufcu.document_service.dto.DocumentUploadResponse;
import org.ufcu.document_service.dto.DocumentSignRequest;
import org.ufcu.document_service.dto.DocumentSignResponse;
import org.ufcu.document_service.repository.DocumentRepository;
import org.ufcu.document_service.repository.DocumentSignatureRepository;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

@Slf4j
@Service
@RequiredArgsConstructor
public class DocumentService {

    @Autowired
    private final DocumentRepository documentRepository;
    @Autowired
    private final DocumentSignatureRepository documentSignatureRepository;
    private static final AtomicInteger docCounter = new AtomicInteger(0);

    @Transactional
    public DocumentUploadResponse uploadDocuments(DocumentUploadRequest request) {
        log.info("Uploading documents for caseId: {}, customerId: {}", request.getCaseId(), request.getCustomerId());

        List<String> documentIds = new ArrayList<>();

        for (DocumentUploadRequest.DocumentDetail docDetail : request.getDocuments()) {
            // Generate documentId in DOC-XXX format
            String generatedDocId = "DOC-" + String.format("%03d", docCounter.incrementAndGet());

            // Map DTO to Entity
            Document document = Document.builder()
                    .documentId(generatedDocId)
                    .caseId(request.getCaseId())
                    .customerId(request.getCustomerId())
                    .documentType(docDetail.getDocumentType())
                    .fileName(docDetail.getFileName())
                    .fileContent(docDetail.getFileContent())
                    .mimeType(docDetail.getMimeType())
                    .createdBy("SYSTEM")
                    .updatedBy("SYSTEM")
                    .build();

            Document saved = documentRepository.save(document);
            documentIds.add(saved.getDocumentId());

            log.info("Document uploaded: {} with ID {}", docDetail.getDocumentType(), saved.getDocumentId());
        }

        // Map to Response
        return DocumentUploadResponse.builder()
                .caseId(request.getCaseId())
                .customerId(request.getCustomerId())
                .uploadedCount(documentIds.size())
                .timestamp(LocalDateTime.now())
                .build();
    }

    @Transactional
    public DocumentSignResponse signDocument(DocumentSignRequest request) {
        log.info("Signing document: {} for caseId: {}", request.getDocumentId(), request.getCaseId());

        // Find document by documentId (String)
        Document foundDocument = documentRepository.findById(request.getDocumentId())
                .orElseThrow(() -> new IllegalArgumentException("Document not found with id: " + request.getDocumentId()));

        // Map Request to Entity
        DocumentSignature signature = DocumentSignature.builder()
                .documentId(foundDocument.getDocumentId())
                .signatureType(request.getSignatureType())
                .agreedTerms(request.getAgreedTerms() != null 
                        ? request.getAgreedTerms().toArray(new String[0])
                        : new String[0])
                .createdBy("SYSTEM")
                .updatedBy("SYSTEM")
                .build();

        DocumentSignature saved = documentSignatureRepository.save(signature);

        // Map Entity to Response
        DocumentSignResponse response = DocumentSignResponse.builder()
                .signatureId(saved.getSignatureId())
                .caseId(request.getCaseId())
                .customerId(request.getCustomerId())
                .signatureType(saved.getSignatureType())
                .signedAt(saved.getCreatedAt())
                .status("SIGNED")
                .timestamp(LocalDateTime.now())
                .build();

        log.info("Document signed with signatureId: {}", saved.getSignatureId());
        return response;
    }
}

