package com.example.pcmarket.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Table(name = "commentary")
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
public class Commentary {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;
    @Column(name = "comment")
    private String comment;
    @Column(name = "user_id")
    private String userId;
    @Column(name = "product")
    private String productId;
    /*@JoinColumn(name = "product")
    @ManyToOne(fetch = FetchType.LAZY)
    private Product product;*/

    @Column(name = "visible")
    private Boolean visible =true;
    @CreationTimestamp
    @Column(name = "created_date")
    @Setter(AccessLevel.NONE)
    private LocalDateTime createdDate;
}
