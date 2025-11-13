package com.tracker.financetracker.domain.service.impl;

import com.tracker.financetracker.domain.entity.ImageEntity;
import com.tracker.financetracker.domain.repository.ImageRepository;
import com.tracker.financetracker.domain.repository.UserRepository;
import com.tracker.financetracker.domain.service.interfaces.ImageService;
import com.tracker.financetracker.exceptions.NotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Service
@RequiredArgsConstructor
public class ImageServiceImpl implements ImageService {
    private final ImageRepository imageRepository;
    private final UserRepository userRepository;

    @Override
    public ImageEntity getImage(Long userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new NotFoundException("No image for this user"))
                .getImageEntity();
    }

    @Override
    @Transactional
    public void saveImage(Long userId, MultipartFile image) throws IOException {
        var user = userRepository.findById(userId);
        if (user.isEmpty()) {
            throw new NotFoundException("No user");
        }
        var imageEntity = user.get().getImageEntity();

        if (imageEntity != null) {
            user.get().setImageEntity(null);
            imageRepository.delete(imageEntity);
        }

        imageRepository.save(toImageEntity(userId, image));
    }

    private ImageEntity toImageEntity(Long userId, MultipartFile multipartFile) throws IOException {
        ImageEntity imageEntity = new ImageEntity();
        imageEntity.setBytes(multipartFile.getBytes());
        imageEntity.setSize(multipartFile.getSize());
        imageEntity.setContentType(multipartFile.getContentType());
        imageEntity.setUserEntity(userRepository.findById(userId).get());
        return imageEntity;
    }
}
