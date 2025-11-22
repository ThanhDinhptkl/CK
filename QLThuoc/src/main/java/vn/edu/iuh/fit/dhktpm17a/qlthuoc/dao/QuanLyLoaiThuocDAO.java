package vn.edu.iuh.fit.dhktpm17a.qlthuoc.dao;

import jakarta.persistence.EntityManager;
import vn.edu.iuh.fit.dhktpm17a.qlthuoc.entities.LoaiThuoc;
import vn.edu.iuh.fit.dhktpm17a.qlthuoc.impl.LoaiThuocImpl;

import java.util.List;

public class QuanLyLoaiThuocDAO implements LoaiThuocImpl {
    private EntityManager em;
    public QuanLyLoaiThuocDAO(EntityManager em) {
        this.em = em;
    }
    @Override
    public List<LoaiThuoc> getAllLoaiThuoc() {
        try {
            String sql = "Select l from LoaiThuoc l";
            return em.createQuery(sql).getResultList();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
}
