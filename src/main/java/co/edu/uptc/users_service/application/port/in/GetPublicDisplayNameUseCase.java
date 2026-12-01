package co.edu.uptc.users_service.application.port.in;

import java.util.Optional;

public interface GetPublicDisplayNameUseCase {
    Optional<String> findExistingDisplayName(String externalId);
}
