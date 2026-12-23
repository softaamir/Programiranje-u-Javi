package edu.repository;

import com.mongodb.client.model.Updates;
import edu.model.User;

import java.util.Optional;

public class UserRepository extends BaseRepository<User> {
    private static final String COLLECTION_NAME = "users";

    public UserRepository() {
        super(COLLECTION_NAME, User.class);
        uniqueIndex("username");
    }

    public Optional<User> findByUsername(String username) {
        return findOneByField("username", username);
    }

    public boolean updatePasswordHash(String username, String newPasswordHash) {
        return findByUsername(username)
                .map(user -> update(user.getId(), Updates.set("passwordHash", newPasswordHash)))
                .orElse(false);
    }

    public boolean updateRoleAndStatus(String username, String role, boolean active) {
        return findByUsername(username)
                .map(user -> update(user.getId(), Updates.combine(
                        Updates.set("role", role), Updates.set("active", active))))
                .orElse(false);
    }
}
