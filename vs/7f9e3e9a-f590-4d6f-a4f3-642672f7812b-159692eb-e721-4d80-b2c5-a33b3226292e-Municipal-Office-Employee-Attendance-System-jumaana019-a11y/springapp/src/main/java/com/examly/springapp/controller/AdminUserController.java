/*package com.examly.springapp.controller;

import org.springframework.web.bind.annotation.RestController;

@RestController
public class AdminUserController {
    
}*/
package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.AdminUser;
import com.examly.springapp.service.AdminUserService;

@RestController
//@RequestMapping("/admin-users")
@RequestMapping("/admin")
public class AdminUserController {
    // @GetMapping("/{id}")
    // public String getAdminById(@PathVariable int id){
    //     return "Admin " + id;
    // }
    @Autowired
    private AdminUserService adminUserService;

    @PostMapping("/create")
    public ResponseEntity<AdminUser>createAdmin(@RequestBody AdminUser admin){
        return ResponseEntity.ok(adminUserService.save(admin));
    }
    @GetMapping("/{id}")
    public ResponseEntity<AdminUser>getAdminById(@PathVariable Long id){
        return ResponseEntity.ok(adminUserService.getById(id));
    }
    @PutMapping("/{id}")
    public ResponseEntity<AdminUser>updateAdmin(
        @PathVariable Long id,
        @RequestBody AdminUser admin){
            return ResponseEntity.ok(adminUserService.update(id,admin));
        }
    @GetMapping
    public ResponseEntity<List<AdminUser>>getAllAdmins(){
        return ResponseEntity.ok(adminUserService.getAll());
    }

}