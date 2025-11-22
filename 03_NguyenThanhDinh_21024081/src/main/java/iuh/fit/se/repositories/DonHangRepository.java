package iuh.fit.se.repositories;

import iuh.fit.se.entities.DonHang;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDate;
import java.util.List;

public interface DonHangRepository extends JpaRepository<DonHang, Integer> {

	// Tìm kiếm đơn hàng theo mã đơn hàng hoặc tên cửa hàng
	List<DonHang> findByMaDonHangContainingOrCuaHang_TenContaining(String maDonHang, String tenCuaHang);

	// Tìm tất cả đơn hàng có trạng thái = false (chưa xử lý)
	List<DonHang> findByTrangThaiFalse();

	// Tìm tất cả đơn hàng có trạng thái = true (đã xử lý)
	List<DonHang> findByTrangThaiTrue();

	// Tìm đơn hàng theo mã đơn hàng (chính xác)
	List<DonHang> findByMaDonHang(String maDonHang);

	// Tìm đơn hàng theo cửa hàng (chính xác)
	List<DonHang> findByCuaHang_Ten(String tenCuaHang);

	// Kiểm tra email đã đặt đơn hàng trong ngày
	boolean existsByEmailAndNgayDatHang(String email, LocalDate ngayDatHang);

	@Query("SELECT MAX(d.maDonHang) FROM DonHang d")
	String getMaxMaDonHang(); // Trả về chuỗi thay vì Integer

}
