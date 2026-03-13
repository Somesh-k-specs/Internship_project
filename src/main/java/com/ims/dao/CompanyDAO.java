package com.ims.dao;

import com.ims.dto.Company;

public interface CompanyDAO {

    boolean save(Company company);

    Company getById(int cid);

	boolean companyExists(int id);
}
