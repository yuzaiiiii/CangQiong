package com.sky.service.impl;

import com.sky.context.BaseContext;
import com.sky.entity.HistoryRemark;
import com.sky.mapper.HistoryRemarkMapper;
import com.sky.service.HistoryRemarkService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Slf4j
public class HistoryRemarkServiceImpl implements HistoryRemarkService {

    @Autowired
    private HistoryRemarkMapper historyRemarkMapper;

    @Override
    public List<HistoryRemark> listByUserId(Long userId) {
        return historyRemarkMapper.listByUserId(userId);
    }

    @Override
    public void save(String remarkContent) {
        Long userId = BaseContext.getCurrentId();
        HistoryRemark existRemark = historyRemarkMapper.findByUserIdAndContent(userId, remarkContent);
        if (existRemark == null) {
            HistoryRemark historyRemark = HistoryRemark.builder()
                    .userId(userId)
                    .remarkContent(remarkContent)
                    .createTime(LocalDateTime.now())
                    .updateTime(LocalDateTime.now())
                    .build();
            historyRemarkMapper.insert(historyRemark);
        }
    }

    @Override
    public List<String> getRecentRemarks(Long userId, int limit) {
        return historyRemarkMapper.getRecentContents(userId, limit);
    }
}
