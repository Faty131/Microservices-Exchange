package com.commerce.msachat.web;

import com.commerce.msachat.entities.Achat;
import com.commerce.msachat.services.AchatService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/achat")
@RequiredArgsConstructor
public class AchatController {

    private final AchatService achatService;

    @PostMapping
    public Achat save(@RequestBody Achat achat){
        return achatService.saveAchat(achat);
    }

    @GetMapping("/{id}")
    public Achat get(@PathVariable Long id){
        return achatService.getAchat(id);
    }

    @GetMapping("/all")
    public List<Achat> getAll() {
        return achatService.getAllAchats();
    }

    @PutMapping("/{id}")
    public Achat update(@PathVariable Long id, @RequestBody Achat achat) {
        return achatService.updateAchat(id, achat);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        achatService.deleteAchat(id);
    }
}
