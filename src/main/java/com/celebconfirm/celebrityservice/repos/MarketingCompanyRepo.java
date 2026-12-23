package com.celebconfirm.celebrityservice.repos;

import com.celebconfirm.celebrityservice.models.MarketingCompany;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface MarketingCompanyRepo extends JpaRepository<MarketingCompany, UUID> {

    List<MarketingCompany> findByIndustryIgnoreCase(String industry);

    List<MarketingCompany> findByLocationIgnoreCase(String location);

    List<MarketingCompany> findByIndustryIgnoreCaseAndLocationIgnoreCase(String industry, String location);
}
