package iuh.fit.se.entities;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "CuaHang")
public class CuaHang {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "MACUAHANG")
	private int maCuaHang;
	@Column(name = "TEN")
	private String ten;
	@OneToMany(mappedBy = "cuaHang", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	private List<DonHang> donHangs;

	public int getMaCuaHang() {
		return maCuaHang;
	}

	public void setMaCuaHang(int maCuaHang) {
		this.maCuaHang = maCuaHang;
	}

	public String getTen() {
		return ten;
	}

	public void setTen(String ten) {
		this.ten = ten;
	}

	public List<DonHang> getDonHangs() {
		return donHangs;
	}

	public void setDonHangs(List<DonHang> donHangs) {
		this.donHangs = donHangs;
	}

	public CuaHang(int maCuaHang, String ten, List<DonHang> donHangs) {
		super();
		this.maCuaHang = maCuaHang;
		this.ten = ten;
		this.donHangs = donHangs;
	}

	public CuaHang() {
		super();
	}

	@Override
	public String toString() {
		return "CuaHang [maCuaHang=" + maCuaHang + ", ten=" + ten + ", donHangs=" + donHangs + "]";
	}

}
