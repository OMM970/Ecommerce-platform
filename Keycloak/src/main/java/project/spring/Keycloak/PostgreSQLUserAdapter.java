package project.spring.Keycloak;
import org.keycloak.component.ComponentModel;
import org.keycloak.models.KeycloakSession;
import org.keycloak.models.RealmModel;
import org.keycloak.storage.adapter.AbstractUserAdapterFederatedStorage;
import org.keycloak.storage.adapter.InMemoryUserAdapter;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Logger;

public class PostgreSQLUserAdapter extends AbstractUserAdapterFederatedStorage {
    private static final Logger logger = Logger.getLogger(PostgreSQLUserAdapter.class.getName());

    private final ResultSet resultSet;
    private String username;
    private String email;
    private String firstName;

    public PostgreSQLUserAdapter(KeycloakSession session, RealmModel realm,
                                 ComponentModel model, ResultSet resultSet) throws SQLException {
        super(session, realm, model);
        this.resultSet = resultSet;

        // Initialize user attributes from database result
        this.username = resultSet.getString("email");
        this.email = resultSet.getString("email");
        this.firstName = resultSet.getString("name");

        // Set custom attributes
        setSingleAttribute("phone", resultSet.getString("phoneNumber"));
        setSingleAttribute("address", resultSet.getString("address"));

        logger.info("Created user adapter for: " + resultSet.getString("email"));
    }

    @Override
    public String getUsername() {
        return username;
    }

    @Override
    public void setUsername(String username) {
        this.username = username;
    }

    @Override
    public String getFirstName() {
        return firstName;
    }

    @Override
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    @Override
    public String getEmail() {
        return email;
    }

    @Override
    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public boolean isEnabled() {
        return true; // Or implement your own logic
    }

    @Override
    public void setEnabled(boolean enabled) {

    }


}