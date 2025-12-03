package project.spring.Keycloak;

import org.keycloak.component.ComponentModel;
import org.keycloak.models.KeycloakSession;
import org.keycloak.provider.ProviderConfigProperty;
import org.keycloak.provider.ProviderConfigurationBuilder;
import org.keycloak.storage.UserStorageProviderFactory;

import java.util.List;

public class PostgreSQLUserStorageProviderFactory implements UserStorageProviderFactory<PostgreSQLUserStorageProvider> {
    public static final String PROVIDER_ID = "postgresql-user-storage";

    @Override
    public PostgreSQLUserStorageProvider create(KeycloakSession session, ComponentModel model) {
        return new PostgreSQLUserStorageProvider(session, model);
    }

    @Override
    public String getId() {
        return PROVIDER_ID;
    }

    @Override
    public String getHelpText() {
        return "PostgreSQL User Storage Provider for E-commerce Platform";
    }

    @Override
    public List<ProviderConfigProperty> getConfigProperties() {
        return ProviderConfigurationBuilder.create()
                .property()
                .name("jdbcUrl")
                .label("JDBC URL")
                .type(ProviderConfigProperty.STRING_TYPE)
                .defaultValue("jdbc:postgresql://localhost:5432/user_db")
                .helpText("PostgreSQL JDBC connection URL - should match spring.datasource.url")
                .add()
                .property()
                .name("username")
                .label("Database Username")
                .type(ProviderConfigProperty.STRING_TYPE)
                .defaultValue("postgres")
                .helpText("Database username - should match spring.datasource.username")
                .add()
                .property()
                .name("password")
                .label("Database Password")
                .type(ProviderConfigProperty.PASSWORD)
                .defaultValue("root")
                .helpText("Database password - should match spring.datasource.password")
                .add()
                .property()
                .name("userTable")
                .label("User Table Name")
                .type(ProviderConfigProperty.STRING_TYPE)
                .defaultValue("user_entity")
                .helpText("Name of the user table in database (auto-created by JPA)")
                .add()
                .property()
                .name("schema")
                .label("Database Schema")
                .type(ProviderConfigProperty.STRING_TYPE)
                .defaultValue("public")
                .helpText("Database schema name")
                .add()
                .property()
                .name("driverClassName")
                .label("JDBC Driver Class")
                .type(ProviderConfigProperty.STRING_TYPE)
                .defaultValue("org.postgresql.Driver")
                .helpText("PostgreSQL JDBC driver class name")
                .add()
                .property()
                .name("connectionTimeout")
                .label("Connection Timeout")
                .type(ProviderConfigProperty.STRING_TYPE)
                .defaultValue("30000")
                .helpText("Connection timeout in milliseconds")
                .add()
                .build();
    }

}
