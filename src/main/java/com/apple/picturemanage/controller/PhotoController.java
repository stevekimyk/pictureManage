package com.apple.picturemanage.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/photo")
public class PhotoController {

    // 사진 목록 (갤러리)
    @GetMapping("/list")
    public String list() {
        return "photo/list";
    }

    // 사진 업로드
    @GetMapping("/upload")
    public String upload() {
        return "photo/upload";
    }

    // 앨범 목록
    @GetMapping("/album")
    public String album() {
        return "photo/album";
    }
}
