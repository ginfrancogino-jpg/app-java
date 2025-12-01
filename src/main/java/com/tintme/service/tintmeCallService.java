package com.tintme.service;

import com.tintme.model.tintmeVideoCall;
import com.tintme.model.tintmeUserApp;
import com.tintme.repository.tintmeVideoCallRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Optional;

@Service
public class tintmeCallService {
    
    @Autowired
    private tintmeVideoCallRepository callRepository;
    
    /**
     * Inizia una nuova chiamata
     */
    public tintmeVideoCall initiateCall(tintmeUserApp caller, tintmeUserApp receiver, String callType) {
        tintmeVideoCall call = new tintmeVideoCall(caller, receiver, callType);
        return callRepository.save(call);
    }
    
    /**
     * Accetta una chiamata
     */
    public boolean acceptCall(Long callId) {
        Optional<tintmeVideoCall> callOpt = callRepository.findById(callId);
        if (callOpt.isPresent()) {
            tintmeVideoCall call = callOpt.get();
            if ("PENDING".equals(call.getStatus())) {
                call.setStatus("ACTIVE");
                callRepository.save(call);
                return true;
            }
        }
        return false;
    }
    
    /**
     * Rifiuta una chiamata
     */
    public boolean rejectCall(Long callId) {
        Optional<tintmeVideoCall> callOpt = callRepository.findById(callId);
        if (callOpt.isPresent()) {
            tintmeVideoCall call = callOpt.get();
            if ("PENDING".equals(call.getStatus())) {
                call.setStatus("REJECTED");
                call.setEndTime(LocalDateTime.now());
                callRepository.save(call);
                return true;
            }
        }
        return false;
    }
    
    /**
     * Termina una chiamata
     */
    public boolean endCall(Long callId) {
        Optional<tintmeVideoCall> callOpt = callRepository.findById(callId);
        if (callOpt.isPresent()) {
            tintmeVideoCall call = callOpt.get();
            call.setStatus("ENDED");
            call.setEndTime(LocalDateTime.now());
            
            // Calcola la durata
            long duration = ChronoUnit.SECONDS.between(call.getStartTime(), call.getEndTime());
            call.setDuration((int) duration);
            
            callRepository.save(call);
            return true;
        }
        return false;
    }
    
    /**
     * Ottieni lo storico delle chiamate di un utente
     */
    public List<tintmeVideoCall> getUserCalls(tintmeUserApp user) {
        return callRepository.findByCallerOrReceiverOrderByStartTimeDesc(user, user);
    }
    
    /**
     * Ottieni le chiamate in arrivo per un utente
     */
    public List<tintmeVideoCall> getIncomingCalls(tintmeUserApp user) {
        return callRepository.findByReceiverAndStatus(user, "PENDING");
    }
}
