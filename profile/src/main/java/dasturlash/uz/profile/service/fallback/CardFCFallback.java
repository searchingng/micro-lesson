package dasturlash.uz.profile.service.fallback;

import dasturlash.uz.profile.dto.card.CardDTO;
import dasturlash.uz.profile.dto.card.CardDetailDTO;
import dasturlash.uz.profile.service.CardFeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class CardFCFallback implements CardFeignClient {

    @Override
    public ResponseEntity<List<CardDTO>> getCardsByOwnerId(String ownerId) {
        return ResponseEntity.ok(new ArrayList<>());
    }

    @Override
    public ResponseEntity<List<CardDetailDTO>> getCardDetailsByOwnerId(String ownerId) {
        return ResponseEntity.ok(new ArrayList<>());
    }
}
