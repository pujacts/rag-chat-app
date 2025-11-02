package rag.chat.app.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import rag.chat.app.entity.ChatSession;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface ChatSessionRepository extends JpaRepository<ChatSession, UUID> {

    List<ChatSession> findByUserIdOrderByUpdatedAtDesc(String userId);

    Optional<ChatSession> findByIdAndUserId(UUID id, String userId);

    @Modifying
    @Query("UPDATE ChatSession s SET s.favorite = NOT s.favorite WHERE s.id = :id AND s.userId = :userId")
    int toggleFavorite(@Param("id") UUID id, @Param("userId") String userId);

    @Query("SELECT s FROM ChatSession s LEFT JOIN FETCH s.messages WHERE s.id = :id")
    Optional<ChatSession> findByIdWithMessages(@Param("id") UUID id);

    Page<ChatSession> findByUserId(String userId, Pageable pageable);

    boolean existsByIdAndUserId(UUID id, String userId);
}