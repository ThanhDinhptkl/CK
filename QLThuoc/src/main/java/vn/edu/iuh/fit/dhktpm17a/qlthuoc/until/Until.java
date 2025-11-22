package vn.edu.iuh.fit.dhktpm17a.qlthuoc.until;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class Until {
    private EntityManagerFactory emf;
    private EntityManager em;
    public Until() {
        emf = Persistence.createEntityManagerFactory("jpa-mariadb");
        em = emf.createEntityManager();
    }

    public EntityManager getEntityManager() {
        return em;
    }
    public static void main(String[] args) {
        // Tạo một đối tượng Until để khởi tạo EntityManager
        Until until = new Until();

        // Lấy EntityManager từ Until
        EntityManager em = until.getEntityManager();

        // Kiểm tra xem EntityManager có được khởi tạo thành công không
        if (em != null) {
            System.out.println("EntityManager đã được khởi tạo thành công!");
        } else {
            System.out.println("EntityManager chưa được khởi tạo!");
        }

        // Đóng EntityManager và EntityManagerFactory
        until.close();
        System.out.println("EntityManager đã được đóng.");
    }

    public void close() {
        em.close();
        emf.close();
    }

}
