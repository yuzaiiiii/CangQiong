package com.sky.service;

import com.sky.entity.HistoryRemark;

import java.util.List;

public interface HistoryRemarkService {
    List<HistoryRemark> listByUserId(Long userId);
    void save(String remarkContent);
    List<String> getRecentRemarks(Long userId, int limit);
}
