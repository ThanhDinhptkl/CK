package iuh.fit.se.entities;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "DonHang")
public class DonHang {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ID")
	private int id;

	@Column(name = "MADONHANG", nullable = false)
	private String maDonHang;

	@Column(name = "TENKHACHHANG", nullable = false)
	private String tenKhachHang;

	@Column(name = "EMAIL")
	private String email;

	@Column(name = "NGAYDATHANG", nullable = false)
	private LocalDate ngayDatHang;

	@Column(name = "TENSP", nullable = false)
	private String tenSP;

	@Column(name = "TRANGTHAI", nullable = false)
	private Boolean trangThai;

	@ManyToOne
	@JoinColumn(name = "MACUAHANG")
	private CuaHang cuaHang;

	public DonHang(int id, String maDonHang, String tenKhachHang, String email, LocalDate ngayDatHang, String tenSP,
			Boolean trangThai, CuaHang cuaHang) {
		super();
		this.id = id;
		this.maDonHang = maDonHang;
		this.tenKhachHang = tenKhachHang;
		this.email = email;
		this.ngayDatHang = ngayDatHang;
		this.tenSP = tenSP;
		this.trangThai = trangThai;
		this.cuaHang = cuaHang;
	}

	public DonHang() {
		super();
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getMaDonHang() {
		return maDonHang;
	}

	public void setMaDonHang(String maDonHang) {
		this.maDonHang = maDonHang;
	}

	public String getTenKhachHang() {
		return tenKhachHang;
	}

	public void setTenKhachHang(String tenKhachHang) {
		this.tenKhachHang = tenKhachHang;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public LocalDate getNgayDatHang() {
		return ngayDatHang;
	}

	public void setNgayDatHang(LocalDate ngayDatHang) {
		this.ngayDatHang = ngayDatHang;
	}

	public String getTenSP() {
		return tenSP;
	}

	public void setTenSP(String tenSP) {
		this.tenSP = tenSP;
	}

	public Boolean getTrangThai() {
		return trangThai;
	}

	public void setTrangThai(Boolean trangThai) {
		this.trangThai = trangThai;
	}

	public CuaHang getCuaHang() {
		return cuaHang;
	}

	public void setCuaHang(CuaHang cuaHang) {
		this.cuaHang = cuaHang;
	}

	@Override
	public String toString() {
		return "DonHang [id=" + id + ", maDonHang=" + maDonHang + ", tenKhachHang=" + tenKhachHang + ", email=" + email
				+ ", ngayDatHang=" + ngayDatHang + ", tenSP=" + tenSP + ", trangThai=" + trangThai + ", cuaHang="
				+ cuaHang + "]";
	}

}
