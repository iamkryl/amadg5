package com.appdev.geeks.amadg5.repository;

import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.appdev.geeks.amadg5.entity.CommunicationEntity;  

@Repository
public interface CommunicationRepository extends JpaRepository<CommunicationEntity, Integer>{
    public CommunicationEntity findByTitle(String title);
}
