package vn.edu.iuh.fit.dhktpm17a.qlthuoc.until;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import vn.edu.iuh.fit.dhktpm17a.qlthuoc.dao.QuanLyLoaiThuocDAO;
import vn.edu.iuh.fit.dhktpm17a.qlthuoc.dao.QuanLyThuocDAO;
import vn.edu.iuh.fit.dhktpm17a.qlthuoc.entities.Thuoc;

public class Main {
    private EntityManagerFactory emf;
    private EntityManager em;
    private QuanLyThuocDAO quanLyThuocDAO;
    private QuanLyLoaiThuocDAO quanLyLoaiThuocDAO;

    public Main() {
        emf = Persistence.createEntityManagerFactory("jpa-mariadb");
        em = emf.createEntityManager();
        quanLyThuocDAO = new QuanLyThuocDAO(em);
        quanLyLoaiThuocDAO = new QuanLyLoaiThuocDAO(em);
    }

    public void close() {
        em.close();
        emf.close();
    }

    public static void main(String[] args) {
        Main main = new Main();

        // In danh sách thuốc và loại thuốc
        main.quanLyThuocDAO.getAllThuoc().forEach(System.out::println);
        main.quanLyLoaiThuocDAO.getAllLoaiThuoc().forEach(System.out::println);

        // Thêm thuốc mới
        main.quanLyThuocDAO.addThuoc(new Thuoc(1, "Thuốc A", 10000.0, 2024,
                main.quanLyLoaiThuocDAO.getAllLoaiThuoc().get(0)));

        // In danh sách thuốc theo loại
        main.quanLyThuocDAO.getThuocByLoai(1).forEach(System.out::println);

        main.close();
    }
}
