package com.TBS.Nikhil.repository;

import java.util.UUID;

import org.springframework.data.cassandra.repository.CassandraRepository;

import com.TBS.Nikhil.model.Event;

public interface EventRepository extends CassandraRepository<Event, UUID> {
}
