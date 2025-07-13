package com.voting.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.voting.Model.Poll;
//import com.voting.Model.Vote;
import com.voting.Services.PollService;
import com.voting.request.Vote;

@RestController
@RequestMapping("/api/polls")
@CrossOrigin(origins = "http://localhost:4200/")
public class PollController 
{
	
	private final PollService pollService;	
	
	public PollController(PollService pollService) {
		super();
		this.pollService = pollService;
	}


	@PostMapping
	public Poll createPoll(@RequestBody Poll poll)
	{
		return pollService.createPoll(poll);
	}
	
	@GetMapping
	public List<Poll> getAllPolls()
	{
		return pollService.getAllPolls();
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Poll> getPoll(@PathVariable Long id)
	{
		return pollService.getPollById(id)
				.map(ResponseEntity::ok)
				.orElse(ResponseEntity.noContent().build());
	}
	
	@PostMapping("/vote")
	public void vote(@RequestBody Vote vote)
	{
		 pollService.vote(vote.getPollId(),vote.getOptionIndex());
	}
	
}
