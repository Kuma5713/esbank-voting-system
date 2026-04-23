package com.esun.voting.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data 
@NoArgsConstructor 
@AllArgsConstructor 
public class VoteItemDTO {
	
	private Integer itemNo;       
    private String itemName;      
    private Integer voteCount;    

}
