package com.equiptrack.api.services;
import com.equiptrack.api.dtos.AssignmentRequestDTO;
import com.equiptrack.api.dtos.AssignmentResponseDTO;
import com.equiptrack.api.entities.Asset;
import com.equiptrack.api.entities.Assignment;
import com.equiptrack.api.entities.User;
import com.equiptrack.api.enums.AssetStatus;
import com.equiptrack.api.repositories.AssetRepository;
import com.equiptrack.api.repositories.AssignmentRepository;
import com.equiptrack.api.repositories.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;


@Service
@RequiredArgsConstructor
public class AssignmentService {
    private final AssignmentRepository assignmentRepository;
    private final AssetRepository assetRepository;
    private final UserRepository userRepository;

    @Transactional
    public AssignmentResponseDTO createAssignment(AssignmentRequestDTO assignmentRequestDTO) {

        Asset asset = assetRepository.findById(assignmentRequestDTO.assetId()).orElseThrow(RuntimeException::new);
        User user = userRepository.findById(assignmentRequestDTO.userId()).orElseThrow(RuntimeException::new);
        if(asset.getStatus() != AssetStatus.AVAILABLE){
            throw new RuntimeException("Asset is not available.");
        }

        asset.setStatus(AssetStatus.ASSIGNED);

        Assignment assignmentToSave = Assignment.builder().user(user).asset(asset).assignedAt(LocalDateTime.now()).build();
        Assignment savedAssignment = assignmentRepository.save(assignmentToSave);

        return new AssignmentResponseDTO(savedAssignment.getId()
                ,savedAssignment.getUser().getEmail()
                ,savedAssignment.getUser().getFirstName()+" "+savedAssignment.getUser().getLastName()
                ,savedAssignment.getAsset().getName()
                ,savedAssignment.getAsset().getSerialNumber()
                ,savedAssignment.getAssignedAt()
        );
    }
}