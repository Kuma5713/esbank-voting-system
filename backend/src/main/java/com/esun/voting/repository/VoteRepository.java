package com.esun.voting.repository;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import com.esun.voting.dto.VoteRequestDTO;
import com.esun.voting.dto.VoteItemDTO;

@Repository
public class VoteRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public List<VoteItemDTO> findAllVoteItemsWithCount() {
        String sql = "EXEC sp_GetVoteItemsWithCount";
        
        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(VoteItemDTO.class));
    }
    
    public void addVoteRecord(VoteRequestDTO request) {
        String sql = "EXEC sp_AddVoteRecord ?, ?";
        
        jdbcTemplate.update(sql, request.getItemNo(), request.getVoterName());
    }
    
    public void addItem(String itemName) {
        String sql = "EXEC sp_AddVoteItem ?";
        jdbcTemplate.update(sql, itemName);
    }

    public void deleteItem(Integer itemNo) {
        String sql = "EXEC sp_DeleteVoteItem ?";
        jdbcTemplate.update(sql, itemNo);
    }
}