package com.example.lethingocanh_ph58880_gd2.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Table(name = "phong")
public class Phong {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Id")
    private Integer id;
    @Column(name = "ten_phong")
    private String tenPhong;
    @Column(name = "gia_moi_dem")
    private Integer giaMoiDem;
    @Column(name = "con_trong")
    private Boolean conTrong;
    @Column(name = "ngay_cap_nhat")
    private String ngayCapNhat;
    @ManyToOne
    @JoinColumn(name = "loai_phong_id", referencedColumnName = "id")
    private LoaiPhong loaiPhong;
    /**CREATE TABLE phong (
     id INT IDENTITY(1,1) PRIMARY KEY,
     ten_phong NVARCHAR(50),
     gia_moi_dem INT,
     con_trong BIT,
     ngay_cap_nhat DATE,
     loai_phong_id INT FOREIGN KEY REFERENCES loai_phong(id)
     );
     GO*/

}
