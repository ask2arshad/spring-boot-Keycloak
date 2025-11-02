package com.edversify.edversify.tenants;

import com.edversify.edversify.domain.Tenant;
import org.springframework.web.bind.annotation.*;
import java.util.List;

record TenantCreate(String name, String code, String timezone) {}

@RestController
@RequestMapping("/api/v1/tenants")
public class TenantController {
    private final TenantRepository repo;
    public TenantController(TenantRepository repo){ this.repo = repo; }

    @PostMapping
    public Tenant create(@RequestBody TenantCreate req){
        String tz = (req.timezone() == null || req.timezone().isBlank())
                ? "Asia/Kolkata" : req.timezone();
        // matches: Tenant(Long id, String name, String code, String timezone)
        return repo.save(new Tenant(null, req.name(), req.code(), tz));
    }

    @GetMapping
    public List<Tenant> list(){ return repo.findAll(); }
}
