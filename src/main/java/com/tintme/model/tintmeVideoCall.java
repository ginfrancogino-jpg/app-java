package com.tintme.model;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "video_calls")
public class tintmeVideoCall {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "caller_id")
    private tintmeUserApp caller;
    
    @ManyToOne
    @JoinColumn(name = "receiver_id")
    private tintmeUserApp receiver;
    
    @Column
    private String callType; // AUDIO, VIDEO
    
    @Column
    private String status; // PENDING, ACTIVE, ENDED, REJECTED, MISSED
    
    @Column
    private LocalDateTime startTime;
    
    @Column
    private LocalDateTime endTime;
    
    @Column
    private Integer duration; // in secondi
    
    @Column
    private String roomId; // WebRTC room identifier
    
    public tintmeVideoCall() {
        this.startTime = LocalDateTime.now();
        this.status = "PENDING";
    }
    
    public tintmeVideoCall(tintmeUserApp caller, tintmeUserApp receiver, String callType) {
        this.caller = caller;
        this.receiver = receiver;
        this.callType = callType;
        this.status = "PENDING";
        this.startTime = LocalDateTime.now();
        this.roomId = generateRoomId();
    }
    
    private String generateRoomId() {
        return "room_" + System.currentTimeMillis() + "_" + (int)(Math.random() * 10000);
    }
    
    // Getters e Setters
    
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public tintmeUserApp getCaller() {
        return caller;
    }
    
    public void setCaller(tintmeUserApp caller) {
        this.caller = caller;
    }
    
    public tintmeUserApp getReceiver() {
        return receiver;
    }
    
    public void setReceiver(tintmeUserApp receiver) {
        this.receiver = receiver;
    }
    
    public String getCallType() {
        return callType;
    }
    
    public void setCallType(String callType) {
        this.callType = callType;
    }
    
    public String getStatus() {
        return status;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }
    
    public LocalDateTime getStartTime() {
        return startTime;
    }
    
    public void setStartTime(LocalDateTime startTime) {
        this.startTime = startTime;
    }
    
    public LocalDateTime getEndTime() {
        return endTime;
    }
    
    public void setEndTime(LocalDateTime endTime) {
        this.endTime = endTime;
    }
    
    public Integer getDuration() {
        return duration;
    }
    
    public void setDuration(Integer duration) {
        this.duration = duration;
    }
    
    public String getRoomId() {
        return roomId;
    }
    
    public void setRoomId(String roomId) {
        this.roomId = roomId;
    }
}
