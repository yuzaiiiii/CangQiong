package com.sky.service.impl;

import com.sky.context.BaseContext;
import com.sky.entity.UserNoteHistory;
import com.sky.mapper.UserNoteHistoryMapper;
import com.sky.service.UserNoteHistoryService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Slf4j
public class UserNoteHistoryServiceImpl implements UserNoteHistoryService {

    @Autowired
    private UserNoteHistoryMapper userNoteHistoryMapper;

    @Override
    public void saveNoteToHistory(String note) {
        if (note == null || note.trim().isEmpty()) {
            return;
        }
        Long userId = BaseContext.getCurrentId();
        UserNoteHistory userNoteHistory = UserNoteHistory.builder()
                .userId(userId)
                .note(note)
                .createTime(LocalDateTime.now())
                .build();
        userNoteHistoryMapper.insert(userNoteHistory);
    }

    @Override
    public List<String> getNoteHistory() {
        Long userId = BaseContext.getCurrentId();
        return userNoteHistoryMapper.listByUserId(userId);
    }
}
