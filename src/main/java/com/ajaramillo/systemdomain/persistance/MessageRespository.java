package com.ajaramillo.systemdomain.persistance;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ajaramillo.systemdomain.business.model.Message;

import jakarta.transaction.Transactional;
import java.util.List;

@Repository
@Transactional
public interface MessageRespository extends JpaRepository<Message, Long> {
    public List<Message> findBySenderMessageUserId(Long Id);
    public List<Message> findByTicketId(Long Id);
}
