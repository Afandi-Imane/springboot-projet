package ma.xproce.creationtache.service;
import ma.xproce.creationtache.dao.repositories.TacheRepository;
import ma.xproce.creationtache.dao.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import ma.xproce.creationtache.dao.entities.*;
import org.springframework.stereotype.Service;

@Service
public class TaskCreationServiceImpl implements ITaskCreationService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private TacheRepository tacheRepository;

    @Override
    public Tache createTask(String taskTitle, String username) {

        User user = userRepository.findByUsername(username);

        if (user == null) {
            return null;
        }

        Tache task = new Tache();
        task.setTitre(taskTitle);
        task.setUser(user);

        return tacheRepository.save(task);
    }
}

