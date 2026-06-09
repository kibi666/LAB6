package com.example.entity;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

@Entity
@Table(name = "Favorites")
public class Favorite {
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Id") // Tên cột ID trong SQL của bạn
    private Long id;

    @ManyToOne 
    @JoinColumn(name = "UserId") // Nhớ đổi chữ "UserId" này thành đúng tên cột trong bảng Favorites của bạn
    private User user;

    @ManyToOne 
    @JoinColumn(name = "VideoId") // Nhớ đổi chữ "VideoId" này thành đúng tên cột trong bảng Favorites của bạn
    private Video video;

    @Column(name = "LikeDate") // Nhớ đổi chữ "LikeDate" này thành đúng tên cột ngày thích của bạn
    @Temporal(TemporalType.DATE)
    private Date likeDate = new Date();

    // ... Giữ nguyên các hàm Getter và Setter ở bên dưới ...
}
