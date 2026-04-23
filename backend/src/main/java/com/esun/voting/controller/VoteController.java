package com.esun.voting.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.esun.voting.dto.VoteItemDTO;
import com.esun.voting.dto.VoteRequestDTO;
import com.esun.voting.service.VoteService;

@RestController
@RequestMapping("/api/votes")
@CrossOrigin(origins = "http://localhost:5173")
public class VoteController {

	@Autowired
	private VoteService voteService;

	@GetMapping("/items")
	public ResponseEntity<List<VoteItemDTO>> getAllVoteItems() {
		return ResponseEntity.ok(voteService.getAllVoteItems());
	}

	@PostMapping("/cast")
	public ResponseEntity<Map<String, Object>> vote(@RequestBody VoteRequestDTO request) {
		
		voteService.vote(request);

		Map<String, Object> response = new HashMap<>();
		response.put("status", true);
		response.put("message", "投票成功！");

		return ResponseEntity.ok(response);
	}
	
    @PostMapping("/item")
    public ResponseEntity<Map<String, Object>> addItem(@RequestBody Map<String, String> payload) {
        String itemName = payload.get("itemName");
        voteService.addVoteItem(itemName);
        
        Map<String, Object> response = new HashMap<>();
        response.put("status", true);
        response.put("message", "項目新增成功！");
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{itemNo}")
    public ResponseEntity<Map<String, Object>> deleteItem(@PathVariable Integer itemNo) {
        voteService.deleteVoteItem(itemNo);
        
        Map<String, Object> response = new HashMap<>();
        response.put("status", true);
        response.put("message", "項目刪除成功！");
        return ResponseEntity.ok(response);
    }
}