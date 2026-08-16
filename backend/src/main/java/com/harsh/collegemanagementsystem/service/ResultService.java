package com.harsh.collegemanagementsystem.service;

import com.harsh.collegemanagementsystem.dto.ResultItem;
import com.harsh.collegemanagementsystem.dto.ResultResponse;
import com.harsh.collegemanagementsystem.model.Result;
import com.harsh.collegemanagementsystem.repository.ResultRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ResultService {

    public ResultResponse getResult() {
        List<ResultItem> list = List.of(
                new ResultItem("Math", 45, 100),
                new ResultItem("Physics", 65, 100),
                new ResultItem("Java", 30, 100)
        );

        return new ResultResponse(list);
    }
    @Autowired
    private ResultRepository resultRepository;

    public ResultResponse getResult(String rid) {

        List<Result> data = resultRepository.findByRegistrationId(rid);

        List<ResultItem> list = data.stream()
                .map(r -> new ResultItem(r.getSubject(), r.getMarks(), r.getMaxMarks()))
                .toList();

        return new ResultResponse(list);
    }
}
