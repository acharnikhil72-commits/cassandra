package com.TBS.Nikhil.model;

import org.springframework.data.cassandra.core.mapping.PrimaryKey;
import org.springframework.data.cassandra.core.mapping.Table;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Table("event_seat")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class EventSeat {

    @PrimaryKey
    private EventSeatKey key;

    private String status;
}
