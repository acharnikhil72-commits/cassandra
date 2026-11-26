package com.TBS.Nikhil.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.cassandra.repository.CassandraRepository;

import com.TBS.Nikhil.model.EventSeat;
import com.TBS.Nikhil.model.EventSeatKey;

public interface EventSeatRepository extends CassandraRepository<EventSeat, EventSeatKey> {

    List<EventSeat> findByKeyEventId(UUID eventId);
}
