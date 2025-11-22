package vn.edu.iuh.fit.dhktpm17a.qlthuoc.dao;

import jakarta.persistence.EntityManager;
import vn.edu.iuh.fit.dhktpm17a.qlthuoc.entities.LoaiThuoc;
import vn.edu.iuh.fit.dhktpm17a.qlthuoc.entities.Thuoc;
import vn.edu.iuh.fit.dhktpm17a.qlthuoc.impl.ThuocImpl;

import java.util.ArrayList;
import java.util.List;

public class QuanLyThuocDAO implements ThuocImpl {
    private EntityManager em;
    public QuanLyThuocDAO(EntityManager em) {
        this.em = em;
    }

    @Override
    public List<Thuoc> getAllThuoc() {
        try {
            String sql = "Select t from Thuoc t";
            return em.createQuery(sql).getResultList();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public void addThuoc(Thuoc thuoc) {
        try {
            em.getTransaction().begin();
            em.persist(thuoc);
            em.getTransaction().commit();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<Thuoc> getThuocByLoai(int maLoai) {
        try {
            LoaiThuoc loaiThuoc = em.find(LoaiThuoc.class, maLoai);
            if (loaiThuoc != null) {
                return loaiThuoc.getThuoc();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

}
