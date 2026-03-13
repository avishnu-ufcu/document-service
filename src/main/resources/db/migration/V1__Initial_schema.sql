-- -- Create UFC schema
-- CREATE SCHEMA ufc;
-- GO

-- Document table
CREATE TABLE ufc.documents
(
    document_id   VARCHAR(20) PRIMARY KEY,
    case_id       VARCHAR(36)  NOT NULL,
    customer_id   VARCHAR(36)  NOT NULL,
    document_type VARCHAR(50)  NOT NULL,
    file_name     VARCHAR(255) NOT NULL,
    file_content  VARCHAR(MAX) NOT NULL,
    mime_type     VARCHAR(100) NOT NULL,
    created_at    DATETIME DEFAULT GETDATE(),
    updated_at    DATETIME DEFAULT GETDATE(),
    created_by    VARCHAR(50) DEFAULT 'SYSTEM',
    updated_by    VARCHAR(50) DEFAULT 'SYSTEM',

    CONSTRAINT fk_documents_case
        FOREIGN KEY (case_id)
            REFERENCES ufc.onboarding_case (case_id)
            ON DELETE CASCADE
);

CREATE INDEX idx_documents_case_id
    ON ufc.documents (case_id);


-- Document Signature table
CREATE TABLE ufc.document_signatures
(
    signature_id   BIGINT PRIMARY KEY IDENTITY(1,1),
    document_id    VARCHAR(20) NOT NULL,
    agreed_terms   VARCHAR(MAX),
    signature_type VARCHAR(50) NOT NULL,
    created_at     DATETIME DEFAULT GETDATE(),
    updated_at     DATETIME DEFAULT GETDATE(),
    created_by     VARCHAR(50) DEFAULT 'SYSTEM',
    updated_by     VARCHAR(50) DEFAULT 'SYSTEM',

    CONSTRAINT fk_signatures_document
        FOREIGN KEY (document_id)
            REFERENCES ufc.documents (document_id)
            ON DELETE CASCADE
);

CREATE INDEX idx_signatures_document_id
    ON ufc.document_signatures (document_id);

