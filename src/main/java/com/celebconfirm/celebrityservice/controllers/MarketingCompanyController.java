package com.celebconfirm.celebrityservice.controllers;

import com.celebconfirm.celebrityservice.dtos.MarketingCompanyDto;
import com.celebconfirm.celebrityservice.models.MarketingCompany;
import com.celebconfirm.celebrityservice.services.marketingcompany.IMarketingCompanyService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/marketing-companies")
public class MarketingCompanyController {

    private final IMarketingCompanyService marketingCompanyService;

    public MarketingCompanyController(IMarketingCompanyService marketingCompanyService) {
        this.marketingCompanyService = marketingCompanyService;
    }

    @GetMapping
    public List<MarketingCompanyDto> getAllMarketingCompanies(@RequestParam(required = false) String industry,
                                                              @RequestParam(required = false) String location) {
        List<MarketingCompanyDto> dtos = new ArrayList<>();
        for (MarketingCompany company : marketingCompanyService.getAllMarketingCompanies(industry, location)) {
            dtos.add(from(company));
        }
        return dtos;
    }

    @GetMapping("/{id}")
    public MarketingCompanyDto getMarketingCompanyById(@PathVariable UUID id) {
        return from(marketingCompanyService.getMarketingCompanyById(id));
    }

    @PostMapping
    public ResponseEntity<MarketingCompanyDto> createMarketingCompany(@RequestBody MarketingCompanyDto dto) {
        MarketingCompany created = marketingCompanyService.createMarketingCompany(from(dto));
        return ResponseEntity.created(URI.create("/marketing-companies/" + created.getId())).body(from(created));
    }

    @PutMapping("/{id}")
    public MarketingCompanyDto replaceMarketingCompany(@PathVariable UUID id, @RequestBody MarketingCompanyDto dto) {
        return from(marketingCompanyService.replaceMarketingCompany(id, from(dto)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMarketingCompany(@PathVariable UUID id) {
        marketingCompanyService.deleteMarketingCompany(id);
        return ResponseEntity.noContent().build();
    }

    private MarketingCompany from(MarketingCompanyDto dto) {
        MarketingCompany company = new MarketingCompany();
        company.setName(dto.getName());
        company.setEmail(dto.getEmail());
        company.setIndustry(dto.getIndustry());
        company.setWebsite(dto.getWebsite());
        company.setContactPerson(dto.getContactPerson());
        company.setContactPhone(dto.getContactPhone());
        company.setLocation(dto.getLocation());
        company.setDescription(dto.getDescription());
        company.setEmployeeCount(dto.getEmployeeCount());
        return company;
    }

    private MarketingCompanyDto from(MarketingCompany company) {
        MarketingCompanyDto dto = new MarketingCompanyDto();
        dto.setId(company.getId());
        dto.setName(company.getName());
        dto.setEmail(company.getEmail());
        dto.setIndustry(company.getIndustry());
        dto.setWebsite(company.getWebsite());
        dto.setContactPerson(company.getContactPerson());
        dto.setContactPhone(company.getContactPhone());
        dto.setLocation(company.getLocation());
        dto.setDescription(company.getDescription());
        dto.setEmployeeCount(company.getEmployeeCount());
        return dto;
    }
}
