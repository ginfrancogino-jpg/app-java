package com.tintme.repository;

import com.tintme.model.tintmeVideoCall;
import com.tintme.model.tintmeUserApp;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface tintmeVideoCallRepository extends JpaRepository<tintmeVideoCall, Long> {
    List<tintmeVideoCall> findByCallerOrReceiverOrderByStartTimeDesc(tintmeUserApp caller, tintmeUserApp receiver);
    List<tintmeVideoCall> findByReceiverAndStatus(tintmeUserApp receiver, String status);
}
