package com.esun.voting.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.esun.voting.aop.BusinessException;
import com.esun.voting.dto.VoteItemDTO;
import com.esun.voting.dto.VoteRequestDTO;
import com.esun.voting.repository.VoteRepository;

@Service
public class VoteService {

    @Autowired
    private VoteRepository voteRepository;

    public List<VoteItemDTO> getAllVoteItems() {
        return voteRepository.findAllVoteItemsWithCount();
    }

    @Transactional 
	public void vote(VoteRequestDTO request) {
		
		if (request.getItemNo() == null || 
			request.getVoterName() == null || 
			request.getVoterName().trim().isEmpty()) {
			throw new BusinessException(400, "投票項目或投票人姓名不得為空");
		}
		voteRepository.addVoteRecord(request);
	}
    
    @Transactional
    public void addVoteItem(String itemName) {
        if (itemName == null || itemName.trim().isEmpty()) {
            throw new BusinessException(400, "項目名稱不得為空");
        }
        voteRepository.addItem(itemName);
    }

    @Transactional
    public void deleteVoteItem(Integer itemNo) {
        if (itemNo == null) {
            throw new BusinessException(400, "項目編號不得為空");
        }
        voteRepository.deleteItem(itemNo);
    }
    
}