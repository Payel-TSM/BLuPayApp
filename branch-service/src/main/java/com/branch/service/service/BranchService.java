package com.branch.service.service;

import com.branch.service.entity.Branch;
import java.util.List;
import java.util.Optional;

public interface BranchService {
    Branch saveBranch(Branch branch);
    List<Branch> getAllBranches();
    Optional<Branch> getBranchById(Long branchId);
    Branch updateBranch(Long branchId, Branch branch);
    void deleteBranch(Long branchId);
}
