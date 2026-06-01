package com.example.demo.Service;


import com.example.demo.Model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    private UserRepo userRepo;

    @Autowired
    public void setUserRepo(UserRepo userRepo) {
        this.userRepo = userRepo;
    }

    public User getUserInfo(Long userId){
        try{
            System.out.println("userId = " + userId);
            return userRepo.findByUserId(userId);

        }
        catch (Exception e) {
            System.out.println(e.getMessage());
            throw e;
        }
    }

    public User saveUser(User user){
        try {
            return userRepo.save(user);
        } catch (Exception e) {
            return null;
        }
    }


    public User deleteUserById(Long userId){
        try{
            User user = userRepo.findById(userId).get();
            userRepo.delete(user);
            return user;
        } catch (Exception e) {
            return null;
        }
    }

    public User updateUser(User user){
        try{
            return userRepo.save(user);
        }
        catch (Exception e){
            return null;
        }
    }
}
