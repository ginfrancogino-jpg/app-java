package com.tintme.repository;

import com.tintme.model.tintmeBugReport;
import com.tintme.model.tintmeUserApp;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface tintmeBugReportRepository extends JpaRepository<tintmeBugReport, Long> {
    List<tintmeBugReport> findByUserOrderByCreatedAtDesc(tintmeUserApp user);
    List<tintmeBugReport> findByStatusOrderByCreatedAtDesc(String status);
    List<tintmeBugReport> findByCategoryOrderByCreatedAtDesc(String category);
    List<tintmeBugReport> findByPriorityOrderByCreatedAtDesc(String priority);
    List<tintmeBugReport> findAllByOrderByCreatedAtDesc();
}
