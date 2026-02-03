package com.example.main.Controllers;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.main.Services.LeaderboardServ;

@RestController
@RequestMapping("/api")
public class LeaderboardController {
	 private final LeaderboardServ leaderboardServ;
	 
	 
	    public LeaderboardController(LeaderboardServ leaderboardServ) {
		this.leaderboardServ = leaderboardServ;
	}



		@GetMapping("/leaderboard")
	    public List<Object[]> leaderboard() {
	        return leaderboardServ.topUsers();
	    }

}
