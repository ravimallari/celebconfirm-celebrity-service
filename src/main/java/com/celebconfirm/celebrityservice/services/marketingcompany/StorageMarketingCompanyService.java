package com.celebconfirm.celebrityservice.services.marketingcompany;

import com.celebconfirm.celebrityservice.exceptions.DuplicateEmailException;
import com.celebconfirm.celebrityservice.exceptions.InvalidRequestException;
import com.celebconfirm.celebrityservice.exceptions.MarketingCompanyNotFoundException;
import com.celebconfirm.celebrityservice.exceptions.ProfileHasBookingsException;
import com.celebconfirm.celebrityservice.models.MarketingCompany;
import com.celebconfirm.celebrityservice.models.Status;
import com.celebconfirm.celebrityservice.repos.BookingRepo;
import com.celebconfirm.celebrityservice.repos.MarketingCompanyRepo;
import com.celebconfirm.celebrityservice.repos.ProfileRepo;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class StorageMarketingCompanyService implements IMarketingCompanyService {

    private final MarketingCompanyRepo marketingCompanyRepo;
    private final ProfileRepo profileRepo;
    private final BookingRepo bookingRepo;

    public StorageMarketingCompanyService(MarketingCompanyRepo marketingCompanyRepo, ProfileRepo profileRepo,
                                          BookingRepo bookingRepo) {
        this.marketingCompanyRepo = marketingCompanyRepo;
        this.profileRepo = profileRepo;
        this.bookingRepo = bookingRepo;
    }

    @Override
    public List<MarketingCompany> getAllMarketingCompanies(String industry, String location) {
        if (industry != null && location != null) {
            return marketingCompanyRepo.findByIndustryIgnoreCaseAndLocationIgnoreCase(industry, location);
        }
        if (industry != null) {
            return marketingCompanyRepo.findByIndustryIgnoreCase(industry);
        }
        return location != null ? marketingCompanyRepo.findByLocationIgnoreCase(location) : marketingCompanyRepo.findAll();
    }

    @Override
    public MarketingCompany getMarketingCompanyById(UUID id) {
        return marketingCompanyRepo.findById(id).orElseThrow(() -> new MarketingCompanyNotFoundException(id));
    }

    @Override
    public MarketingCompany createMarketingCompany(MarketingCompany company) {
        validate(company);
        if (profileRepo.existsByEmail(company.getEmail())) {
            throw new DuplicateEmailException(company.getEmail());
        }
        company.setStatus(Status.ACTIVE);
        return marketingCompanyRepo.save(company);
    }

    @Override
    public MarketingCompany replaceMarketingCompany(UUID id, MarketingCompany company) {
        MarketingCompany existing = getMarketingCompanyById(id);
        validate(company);
        if (profileRepo.existsByEmailAndIdNot(company.getEmail(), id)) {
            throw new DuplicateEmailException(company.getEmail());
        }
        existing.setName(company.getName());
        existing.setEmail(company.getEmail());
        existing.setIndustry(company.getIndustry());
        existing.setWebsite(company.getWebsite());
        existing.setContactPerson(company.getContactPerson());
        existing.setContactPhone(company.getContactPhone());
        existing.setLocation(company.getLocation());
        existing.setDescription(company.getDescription());
        existing.setEmployeeCount(company.getEmployeeCount());
        return marketingCompanyRepo.save(existing);
    }

    @Override
    public void deleteMarketingCompany(UUID id) {
        if (!marketingCompanyRepo.existsById(id)) {
            throw new MarketingCompanyNotFoundException(id);
        }
        if (bookingRepo.existsByMarketingCompany_Id(id)) {
            throw new ProfileHasBookingsException(id);
        }
        marketingCompanyRepo.deleteById(id);
    }

    private void validate(MarketingCompany company) {
        if (company.getEmployeeCount() != null && company.getEmployeeCount() < 1) {
            throw new InvalidRequestException("Employee count must be at least 1");
        }
    }
}
