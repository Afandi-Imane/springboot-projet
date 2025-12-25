package ma.xproce.creationtache.dao.repositories;
import org.springframework.data.jpa.repository.JpaRepository;
import ma.xproce.creationtache.dao.entities.User;

public interface UserRepository extends JpaRepository<User,Integer>{
    User findByUsername(String username);
}
