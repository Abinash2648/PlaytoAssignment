package com.example.main.Services;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.main.Repositories.LikeRepo;

@Service
public class LeaderboardServ {
	private final LikeRepo likeRepo;
	
	public LeaderboardServ(LikeRepo likeRepo) {
        this.likeRepo = likeRepo;
    }

    public List<Object[]> topUsers() {
        LocalDateTime since = LocalDateTime.now().minusHours(24);
        return likeRepo.leaderboard(since);
    }

}
