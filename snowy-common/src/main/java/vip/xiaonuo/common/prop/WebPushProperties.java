package vip.xiaonuo.common.prop;


import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Getter
@Setter
@Component
@ConfigurationProperties(prefix = "fudi.config.common.webpush")
public class WebPushProperties {
    private  String publicKey;
    private  String privateKey;
}
