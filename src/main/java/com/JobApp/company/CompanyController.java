package com.JobApp.company;

import com.JobApp.job.Job;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/company")
public class CompanyController {

    private final CompanyService companyService;
    public CompanyController(CompanyService companyService) {
        this.companyService = companyService;
    }

    // home to test the connection
    @GetMapping("/home")
    public ResponseEntity<String> home(){
        return new ResponseEntity<>("In Company Home", HttpStatus.OK);
    }

    // GET /companies
    @GetMapping
    public ResponseEntity<?> getAllCompanies(){
        List<Company> companies = companyService.getAllCompanies();

        if (companies.isEmpty()) return new ResponseEntity<>("No Companies Found", HttpStatus.NOT_FOUND);

        return new ResponseEntity<>(companies, HttpStatus.OK);
    }

    // GET /companies/{id}
    @GetMapping("/{id}")
    public ResponseEntity<Company> getCompanyById(@PathVariable Long id) {
        Company company= companyService.getCompanyById(id);
        if(company!=null) return new ResponseEntity<>(company, HttpStatus.OK);

        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    // POST /companies
    @PostMapping
    public ResponseEntity<String> createCompany(@RequestBody Company company) {
        companyService.createCompany(company);
        return new ResponseEntity<>("Company Added Successfully", HttpStatus.CREATED);
    }

    // PUT /companies/{id}
    @PutMapping("/{id}")
    public ResponseEntity<String> updateCompany(
            @PathVariable Long id,
            @RequestBody Company updatedCompany) {

        boolean updated = companyService.updateCompanyById(id, updatedCompany);
        if (updated) {
            return ResponseEntity.ok("Company updated successfully");
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    // DELETE /companies/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteCompany(@PathVariable Long id) {
        boolean deleted = companyService.deleteCompanyById(id);
        if (deleted) return ResponseEntity.ok("Company deleted successfully");

        return new ResponseEntity<>("Company Not Found", HttpStatus.NOT_FOUND);
    }
}
