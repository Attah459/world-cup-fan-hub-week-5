package com.cpan228.World.Cup.Event.Hub.service;

import com.cpan228.World.Cup.Event.Hub.model.Team;
import com.cpan228.World.Cup.Event.Hub.repository.TeamRepositoryJDC;
import com.cpan228.World.Cup.Event.Hub.repository.TeamRepositoryJpa;
import lombok.Getter;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@Getter
public class TeamService {

    private List<Team> teams;

    private TeamRepositoryJpa repo;

    public TeamService(TeamRepositoryJpa repo){
        this.repo = repo;
    }


    public Team getTeamById(Long id){
        return repo.findById(id).orElse(null);
    }

    public List<Team> getTeams(){

        return repo.findAll();

    }


//
//    public Team getTeamById(Long id) {
//        if (id == null) {
//            return null;
//        }
//        for (Team team : teams) {
//            if (team.getId().equals(id)) {
//                return team;
//            }
//        }
//        return null;
//    }
}
