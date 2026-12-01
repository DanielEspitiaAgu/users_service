package co.edu.uptc.users_service.application.port.out;

import co.edu.uptc.users_service.domain.model.PlayerProfile;
import co.edu.uptc.users_service.domain.model.ProfileUpdate;

import java.util.Optional;

public interface ProfileStore {
    PlayerProfile getOrCreate(String externalId);
    default Optional<PlayerProfile> findExisting(String externalId) { return Optional.empty(); }
    PlayerProfile update(String externalId, ProfileUpdate update);
    PlayerProfile updateLanguage(String externalId, String language);
    PlayerProfile updateTutorial(String externalId, boolean completed);
}
