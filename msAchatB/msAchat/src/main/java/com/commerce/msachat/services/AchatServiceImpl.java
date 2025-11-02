package com.commerce.msachat.services;

import com.commerce.msachat.client.ProductRestClient;
import com.commerce.msachat.dto.ProductDTO;
import com.commerce.msachat.dto.ExchangeRateResponse;
import com.commerce.msachat.entities.Achat;
import com.commerce.msachat.repo.AchatRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AchatServiceImpl implements AchatService {

    private final AchatRepo achatRepo;
    private final ProductRestClient productRestClient;
    private final RestTemplate restTemplate;

    private final String API_KEY = "1557097e3d27af411a86cd21";

    @Override
    public Achat saveAchat(Achat achat) {
        double totalEuro = calculateTotal(achat.getProductsId());

        double rate = getRate(achat.getCurrency());
        achat.setTotal(Math.round(totalEuro * rate * 100.0) / 100.0);

        return achatRepo.save(achat);
    }

    @Override
    public Achat getAchat(Long id) {
        return achatRepo.findById(id).orElse(null);
    }

    @Override
    public Achat updateAchat(Long id, Achat achat) {
        Achat existing = achatRepo.findById(id).orElseThrow(() -> new RuntimeException("Achat not found"));

        existing.setProductsId(achat.getProductsId());
        existing.setCurrency(achat.getCurrency());

        double totalEuro = calculateTotal(achat.getProductsId());
        double rate = getRate(achat.getCurrency());
        existing.setTotal(Math.round(totalEuro * rate * 100.0) / 100.0);

        return achatRepo.save(existing);
    }

    @Override
    public void deleteAchat(Long id) {
        Achat existing = achatRepo.findById(id).orElseThrow(() -> new RuntimeException("Achat not found"));
        achatRepo.delete(existing);
    }

    @Override
    public List<Achat> getAllAchats() {
        return achatRepo.findAll();
    }

    // Méthode pour calculer le total en EUR
    private double calculateTotal(List<Long> productsId) {
        double totalEuro = 0;
        for (Long idP : productsId) {
            ProductDTO p = productRestClient.getProductById(idP);
            totalEuro += p.getPrice();
        }
        return totalEuro;
    }


    private double getRate(String currency) {
        String url = "https://v6.exchangerate-api.com/v6/" + API_KEY + "/latest/EUR";
        ExchangeRateResponse response = restTemplate.getForObject(url, ExchangeRateResponse.class);

        if (response == null || response.getConversionRates() == null || !response.getConversionRates().containsKey(currency)) {
            throw new RuntimeException("Impossible de récupérer le taux pour la devise " + currency);
        }

        return response.getConversionRates().get(currency);
    }
}
