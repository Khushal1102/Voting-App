package com.voting.Model;

import jakarta.persistence.Embeddable;
import jakarta.persistence.Entity;


@Embeddable
public class OptionVote 
{
	private String optionText;
	private Long voteCount = 0L;
	
	public OptionVote() {
		super();
		// TODO Auto-generated constructor stub
	}

	public OptionVote(String optionText, Long voteCount) {
		super();
		this.optionText = optionText;
		this.voteCount = voteCount;
	}

	@Override
	public String toString() {
		return "OptionVote [optionText=" + optionText + ", voteCount=" + voteCount + "]";
	}

	public String getOptionText() {
		return optionText;
	}

	public void setOptionText(String optionText) {
		this.optionText = optionText;
	}

	public Long getVoteCount() {
		return voteCount;
	}

	public void setVoteCount(Long voteCount) {
		this.voteCount = voteCount;
	}

	
	
	
	
}
