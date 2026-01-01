package com.javaweb.service.impl;

import com.javaweb.entity.TransactionEntity;
import com.javaweb.entity.UserEntity;
import com.javaweb.model.dto.TransactionDTO;
import com.javaweb.repository.TransactionRepository;
import com.javaweb.repository.UserRepository;
import com.javaweb.security.utils.SecurityUtils;
import com.javaweb.service.TransactionService;
import org.modelmapper.Conditions;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class TransactionServiceImpl implements TransactionService {
    @Autowired
    private TransactionRepository transactionRepository;
    @Autowired
    private ModelMapper modelMapper;
    @Autowired
    private UserRepository userRepository;
    @Override
    public List<TransactionDTO> findTransactionByCode(Long customerId, String code) {
        List<TransactionEntity> entities = transactionRepository.findByCustomerIdAndCode(customerId, code);
        return entities.stream()
                .map(entity -> modelMapper.map(entity, TransactionDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public TransactionDTO addOrUpdateTransaction(TransactionDTO transactionDTO) {
        TransactionEntity entity;

        // ✅ Nếu có id → update
        if (transactionDTO.getId() != null) {
            TransactionEntity oldEntity = transactionRepository.findById(transactionDTO.getId())
                    .orElseThrow(() -> new RuntimeException("Transaction not found with id: " + transactionDTO.getId()));

            // Chỉ map các field khác null
            modelMapper.getConfiguration().setPropertyCondition(Conditions.isNotNull());
            modelMapper.map(transactionDTO, oldEntity);

            // Cập nhật người sửa nếu có quyền
            if (SecurityUtils.getAuthorities().contains("ROLE_MANAGER") || SecurityUtils.getAuthorities().contains("ROLE_STAFF")) {
                Long modifiedId = SecurityUtils.getPrincipal().getId();
                UserEntity userEntity = userRepository.findById(modifiedId)
                        .orElseThrow(() -> new RuntimeException("User not found with id: " + modifiedId));
                oldEntity.setModifiedBy(userEntity.getFullName());
                System.out.println(oldEntity.getModifiedBy());
            }

            oldEntity.setModifiedDate(new Date());
            entity = oldEntity;
        }

        // ✅ Nếu chưa có id → thêm mới
        else {
            entity = modelMapper.map(transactionDTO, TransactionEntity.class);

            // Nếu có quyền nhân viên hoặc manager thì set createdBy
            if (SecurityUtils.getAuthorities().contains("ROLE_MANAGER") || SecurityUtils.getAuthorities().contains("ROLE_STAFF")) {
                Long createdId = SecurityUtils.getPrincipal().getId();
                UserEntity userEntity = userRepository.findById(createdId)
                        .orElseThrow(() -> new RuntimeException("User not found with id: " + createdId));

                entity.setCreatedBy(userEntity.getFullName());

            }

            entity.setCreatedDate(new Date());


    }
        // ✅ Lưu DB
        TransactionEntity savedEntity;
        try {
            System.out.println("Saving transaction...");
            savedEntity = transactionRepository.save(entity);
            System.out.println("Transaction saved!");
        } catch (Exception e) {
            e.printStackTrace();
            throw e;
        }

        // ✅ Map ngược lại sang DTO
        TransactionDTO result = modelMapper.map(savedEntity, TransactionDTO.class);
        return result;
    }
    @Transactional
    @Override
    public void deleteTransaction(List<Long> id) {
        transactionRepository.deleteByIdIn(id);
    }

}
