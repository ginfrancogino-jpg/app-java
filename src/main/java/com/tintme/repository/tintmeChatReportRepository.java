package com.tintme.repository;

import com.tintme.model.tintmeChatReport;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface tintmeChatReportRepository extends JpaRepository<tintmeChatReport, Long> {
    
    List<tintmeChatReport> findByStatus(tintmeChatReport.ReportStatus status);
    
    List<tintmeChatReport> findByReportedChatId(String chatId);
    
    List<tintmeChatReport> findByReporterUsername(String username);
}
