package com.voting.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.voting.Model.Poll;

@Repository
public interface PollRepository extends JpaRepository<Poll, Long>
{
	
}
