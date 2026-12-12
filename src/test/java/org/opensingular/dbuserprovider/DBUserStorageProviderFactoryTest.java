package org.opensingular.dbuserprovider;

import org.junit.jupiter.api.Test;
import org.keycloak.provider.ProviderConfigProperty;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class DBUserStorageProviderFactoryTest {

    private final DBUserStorageProviderFactory factory = new DBUserStorageProviderFactory();

    @Test
    void declaresTheConnectionPasswordAsASecret() {
        assertTrue(configProperty("password").isSecret());
    }

    @Test
    void keepsTheConnectionPasswordAPasswordField() {
        assertEquals(ProviderConfigProperty.PASSWORD, configProperty("password").getType());
    }

    @Test
    void doesNotDeclareTheConnectionUserOrUrlAsSecrets() {
        assertFalse(configProperty("user").isSecret());
        assertFalse(configProperty("url").isSecret());
    }

    @Test
    void declaresNoSecretOtherThanTheConnectionPassword() {
        List<String> secrets = factory.getConfigProperties().stream()
                .filter(ProviderConfigProperty::isSecret)
                .map(ProviderConfigProperty::getName)
                .toList();

        assertEquals(List.of("password"), secrets);
    }

    private ProviderConfigProperty configProperty(String name) {
        return factory.getConfigProperties().stream()
                .filter(property -> property.getName().equals(name))
                .findFirst()
                .orElseThrow();
    }
}
