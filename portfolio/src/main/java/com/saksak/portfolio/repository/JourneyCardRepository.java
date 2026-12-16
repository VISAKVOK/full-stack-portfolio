package com.saksak.portfolio.repository;

import com.saksak.portfolio.entity.JourneyCard;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JourneyCardRepository extends JpaRepository<JourneyCard, Long> {

}
