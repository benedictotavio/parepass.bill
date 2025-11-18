package br.com.parepass.bill.repository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import software.amazon.awssdk.enhanced.dynamodb.*;
import java.util.Optional;

import br.com.parepass.bill.entities.User;

@ApplicationScoped
public class UserRepository {

    private final DynamoDbTable<User> table;

    @Inject
    public UserRepository(DynamoDbEnhancedClient enhancedClient) {
        this.table = enhancedClient.table("users", TableSchema.fromBean(User.class));
    }

    public User save(User user) {
        table.putItem(user);
        return user;
    }

    public Optional<User> findByEmail(String email) {
        User found = table.getItem(r -> 
            r.key(k -> k.partitionValue(email))
        );
        return Optional.ofNullable(found);
    }

    public void delete(String email) {
        table.deleteItem(r -> r.key(k -> k.partitionValue(email)));
    }
}
