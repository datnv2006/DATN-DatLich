package org.example.datlich.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "HoaDon")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class HoaDon {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_hoa_don")
    private Integer id;

    @Column(name = "ma_hoa_don")
    private String maHoaDon;

    @Column(name = "ma_giao_dich")
    private String maGiaoDich;

    @Column(name = "trang_thai_hoa_don")
    private Integer trangThaiHoaDon;

    @Column(name = "sdt_khach_hang")
    private String sdtKhachHang;

    @Column(name = "tien_truoc_giam")
    private Double tienTruocGiam;

    @Column(name = "tien_coc")
    private Double tienCoc;

    @Column(name = "tien_giam_gia")
    private Double tienGiamGia;

    @Column(name = "tong_tien")
    private Double tongTien;

    @Column(name = "thoi_gian_xuat")
    private LocalDateTime thoiGianXuat;

    @Column(name = "trang_thai_thanh_toan")
    private Integer trangThaiThanhToan;

    @Column(name = "phuong_thuc_thanh_toan")
    private Integer phuongThucThanhToan;
}
