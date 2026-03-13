package org.ufcu.document_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.ufcu.document_service.domain.Document;

@Repository
public interface DocumentRepository extends JpaRepository<Document, String> {

}
