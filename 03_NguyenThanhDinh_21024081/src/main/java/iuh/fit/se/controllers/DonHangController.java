package iuh.fit.se.controllers;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import iuh.fit.se.entities.DonHang;
import iuh.fit.se.service.DonHangService;

@Controller
@RequestMapping("/donhang")
public class DonHangController {

	@Autowired
	private DonHangService donHangService;

	// Display list of orders
	@GetMapping
	public String danhSachDonHang(Model model) {
		model.addAttribute("listDonHangs", donHangService.timKiemDonHang("", ""));
		return "donhang";
	}

	// Search orders by order code or customer name
	@GetMapping("/timkiem")
	public String timKiemDonHang(@RequestParam("searchTerm") String searchTerm, Model model) {
		List<DonHang> donHangs = donHangService.timKiemDonHang(searchTerm, searchTerm);
		model.addAttribute("listDonHangs", donHangs);
		model.addAttribute("searchTerm", searchTerm);
		return "donhang";
	}

	// Add new order page
	@GetMapping("/them")
	public String themDonHang(Model model) {
		model.addAttribute("donHang", new DonHang());
		return "them-donhang";
	}

	// Handle form submission to add new order
	@PostMapping
	public String luuDonHang(@Validated @ModelAttribute DonHang donHang, BindingResult result, Model model) {
		// Kiểm tra các điều kiện trên server trước khi lưu đơn hàng
		if (result.hasErrors()) {
			return "them-donhang"; // Nếu có lỗi trong form, quay lại trang thêm đơn hàng
		}

		// Kiểm tra email đã có đơn hàng trong ngày
		if (donHangService.isEmailAlreadyOrderedToday(donHang.getEmail(), donHang.getNgayDatHang())) {
			result.rejectValue("email", "error.donHang", "Email này đã đặt đơn hàng trong ngày hôm nay.");
			return "them-donhang"; // Nếu đã có đơn trong ngày, quay lại trang thêm đơn hàng với lỗi
		}

		// Tạo mã đơn hàng tự động
		String maDonHang = "DH" + String.format("DH%s", donHangService.generateNewMaDonHang());
		donHang.setMaDonHang(maDonHang);

		// Lưu đơn hàng vào cơ sở dữ liệu
		donHangService.save(donHang);
		return "redirect:/donhang"; // Redirect về danh sách đơn hàng sau khi lưu thành công
	}

	// Delete order
	@PostMapping("/xoa")
	public String xoaDonHang(@RequestParam("id") int id) {
		donHangService.xoaDonHang(id);
		return "redirect:/donhang";
	}
}
