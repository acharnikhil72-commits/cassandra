package com.TBS.Nikhil.model;

import java.io.Serializable;
import java.util.UUID;

import org.springframework.data.cassandra.core.cql.PrimaryKeyType;
import org.springframework.data.cassandra.core.mapping.PrimaryKeyClass;
import org.springframework.data.cassandra.core.mapping.PrimaryKeyColumn;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@PrimaryKeyClass
@Data
@NoArgsConstructor
@AllArgsConstructor
public class EventSeatKey implements Serializable {

    private static final long serialVersionUID = 1L;

    @PrimaryKeyColumn(name = "event_id", ordinal = 0, type = PrimaryKeyType.PARTITIONED)
    private UUID eventId;

    @PrimaryKeyColumn(name = "seat_id", ordinal = 1, type = PrimaryKeyType.CLUSTERED)
    private String seatId;
}
