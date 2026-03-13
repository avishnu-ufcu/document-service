package org.ufcu.document_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.ufcu.document_service.domain.DocumentSignature;

@Repository
public interface DocumentSignatureRepository extends JpaRepository<DocumentSignature,String> {

}
