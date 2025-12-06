package com.perfectsde.PractiseSession.dao;

import com.perfectsde.PractiseSession.constants.CandidateStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.MongoId;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "candidate")
public class CandidateDAO {
    @MongoId
    private String id;
    private String name;
    private String phone;
    private CandidateStatus candidateStatus;
}
