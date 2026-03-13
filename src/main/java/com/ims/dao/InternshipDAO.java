package com.ims.dao;

import java.util.List;
import com.ims.dto.Internship;

public interface InternshipDAO {

    boolean save(Internship internship);

    List<Internship> getAll();

    /* NEW METHOD - get internships of a particular company */
    List<Internship> getByCompanyId(int cid);
}
