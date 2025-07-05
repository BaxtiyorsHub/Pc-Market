package com.example.pcmarket.entity;

import com.example.pcmarket.enums.ProfileRole;
import com.example.pcmarket.enums.StatusProfile;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Table
@Entity
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class ProfileEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Setter(AccessLevel.NONE)
    private String id;

    @Column(name = "name")
    private String name;

    @Column(name = "phone_number")
    private String phone;

    @Column(name = "password")
    private String password;

    @Column(name = "region_id")
    private Short regionId;
    @JoinColumn(name = "region_id", insertable = false, updatable = false)
    @ManyToOne(fetch = FetchType.LAZY)
    private RegionEntity regionEntity;

    @Enumerated(EnumType.STRING)
    @Column(name = "role")
    private ProfileRole role = ProfileRole.USER;

    @Enumerated(EnumType.STRING)
    @Column(name = "status")
    private StatusProfile status = StatusProfile.NOT_ACTIVE;

    @JoinColumn(name = "region_id", insertable = false, updatable = false)
    @ManyToOne(fetch = FetchType.LAZY)
    private RegionEntity region;

    @Column(name = "visible")
    private boolean visible = true;

    @CreationTimestamp
    @Setter(AccessLevel.NONE)
    @Column(name = "created_date")
    private LocalDateTime createdDate;
}
