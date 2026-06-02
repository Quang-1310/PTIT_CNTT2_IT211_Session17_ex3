package ra.edu.ptit_cntt2_it211_session17_ex3.service;

import org.springframework.stereotype.Service;

@Service
public class TaskService {
    public Boolean isTaskOwner(Long taskId, String username){
        return true;
    }

    public String getTaskCreator(Long taskId){
        return "username";
    }

}
