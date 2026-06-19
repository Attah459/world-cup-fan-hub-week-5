package com.cpan228.World.Cup.Event.Hub.model;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Match {


    private Long id;
    @NotNull(message = "Home team cannot be null")
    private Team homeTeam;
    @NotNull(message = "away team cannot be null")
    private Team awayTeam;
    @NotNull(message="Date cannot be null")
    @FutureOrPresent(message = "Date time must be now or in the future")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    private LocalDateTime matchTime;

    private String status;
    private int homeScore;
    private int awayScore;



}
