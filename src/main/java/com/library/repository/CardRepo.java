package com.library.repository;

import com.library.entity.Card;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CardRepo extends JpaRepository<Long, Card> {
}
