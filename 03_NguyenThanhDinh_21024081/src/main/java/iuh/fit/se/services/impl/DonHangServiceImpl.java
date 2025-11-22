package iuh.fit.se.services.impl;

import iuh.fit.se.entities.DonHang;
import iuh.fit.se.entities.CuaHang;
import iuh.fit.se.repositories.DonHangRepository;
import iuh.fit.se.repositories.CuaHangRepository;
import iuh.fit.se.service.DonHangService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class DonHangServiceImpl implements DonHangService {

	@Autowired
	private DonHangRepository donHangRepository;

	@Autowired
	private CuaHangRepository cuaHangRepository;

	@Override
	public List<DonHang> timKiemDonHang(String maDonHang, String tenCuaHang) {
		return donHangRepository.findByMaDonHangContainingOrCuaHang_TenContaining(maDonHang, tenCuaHang);
	}

	@Override
	public DonHang save(DonHang donHang) {
		if (donHang.getCuaHang() != null && donHang.getCuaHang().getMaCuaHang() == 0) {
			cuaHangRepository.save(donHang.getCuaHang()); // Save CuaHang if it's not saved
		}
		return donHangRepository.save(donHang); // Save DonHang after saving CuaHang
	}

	@Override
	public void xoaDonHang(int id) {
		DonHang donHang = donHangRepository.findById(id).orElse(null);
		if (donHang != null && !donHang.getTrangThai()) { // trangThai = false (0)
			donHangRepository.delete(donHang);
		}
	}

	@Override
	public void saveCuaHang(CuaHang cuaHang) {
		cuaHangRepository.save(cuaHang); // Save or update CuaHang
	}

	@Override
	public boolean isEmailAlreadyOrderedToday(String email, LocalDate ngayDatHang) {
		return donHangRepository.existsByEmailAndNgayDatHang(email, ngayDatHang);
	}

	@Override
	public String generateNewMaDonHang() {
		// Lấy giá trị mã đơn hàng lớn nhất từ cơ sở dữ liệu
		String maxMaDonHang = donHangRepository.getMaxMaDonHang();

		// Kiểm tra nếu không có mã đơn hàng nào trong cơ sở dữ liệu
		if (maxMaDonHang == null) {
			return "DH001"; // Nếu chưa có đơn hàng nào, bắt đầu từ "DH001"
		}

		// Giả sử maxMaDonHang có dạng "DH005", bạn sẽ cần lấy phần số và tăng giá trị
		String prefix = "DH"; // Tiền tố
		try {
			int number = Integer.parseInt(maxMaDonHang.substring(2)); // Lấy phần số sau tiền tố
			number++; // Tăng số lên 1
			return prefix + String.format("%03d", number); // Trả về mã mới với 3 chữ số
		} catch (NumberFormatException e) {
			// Xử lý lỗi khi không thể chuyển phần số thành Integer
			System.out.println("Lỗi chuyển đổi phần số: " + e.getMessage());
			return null; // Hoặc trả về giá trị mặc định nếu cần
		}
	}

}
