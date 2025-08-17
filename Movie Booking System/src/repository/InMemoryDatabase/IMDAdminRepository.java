package repository.InMemoryDatabase;

import model.Admin;
import repository.AdminRepository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class IMDAdminRepository implements AdminRepository {

    private static int idCounter=0;
    private Map<Integer,Admin> admins=new HashMap<>();
    public int generateId(){
        return ++idCounter;
    }

    @Override
    public void save(Admin admin) {
        admin.setId(generateId());
        admins.put(admin.getId(),admin);
    }

    @Override
    public Admin getAdminById(int id) {
        return admins.get(id);
    }

    @Override
    public List<Admin> getAll() {
        return new ArrayList<>(admins.values());
    }

    @Override
    public List<Admin> getAdminByLocation(String Location) {
        return admins.values().stream().filter(a->a.getLocation().equalsIgnoreCase(Location)).toList();
    }

    @Override
    public Admin getAdminByTheaterName(String theatreName) {
        return admins.values().stream().filter(a->a.getTheatreName().equalsIgnoreCase(theatreName)).findFirst().orElse(null);
    }
}
