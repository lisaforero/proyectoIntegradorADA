package co.eci.ieti.ada.repository;

import co.eci.ieti.ada.model.User;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface UserRepository extends MongoRepository<User, String> {
}
