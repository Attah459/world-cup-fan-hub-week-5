package com.cpan228.World.Cup.Event.Hub.controllers;

import com.cpan228.World.Cup.Event.Hub.model.Team;
import com.cpan228.World.Cup.Event.Hub.model.Match;
import com.cpan228.World.Cup.Event.Hub.service.MatchService;
import com.cpan228.World.Cup.Event.Hub.service.TeamService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class MatchController {

    private MatchService matchService;
    private TeamService teamService;

    public MatchController(MatchService matchService , TeamService teamService){
        this.matchService = matchService;
        this.teamService = teamService;
    }


    @GetMapping("create-match")
    public String displayCreateMatch(Model model){
        model.addAttribute("match", new Match());
        model.addAttribute("teams", teamService.getTeams());
        return "create-match";
    }

    @PostMapping("/create-match")
    public String createMatch(Match match){
        if (match.getHomeTeam() != null) {
            match.setHomeTeam(teamService.getTeamById(match.getHomeTeam().getId()));
        }
        if (match.getAwayTeam() != null) {
            match.setAwayTeam(teamService.getTeamById(match.getAwayTeam().getId()));
        }

        matchService.addMatch(match);
        return "redirect:/matches";

    }



    @GetMapping("/matches")
    public String displayMatches(Model model){
        model.addAttribute("matches", this.matchService.getMatchList());
        return "matches";
    }






}
