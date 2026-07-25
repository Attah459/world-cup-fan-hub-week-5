package com.cpan228.World.Cup.Event.Hub.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.cpan228.World.Cup.Event.Hub.model.WatchEvent;
import com.cpan228.World.Cup.Event.Hub.repository.WatchEventRepository;
import com.cpan228.World.Cup.Event.Hub.service.MatchService;
import com.cpan228.World.Cup.Event.Hub.service.WatchEventService;

@Controller
public class WatchEventController {

    @Autowired
    private WatchEventRepository watchEventRepository;
    
    @Autowired
    private WatchEventService watchEventService;
    
    @Autowired
    private MatchService matchService;

    
    public WatchEventController() {
    }

    public WatchEventController(WatchEventService watchEventService, MatchService matchService) {
        this.watchEventService = watchEventService;
        this.matchService = matchService;
    }

    @GetMapping("/events")
    public String listEvents(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "id") String sort,
            @RequestParam(defaultValue = "ASC") String direction,
            @RequestParam(required = false) String search,
            @RequestParam(defaultValue = "all") String filterType,
            Model model) {

        Sort sortOrder = direction.equalsIgnoreCase("DESC") ? 
                Sort.by(sort).descending() : Sort.by(sort).ascending();
        Pageable pageable = PageRequest.of(page, size, sortOrder);

        Page<WatchEvent> eventPage;

        // check if user actually typed something in the search bar
        if (search != null && !search.trim().isEmpty()) {
            switch (filterType) {
                case "title":
                    eventPage = watchEventRepository.findByTitleContainingIgnoreCase(search, pageable);
                    break;
                case "capacity":
                    int capacityThreshold = 0;
                    try {
                        capacityThreshold = Integer.parseInt(search.trim());
                    } catch (NumberFormatException e) {
                        // default to 0 if they type text instead of numbers
                    }
                    eventPage = watchEventRepository.findByCapacityGreaterThan(capacityThreshold, pageable);
                    break;
                case "largest":
                    eventPage = watchEventRepository.findLargestEvents(pageable);
                    break;
                case "venueCapacity":
                    eventPage = watchEventRepository.findEventsByVenueAndCapacity(search, 20, pageable);
                    break;
                default:
                    eventPage = watchEventRepository.findAll(pageable);
                    break;
            }
        } else {
            // handle the largest filter button even if search field is blank
            if ("largest".equals(filterType)) {
                eventPage = watchEventRepository.findLargestEvents(pageable);
            } else {
                eventPage = watchEventRepository.findAll(pageable);
            }
        }

        // sending properties to events.html grid layout
        model.addAttribute("events", eventPage.getContent());
        model.addAttribute("totalPages", eventPage.getTotalPages());
        model.addAttribute("totalElements", eventPage.getTotalElements());
        model.addAttribute("currentPage", page);
        model.addAttribute("pageSize", size);
        model.addAttribute("hasPrevious", eventPage.hasPrevious());
        model.addAttribute("hasNext", eventPage.hasNext());
        
        // keep old inputs selected when page reloads
        model.addAttribute("search", search);
        model.addAttribute("sort", sort);
        model.addAttribute("direction", direction);
        model.addAttribute("filterType", filterType);

        return "events";
    }
}
