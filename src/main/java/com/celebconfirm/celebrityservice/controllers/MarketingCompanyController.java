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
    public List<MarketingCompanyDto> getAllMarketingCompanies(@RequestParam(required = false) String industry) {
        List<MarketingCompanyDto> dtos = new ArrayList<>();
        for (MarketingCompany company : marketingCompanyService.getAllMarketingCompanies(industry)) {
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
        return company;
    }

    private MarketingCompanyDto from(MarketingCompany company) {
        MarketingCompanyDto dto = new MarketingCompanyDto();
        dto.setId(company.getId());
        dto.setName(company.getName());
        dto.setEmail(company.getEmail());
        dto.setIndustry(company.getIndustry());
        dto.setWebsite(company.getWebsite());
        return dto;
    }
}
