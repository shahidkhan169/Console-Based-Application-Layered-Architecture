package repository;


import model.Admin;

import java.util.List;

public interface AdminRepository {
    void save(Admin admin);
    Admin getAdminById(int id);
    List<Admin> getAll();
    List<Admin> getAdminByLocation(String Location);
    Admin getAdminByTheaterName(String theatreName);
}
