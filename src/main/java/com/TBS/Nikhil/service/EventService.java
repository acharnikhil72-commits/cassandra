package com.TBS.Nikhil.service;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.datastax.oss.driver.api.core.CqlSession;
import com.TBS.Nikhil.model.Event;
import com.TBS.Nikhil.model.EventSeat;
import com.TBS.Nikhil.model.EventSeatKey;
import com.TBS.Nikhil.repository.EventRepository;
import com.TBS.Nikhil.repository.EventSeatRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EventService {

    private final EventRepository eventRepository;
    private final EventSeatRepository eventSeatRepository;
    private final CqlSession cqlSession;

    public Event createEvent(Event event, List<String> seatIds) {
        event.setId(UUID.randomUUID());
        Event savedEvent = eventRepository.save(event);

        List<EventSeat> seats = seatIds.stream()
                .map(seatId -> new EventSeat(
                        new EventSeatKey(savedEvent.getId(), seatId),
                        "AVAILABLE"))
                .toList();
        eventSeatRepository.saveAll(seats);
        return savedEvent;
    }

    public Event getEvent(UUID eventId) {
        return eventRepository.findById(eventId).orElseThrow();
    }

    public List<EventSeat> getSeats(UUID eventId) {
        return eventSeatRepository.findByKeyEventId(eventId);
    }

    public boolean holdSeat(UUID eventId, String seatId) {
        var statement = cqlSession.prepare(
                "UPDATE event_seat SET status = 'HELD' "
                        + "WHERE event_id = ? AND seat_id = ? IF status = 'AVAILABLE'");
        return cqlSession.execute(statement.bind(eventId, seatId)).wasApplied();
    }
}
