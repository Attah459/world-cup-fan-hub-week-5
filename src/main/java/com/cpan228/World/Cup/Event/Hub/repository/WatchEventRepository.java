package com.cpan228.World.Cup.Event.Hub.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.cpan228.World.Cup.Event.Hub.model.WatchEvent;

@Repository
public interface WatchEventRepository extends JpaRepository<WatchEvent, Long> {

    // partial search on titles ignoring case
    Page<WatchEvent> findByTitleContainingIgnoreCase(String title, Pageable pageable);

    // filter things out if capacity is higher than input
    Page<WatchEvent> findByCapacityGreaterThan(int capacity, Pageable pageable);

    // sorting largest events by spots first
    @Query("SELECT e FROM WatchEvent e ORDER BY e.capacity DESC")
    Page<WatchEvent> findLargestEvents(Pageable pageable);

    // match partial venue text and set min spots, sorting by time
    @Query("SELECT e FROM WatchEvent e WHERE e.venue LIKE %?1% AND e.capacity >= ?2 ORDER BY e.eventTime ASC")
    Page<WatchEvent> findEventsByVenueAndCapacity(String venue, int minCapacity, Pageable pageable);
}
