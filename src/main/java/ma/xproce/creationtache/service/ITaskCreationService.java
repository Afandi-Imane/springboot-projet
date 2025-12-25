package ma.xproce.creationtache.service;

import ma.xproce.creationtache.dao.entities.*;


public interface ITaskCreationService {

    public Tache createTask(String taskTitle, String username);
}