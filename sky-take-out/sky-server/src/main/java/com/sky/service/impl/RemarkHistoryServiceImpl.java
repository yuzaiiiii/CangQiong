package com.sky.service.impl;

import com.sky.context.BaseContext;
import com.sky.entity.RemarkHistory;
import com.sky.mapper.RemarkHistoryMapper;
import com.sky.service.RemarkHistoryService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Slf4j
public class RemarkHistoryServiceImpl implements RemarkHistoryService {

    @Autowired
    private RemarkHistoryMapper remarkHistoryMapper;

    @Override
    public void addRemark(String remark) {
        Long userId = BaseContext.getCurrentId();
        RemarkHistory remarkHistory = RemarkHistory.builder()
                .userId(userId)
                .remark(remark)
                .createTime(LocalDateTime.now())
                .build();
        remarkHistoryMapper.insert(remarkHistory);
    }

    @Override
    public List<RemarkHistory> getRemarkHistory(Integer limit) {
        Long userId = BaseContext.getCurrentId();
        return remarkHistoryMapper.listByUserId(userId, limit);
    }

    @Override
    public void deleteRemark(Long id) {
        remarkHistoryMapper.deleteById(id);
    }
}