package com.harsh.collegemanagementsystem.repository;

import com.harsh.collegemanagementsystem.model.Notice;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NoticeRepository extends JpaRepository<Notice, Long> {
}