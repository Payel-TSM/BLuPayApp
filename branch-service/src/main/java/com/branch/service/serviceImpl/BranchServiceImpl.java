package com.branch.service.serviceImpl;

import com.branch.service.entity.Branch;
import com.branch.service.repository.BranchRepository;
import com.branch.service.service.BranchService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BranchServiceImpl implements BranchService {

    @Autowired
    private BranchRepository branchRepository;

    @Override
    public Branch saveBranch(Branch branch) {
        return branchRepository.save(branch);
    }

    @Override
    public List<Branch> getAllBranches() {
        return branchRepository.findAll();
    }

    @Override
    public Optional<Branch> getBranchById(Long branchId) {
        return branchRepository.findById(branchId);
    }

    @Override
    public Branch updateBranch(Long branchId, Branch branch) {
        Branch existing = branchRepository.findById(branchId)
                .orElseThrow(() -> new RuntimeException("Branch not found with id: " + branchId));

        existing.setBranchName(branch.getBranchName());
        existing.setLocation(branch.getLocation());
        existing.setIfscCode(branch.getIfscCode());
        existing.setPhoneNo(branch.getPhoneNo());

        return branchRepository.save(existing);
    }

    @Override
    public void deleteBranch(Long branchId) {
        branchRepository.deleteById(branchId);
    }
}
