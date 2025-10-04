package dasturlash.uz.transaction.service;

import lombok.Getter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.stereotype.Component;

@Component
@RefreshScope
@Getter
public class PropertyService {

    @Value("${accounts.message}")
    private String message;

}
