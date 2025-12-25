package ma.xproce.creationtache.web;
import ma.xproce.creationtache.service.ITaskCreationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class TaskController {

    @Autowired
    private ITaskCreationService taskCreationService;

    @PostMapping("/tasks/create")
    public String createTask(@RequestParam("title") String title,
                             @RequestParam("username") String username) {

        taskCreationService.createTask(title, username);

        return "success";
    }
}


