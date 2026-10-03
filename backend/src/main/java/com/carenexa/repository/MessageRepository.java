package com.carenexa.repository;
import com.carenexa.entity.Message; import org.springframework.data.jpa.repository.JpaRepository; import java.util.*;
public interface MessageRepository extends JpaRepository<Message,UUID> { java.util.List<Message> findByConversationIdOrderByCreatedAtAsc(UUID conversationId); }
