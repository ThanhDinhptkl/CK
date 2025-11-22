package iuh.fit.se.service;

import iuh.fit.se.entities.DonHang;
import iuh.fit.se.entities.CuaHang;

import java.time.LocalDate;
import java.util.List;

public interface DonHangService {

	// Tìm kiếm đơn hàng theo mã đơn hàng hoặc tên cửa hàng
	List<DonHang> timKiemDonHang(String maDonHang, String tenCuaHang);

	// Lưu hoặc cập nhật đơn hàng
	DonHang save(DonHang donHang);

	// Lưu cửa hàng
	void saveCuaHang(CuaHang cuaHang);

	// Xóa đơn hàng
	void xoaDonHang(int id);

	// Kiểm tra email đã có đơn hàng trong ngày
	boolean isEmailAlreadyOrderedToday(String email, LocalDate ngayDatHang);

	// Sinh mã đơn hàng tự động
	String generateNewMaDonHang();
}
