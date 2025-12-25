package ma.xproce.creationtache.dao.repositories;
import org.springframework.data.jpa.repository.JpaRepository;
import ma.xproce.creationtache.dao.entities.Tache;

public interface TacheRepository extends JpaRepository<Tache,Integer>{
}
