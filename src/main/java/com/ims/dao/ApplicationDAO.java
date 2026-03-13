package com.ims.dao;

import java.util.List;
import com.ims.dto.Application;

public interface ApplicationDAO {

    boolean apply(int iid,int sid);

    boolean updateStatus(int aid,String status);

    List<Application> getByStudent(int sid);
    
    boolean isAlreadyApplied(int iid, int sid);
}
