package com.commerce.msachat.services;

import com.commerce.msachat.entities.Achat;
import java.util.List;

public interface AchatService {
    Achat saveAchat(Achat achat);
    Achat getAchat(Long id);
    Achat updateAchat(Long id, Achat achat);
    void deleteAchat(Long id);
    List<Achat> getAllAchats();
}
