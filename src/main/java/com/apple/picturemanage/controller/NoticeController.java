package com.apple.picturemanage.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/notice")
public class NoticeController {

    // 공지사항 목록
    @GetMapping("/list")
    public String list() {
        return "notice/list";
    }

    // 공지사항 작성
    @GetMapping("/write")
    public String write() {
        return "notice/write";
    }
}
