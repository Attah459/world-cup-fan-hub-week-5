package com.cpan228.World.Cup.Event.Hub.service;


import com.cpan228.World.Cup.Event.Hub.model.Match;
import java.time.LocalDateTime;
import lombok.Getter;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@Getter
public class MatchService {

    private List<Match> matchList = new ArrayList<>();
    private long matchId = 1;

    public MatchService(TeamService teamService) {
        // Add 3 default opening games of 2026 World Cup
        Match match1 = new Match();
        match1.setHomeTeam(teamService.getTeamById(1L)); // USA
        match1.setAwayTeam(teamService.getTeamById(2L)); // Canada
        match1.setMatchTime(LocalDateTime.of(2026, 6, 11, 18, 0));
        addMatch(match1);

        Match match2 = new Match();
        match2.setHomeTeam(teamService.getTeamById(3L)); // Mexico
        match2.setAwayTeam(teamService.getTeamById(4L)); // Costa Rica
        match2.setMatchTime(LocalDateTime.of(2026, 6, 12, 20, 0));
        addMatch(match2);

        Match match3 = new Match();
        match3.setHomeTeam(teamService.getTeamById(5L)); // Panama
        match3.setAwayTeam(teamService.getTeamById(6L)); // Jamaica
        match3.setMatchTime(LocalDateTime.of(2026, 6, 13, 15, 0));
        addMatch(match3);
    }

    public void addMatch(Match match){

        match.setId(matchId++);
        if(match.getStatus() == null || match.getStatus().isEmpty())
            match.setStatus("SCHEDULED");

        matchList.add(match);

    }




}
