package com.example.cdnservice.koredn.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.Instant;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class FileMeta {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;


        private String filename;
        private long size;
        private String checksum;
        private Instant uploadedAt;

}
