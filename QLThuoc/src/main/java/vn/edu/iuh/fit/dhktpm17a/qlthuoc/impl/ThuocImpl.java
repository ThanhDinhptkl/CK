package vn.edu.iuh.fit.dhktpm17a.qlthuoc.impl;

import vn.edu.iuh.fit.dhktpm17a.qlthuoc.entities.Thuoc;

import java.util.List;

public interface ThuocImpl {
    public List<Thuoc> getAllThuoc();
    public void addThuoc(Thuoc thuoc);
    public List<Thuoc> getThuocByLoai(int maLoai);
}
