package com.tintme.controller;

import com.tintme.model.tintmeBugReport;
import com.tintme.model.tintmeUserApp;
import com.tintme.repository.tintmeBugReportRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/support")
public class tintmeBugReportController {
    
    @Autowired
    private tintmeBugReportRepository bugReportRepository;
    
    /**
     * Pagina pubblica per segnalare bug (accessibile anche da www.tintme.com)
     */
    @GetMapping("/report")
    public String reportBugPage(HttpSession session, Model model) {
        tintmeUserApp user = (tintmeUserApp) session.getAttribute("user");
        if (user != null) {
            model.addAttribute("username", user.getUsername());
            model.addAttribute("email", user.getEmail());
        }
        return "tintme-bug-report";
    }
    
    /**
     * Invia una segnalazione bug
     */
    @PostMapping("/report")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> submitBugReport(
            @RequestParam String title,
            @RequestParam String description,
            @RequestParam String category,
            @RequestParam(required = false) String priority,
            @RequestParam String reporterEmail,
            @RequestParam(required = false) String stepsToReproduce,
            @RequestParam(required = false) String expectedBehavior,
            @RequestParam(required = false) String actualBehavior,
            @RequestParam(required = false) String browserInfo,
            @RequestParam(required = false) String osInfo,
            HttpSession session) {
        
        Map<String, Object> response = new HashMap<>();
        
        try {
            // Validazione
            if (title == null || title.trim().isEmpty()) {
                response.put("success", false);
                response.put("message", "Il titolo è obbligatorio");
                return ResponseEntity.badRequest().body(response);
            }
            
            if (description == null || description.trim().isEmpty()) {
                response.put("success", false);
                response.put("message", "La descrizione è obbligatoria");
                return ResponseEntity.badRequest().body(response);
            }
            
            if (reporterEmail == null || !reporterEmail.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
                response.put("success", false);
                response.put("message", "Email non valida");
                return ResponseEntity.badRequest().body(response);
            }
            
            // Crea la segnalazione
            tintmeBugReport report = new tintmeBugReport();
            report.setTitle(title);
            report.setDescription(description);
            report.setCategory(category);
            report.setPriority(priority != null ? priority : "MEDIUM");
            report.setReporterEmail(reporterEmail);
            report.setStepsToReproduce(stepsToReproduce);
            report.setExpectedBehavior(expectedBehavior);
            report.setActualBehavior(actualBehavior);
            report.setBrowserInfo(browserInfo);
            report.setOsInfo(osInfo);
            report.setStatus("OPEN");
            
            // Associa l'utente se loggato
            tintmeUserApp user = (tintmeUserApp) session.getAttribute("user");
            if (user != null) {
                report.setUser(user);
            }
            
            bugReportRepository.save(report);
            
            response.put("success", true);
            response.put("message", "Segnalazione inviata con successo! Ti contatteremo a " + reporterEmail);
            response.put("reportId", report.getId());
            
            return ResponseEntity.ok(response);
            
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", "Errore nell'invio della segnalazione: " + e.getMessage());
            return ResponseEntity.status(500).body(response);
        }
    }
    
    /**
     * Pannello admin per visualizzare tutte le segnalazioni
     */
    @GetMapping("/admin/reports")
    public String adminReportsPage(HttpSession session, Model model) {
        tintmeUserApp user = (tintmeUserApp) session.getAttribute("user");
        
        if (user == null || !"ADMIN".equals(user.getRole())) {
            return "redirect:/login";
        }
        
        List<tintmeBugReport> reports = bugReportRepository.findAllByOrderByCreatedAtDesc();
        model.addAttribute("reports", reports);
        
        return "tintme-admin-reports";
    }
    
    /**
     * Cambia lo stato di una segnalazione
     */
    @PostMapping("/admin/reports/{reportId}/status")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> updateReportStatus(
            @PathVariable Long reportId,
            @RequestParam String status,
            @RequestParam(required = false) String adminNotes,
            HttpSession session) {
        
        Map<String, Object> response = new HashMap<>();
        
        // Verifica admin
        tintmeUserApp user = (tintmeUserApp) session.getAttribute("user");
        if (user == null || !"ADMIN".equals(user.getRole())) {
            response.put("success", false);
            response.put("message", "Accesso negato");
            return ResponseEntity.status(403).body(response);
        }
        
        try {
            tintmeBugReport report = bugReportRepository.findById(reportId)
                .orElseThrow(() -> new RuntimeException("Segnalazione non trovata"));
            
            report.setStatus(status);
            if (adminNotes != null && !adminNotes.trim().isEmpty()) {
                report.setAdminNotes(adminNotes);
            }
            
            bugReportRepository.save(report);
            
            response.put("success", true);
            response.put("message", "Stato aggiornato a: " + status);
            
            return ResponseEntity.ok(response);
            
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", "Errore: " + e.getMessage());
            return ResponseEntity.status(500).body(response);
        }
    }
    
    /**
     * Cambia la priorità di una segnalazione
     */
    @PostMapping("/admin/reports/{reportId}/priority")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> updateReportPriority(
            @PathVariable Long reportId,
            @RequestParam String priority,
            HttpSession session) {
        
        Map<String, Object> response = new HashMap<>();
        
        // Verifica admin
        tintmeUserApp user = (tintmeUserApp) session.getAttribute("user");
        if (user == null || !"ADMIN".equals(user.getRole())) {
            response.put("success", false);
            response.put("message", "Accesso negato");
            return ResponseEntity.status(403).body(response);
        }
        
        try {
            tintmeBugReport report = bugReportRepository.findById(reportId)
                .orElseThrow(() -> new RuntimeException("Segnalazione non trovata"));
            
            report.setPriority(priority);
            bugReportRepository.save(report);
            
            response.put("success", true);
            response.put("message", "Priorità aggiornata");
            
            return ResponseEntity.ok(response);
            
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", "Errore: " + e.getMessage());
            return ResponseEntity.status(500).body(response);
        }
    }
    
    /**
     * Elimina una segnalazione
     */
    @DeleteMapping("/admin/reports/{reportId}")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> deleteReport(
            @PathVariable Long reportId,
            HttpSession session) {
        
        Map<String, Object> response = new HashMap<>();
        
        // Verifica admin
        tintmeUserApp user = (tintmeUserApp) session.getAttribute("user");
        if (user == null || !"ADMIN".equals(user.getRole())) {
            response.put("success", false);
            response.put("message", "Accesso negato");
            return ResponseEntity.status(403).body(response);
        }
        
        try {
            bugReportRepository.deleteById(reportId);
            
            response.put("success", true);
            response.put("message", "Segnalazione eliminata");
            
            return ResponseEntity.ok(response);
            
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", "Errore: " + e.getMessage());
            return ResponseEntity.status(500).body(response);
        }
    }
    
    /**
     * Le mie segnalazioni (utente loggato)
     */
    @GetMapping("/my-reports")
    public String myReportsPage(HttpSession session, Model model) {
        tintmeUserApp user = (tintmeUserApp) session.getAttribute("user");
        
        if (user == null) {
            return "redirect:/login";
        }
        
        List<tintmeBugReport> reports = bugReportRepository.findByUserOrderByCreatedAtDesc(user);
        model.addAttribute("reports", reports);
        model.addAttribute("username", user.getUsername());
        
        return "tintme-my-reports";
    }
}
