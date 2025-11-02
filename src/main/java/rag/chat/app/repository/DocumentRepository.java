package rag.chat.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import rag.chat.app.entity.Document;

import java.util.List;
import java.util.UUID;

@Repository
public interface DocumentRepository extends JpaRepository<Document, UUID> {

    List<Document> findBySessionId(UUID sessionId);

    @Query("SELECT COUNT(d) > 0 FROM Document d WHERE d.session.id = :sessionId")
    boolean existsBySessionId(@Param("sessionId") UUID sessionId);

    void deleteBySessionId(UUID sessionId);
}
