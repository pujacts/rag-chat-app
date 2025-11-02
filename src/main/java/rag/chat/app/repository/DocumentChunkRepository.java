package rag.chat.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import rag.chat.app.entity.DocumentChunk;

import java.util.List;
import java.util.UUID;

@Repository
public interface DocumentChunkRepository extends JpaRepository<DocumentChunk, UUID> {

    List<DocumentChunk> findByDocumentIdOrderByChunkIndex(UUID documentId);

    @Query(value = "SELECT dc.* FROM document_chunks dc " +
            "WHERE dc.document_id IN (SELECT d.id FROM documents d WHERE d.session_id = :sessionId) " +
            "ORDER BY dc.embedding <=> CAST(:embedding AS vector) " +
            "LIMIT :limit", nativeQuery = true)
    List<DocumentChunk> findSimilarChunks(@Param("sessionId") UUID sessionId,
                                          @Param("embedding") String embedding,
                                          @Param("limit") int limit);

    void deleteByDocumentId(UUID documentId);
}
