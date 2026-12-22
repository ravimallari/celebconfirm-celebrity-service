package com.celebconfirm.celebrityservice.services.marketingcompany;

import com.celebconfirm.celebrityservice.exceptions.DuplicateEmailException;
import com.celebconfirm.celebrityservice.exceptions.MarketingCompanyNotFoundException;
import com.celebconfirm.celebrityservice.models.MarketingCompany;
import com.celebconfirm.celebrityservice.models.Status;
import com.celebconfirm.celebrityservice.repos.MarketingCompanyRepo;
import com.celebconfirm.celebrityservice.repos.ProfileRepo;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class StorageMarketingCompanyService implements IMarketingCompanyService {

    private final MarketingCompanyRepo marketingCompanyRepo;
    private final ProfileRepo profileRepo;

    public StorageMarketingCompanyService(MarketingCompanyRepo marketingCompanyRepo, ProfileRepo profileRepo) {
        this.marketingCompanyRepo = marketingCompanyRepo;
        this.profileRepo = profileRepo;
    }

    @Override
    public List<MarketingCompany> getAllMarketingCompanies(String industry) {
        return industry == null ? marketingCompanyRepo.findAll() : marketingCompanyRepo.findByIndustryIgnoreCase(industry);
    }

    @Override
    public MarketingCompany getMarketingCompanyById(UUID id) {
        return marketingCompanyRepo.findById(id).orElseThrow(() -> new MarketingCompanyNotFoundException(id));
    }

    @Override
    public MarketingCompany createMarketingCompany(MarketingCompany company) {
        if (profileRepo.existsByEmail(company.getEmail())) {
            throw new DuplicateEmailException(company.getEmail());
        }
        company.setStatus(Status.ACTIVE);
        return marketingCompanyRepo.save(company);
    }

    @Override
    public MarketingCompany replaceMarketingCompany(UUID id, MarketingCompany company) {
        MarketingCompany existing = getMarketingCompanyById(id);
        if (profileRepo.existsByEmailAndIdNot(company.getEmail(), id)) {
            throw new DuplicateEmailException(company.getEmail());
        }
        existing.setName(company.getName());
        existing.setEmail(company.getEmail());
        existing.setIndustry(company.getIndustry());
        existing.setWebsite(company.getWebsite());
        return marketingCompanyRepo.save(existing);
    }

    @Override
    public void deleteMarketingCompany(UUID id) {
        if (!marketingCompanyRepo.existsById(id)) {
            throw new MarketingCompanyNotFoundException(id);
        }
        marketingCompanyRepo.deleteById(id);
    }
}
