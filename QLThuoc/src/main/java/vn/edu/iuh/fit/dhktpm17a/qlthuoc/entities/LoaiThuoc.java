package vn.edu.iuh.fit.dhktpm17a.qlthuoc.entities;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter

@Entity
@Table(name = "LoaiThuoc")
public class LoaiThuoc {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "MaLoai")
    private int maLoai;
    @Column(name = "TenLoai")
    private String tenLoai;
    @OneToMany(mappedBy = "loaiThuoc")
    List<Thuoc> thuoc;

    @Override
    public String toString() {
        return "LoaiThuoc{" +
                "maLoai=" + maLoai +
                ", tenLoai='" + tenLoai + '\'' +
                ", thuoc=" + thuoc +
                '}';
    }
}
