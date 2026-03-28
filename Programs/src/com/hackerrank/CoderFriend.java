package com.hackerrank;

import java.util.List;

public class CoderFriend {
	
	public static void main(String args[]) {
		System.out.println(winner("EHH","EHM"));
	}
	
	public static String winner(String erica,String bob) {
		int ericaScore = getTotalScore(erica);
		int bobScore =  getTotalScore(bob);
		
		if(ericaScore==bobScore) {
			return "Tie";
		}else if(ericaScore>bobScore) {
			return "Erica";
		}else {
			return "Bob";
		}
	}
	
	public static int getTotalScore(String data) {
		List<String> dayScores = List.of(data.split(""));
		return dayScores.stream()
				  .map(ele -> ScoringTable.getScore(ele))
				  .mapToInt(ele -> ele)
				  .sum();
	}
}

enum ScoringTable{
	E(1),
	M(3),
	H(5);
	
	private int score;  
	ScoringTable(int score_) {
		this.score=score_;
	}
	
	public static int getScore(String st) {
		return ScoringTable.valueOf(st).score;
	}
}