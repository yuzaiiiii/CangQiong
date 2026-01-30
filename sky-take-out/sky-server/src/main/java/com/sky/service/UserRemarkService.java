package com.sky.service;

import com.sky.entity.UserRemark;
import java.util.List;

public interface UserRemarkService {

    List<UserRemark> getHistoryRemarks();

    void saveRemark(String remark);
}
