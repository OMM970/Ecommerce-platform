package usermanagement.usermanagementservice.Config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.JwtDecoders;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Configuration
public class MultiRealmConfig{
    private final Map<String, JwtDecoder> decoders = new ConcurrentHashMap<>();

    @Bean
    public JwtDecoder jwtDecoder() {
        return token -> {
            try {
                String[] parts = token.split("\\.");
                String payload = new String(java.util.Base64.getUrlDecoder().decode(parts[1]));
                String issuer = new com.fasterxml.jackson.databind.ObjectMapper()
                        .readTree(payload)
                        .get("iss")
                        .asText();

                JwtDecoder decoder = decoders.computeIfAbsent(issuer, this::createDecoderForIssuer);
                return decoder.decode(token);
            }catch (Exception e) {
                throw new RuntimeException("Failed to decode JWT", e);
            }
        };
    }

    private JwtDecoder createDecoderForIssuer(String issuerUri) {
        return JwtDecoders.fromIssuerLocation(issuerUri);
    }
}
