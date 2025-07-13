package com.voting.Services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.voting.Model.OptionVote;
import com.voting.Model.Poll;
import com.voting.Repository.PollRepository;

@Service
public class PollService 
{	
	private final PollRepository pollRepository;
	
	
	public PollService(PollRepository pollRepository) {
		
		this.pollRepository = pollRepository;
	}


	public Poll createPoll(Poll poll) 
	{		
		return pollRepository.save(poll);
	}
	
	public List<Poll> getAllPolls()
	{
		return pollRepository.findAll();
	}


	public Optional<Poll> getPollById(Long id) {
		// TODO Auto-generated method stub
		return pollRepository.findById(id);
	}


	public void  vote(Long pollId, int optionIndex) 
	{
		// TODO Auto-generated method stub
		//get poll from Db
		Poll poll = pollRepository.findById(pollId)
				.orElseThrow(() -> new RuntimeException("Poll not found"));		
		
		//get All Options		
		List<OptionVote> options =  poll.getOptions();
		
		//If index for vote is not valid, throw error
		if(optionIndex < 0 || optionIndex >= options.size())
		{
			throw new IllegalArgumentException("Invalid Option index");
		}
		
		//Get Selected Option
		OptionVote selectedOption = options.get(optionIndex);
				
		//Increment vote for selected option
		selectedOption.setVoteCount(selectedOption.getVoteCount() + 1);
		
		//save incremented option into the database
		pollRepository.save(poll);
		
	}
	
}
