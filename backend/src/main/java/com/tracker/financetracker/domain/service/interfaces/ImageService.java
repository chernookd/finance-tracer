package com.tracker.financetracker.domain.service.interfaces;

import com.tracker.financetracker.domain.entity.ImageEntity;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

public interface ImageService {
    ImageEntity getImage(Long userId);

    void saveImage(Long userId, MultipartFile image) throws IOException;
}
