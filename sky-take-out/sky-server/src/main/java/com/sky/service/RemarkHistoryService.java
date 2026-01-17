package com.sky.service;

import com.sky.entity.RemarkHistory;

import java.util.List;

public interface RemarkHistoryService {

    void addRemark(String remark);

    List<RemarkHistory> getRemarkHistory(Integer limit);

    void deleteRemark(Long id);
}