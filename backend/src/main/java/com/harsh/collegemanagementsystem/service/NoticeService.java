package com.harsh.collegemanagementsystem.service;

import com.harsh.collegemanagementsystem.dto.NoticeItem;
import com.harsh.collegemanagementsystem.dto.NoticeResponse;
import com.harsh.collegemanagementsystem.model.Notice;
import com.harsh.collegemanagementsystem.repository.NoticeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class NoticeService {

    private final NoticeRepository noticeRepository;

    public NoticeResponse getNotices() {

        List<Notice> data = noticeRepository.findAll();

        List<NoticeItem> list = data.stream()
                .map(n -> new NoticeItem(n.getTitle(), n.getDescription(), n.getDate()))
                .toList();

        return new NoticeResponse(list);
    }
}
