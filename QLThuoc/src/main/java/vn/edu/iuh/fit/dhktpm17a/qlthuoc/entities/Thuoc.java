package vn.edu.iuh.fit.dhktpm17a.qlthuoc.entities;

import jakarta.persistence.*;
import lombok.*;
import org.checkerframework.checker.units.qual.C;

import java.util.Date;
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter

@Entity
@Table(name = "Thuoc")
public class Thuoc {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "MaThuoc")
    private int maThuoc;
    @Column(name = "TenThuoc")
    private String tenThuoc;
    @Column(name = "Gia")
    private Double gia;
    @Column(name = "NamSX")
    private int namSX;
    @ManyToOne
    @JoinColumn(name = "MaLoai")
    private LoaiThuoc loaiThuoc;

    @Override
    public String toString() {
        return "Thuoc{" +
                "maThuoc=" + maThuoc +
                ", tenThuoc='" + tenThuoc + '\'' +
                ", gia=" + gia +
                ", namSX=" + namSX +
                ", loaiThuoc=" + loaiThuoc.getMaLoai() +
                '}';
    }
}
