package com.TBS.Nikhil.model;

import java.util.UUID;

import org.springframework.data.cassandra.core.mapping.Column;
import org.springframework.data.cassandra.core.mapping.PrimaryKey;
import org.springframework.data.cassandra.core.mapping.Table;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Table("event")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Event {

    @PrimaryKey
    private UUID id;

    @Column("name")
    private String name;

    @Column("description")
    private String description;

    @Column("venue")
    private String venue;

    @Column("artist_id")
    private UUID artistId;
}
