package com.celebconfirm.celebrityservice.services.marketingcompany;

import com.celebconfirm.celebrityservice.models.MarketingCompany;

import java.util.List;
import java.util.UUID;

public interface IMarketingCompanyService {
    List<MarketingCompany> getAllMarketingCompanies(String industry);

    MarketingCompany getMarketingCompanyById(UUID id);

    MarketingCompany createMarketingCompany(MarketingCompany company);

    MarketingCompany replaceMarketingCompany(UUID id, MarketingCompany company);

    void deleteMarketingCompany(UUID id);
}
