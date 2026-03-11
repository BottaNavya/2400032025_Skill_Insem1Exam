package com.exam.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "transport")
public class Transport {

    @Id
    @Column(name = "transport_id", nullable = false, unique = true, length = 20)
    private String transportId;

    @Column(name = "name", nullable = false, length = 100)
    private String name;

    @Column(name = "transport_date", nullable = false)
    private LocalDate date;

    @Column(name = "status", nullable = false, length = 50)
    private String status;

    @Column(name = "source_location", length = 100)
    private String sourceLocation;

    @Column(name = "destination", length = 100)
    private String destination;

    @Column(name = "vehicle_type", length = 50)
    private String vehicleType;

    @Column(name = "driver_name", length = 100)
    private String driverName;

    @Column(name = "capacity")
    private Integer capacity;

    public Transport() {}

    public Transport(String transportId, String name, LocalDate date, String status,
                     String sourceLocation, String destination,
                     String vehicleType, String driverName, Integer capacity) {
        this.transportId    = transportId;
        this.name           = name;
        this.date           = date;
        this.status         = status;
        this.sourceLocation = sourceLocation;
        this.destination    = destination;
        this.vehicleType    = vehicleType;
        this.driverName     = driverName;
        this.capacity       = capacity;
    }

    public String getTransportId()               { return transportId; }
    public void   setTransportId(String id)      { this.transportId = id; }

    public String getName()                      { return name; }
    public void   setName(String name)           { this.name = name; }

    public LocalDate getDate()                   { return date; }
    public void      setDate(LocalDate date)     { this.date = date; }

    public String getStatus()                    { return status; }
    public void   setStatus(String status)       { this.status = status; }

    public String getSourceLocation()                        { return sourceLocation; }
    public void   setSourceLocation(String sourceLocation)   { this.sourceLocation = sourceLocation; }

    public String getDestination()                   { return destination; }
    public void   setDestination(String destination) { this.destination = destination; }

    public String getVehicleType()                       { return vehicleType; }
    public void   setVehicleType(String vehicleType)     { this.vehicleType = vehicleType; }

    public String getDriverName()                    { return driverName; }
    public void   setDriverName(String driverName)   { this.driverName = driverName; }

    public Integer getCapacity()                 { return capacity; }
    public void    setCapacity(Integer capacity) { this.capacity = capacity; }
}
