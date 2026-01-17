package com.sky.service;

import java.util.List;

public interface UserNoteHistoryService {

    /**
     * 保存用户备注到历史记录
     * @param note
     */
    void saveNoteToHistory(String note);

    /**
     * 获取用户历史备注列表
     * @return
     */
    List<String> getNoteHistory();
}
