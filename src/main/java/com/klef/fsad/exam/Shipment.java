package com.klef.fsad.exam;

import javax.persistence.*;
import java.util.Date;

@Entity
@Table(name = "shipment")
public class Shipment {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    
    @Column(name = "name", nullable = false)
    private String name;
    
    @Temporal(TemporalType.DATE)
    @Column(name = "shipment_date")
    private Date date;
    
    @Column(name = "status")
    private String status;
    
    // Default constructor (required by Hibernate)
    public Shipment() {
    }
    
    // Parameterized constructor
    public Shipment(String name, Date date, String status) {
        this.name = name;
        this.date = date;
        this.status = status;
    }
    
    // Getters and Setters
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public Date getDate() {
        return date;
    }
    
    public void setDate(Date date) {
        this.date = date;
    }
    
    public String getStatus() {
        return status;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }
    
    @Override
    public String toString() {
        return "Shipment [id=" + id + ", name=" + name + ", date=" + date + ", status=" + status + "]";
    }
}