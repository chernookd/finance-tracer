package com.tracker.financetracker.service;

import com.tracker.financetracker.domain.entity.ImageEntity;
import com.tracker.financetracker.domain.entity.UserEntity;
import com.tracker.financetracker.domain.repository.ImageRepository;
import com.tracker.financetracker.domain.repository.UserRepository;
import com.tracker.financetracker.domain.service.impl.ImageServiceImpl;
import com.tracker.financetracker.exceptions.NotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ImageServiceImplTest {

    @Mock
    private ImageRepository imageRepository;

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private ImageServiceImpl imageService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void getImage_ShouldReturnImageEntity() {
        var imageEntity = new ImageEntity();
        var userEntity = new UserEntity();
        userEntity.setImageEntity(imageEntity);

        when(userRepository.findById(1L)).thenReturn(Optional.of(userEntity));

        var result = imageService.getImage(1L);

        assertEquals(imageEntity, result);
    }

    @Test
    void getImage_ShouldThrowException_WhenUserNotFound() {
        when(userRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(NotFoundException.class, () -> imageService.getImage(1L));
    }

    @Test
    void saveImage_ShouldSaveImageEntity() throws IOException {
        var multipartFile = mock(MultipartFile.class);
        when(multipartFile.getBytes()).thenReturn(new byte[]{1, 2, 3});
        when(multipartFile.getSize()).thenReturn(12345L);
        when(multipartFile.getContentType()).thenReturn("image/png");

        var userEntity = new UserEntity();
        when(userRepository.findById(1L)).thenReturn(Optional.of(userEntity));

        imageService.saveImage(1L, multipartFile);

        var captor = ArgumentCaptor.forClass(ImageEntity.class);
        verify(imageRepository).save(captor.capture());

        var savedImageEntity = captor.getValue();
        assertEquals(12345L, savedImageEntity.getSize());
        assertEquals("image/png", savedImageEntity.getContentType());
        assertArrayEquals(new byte[]{1, 2, 3}, savedImageEntity.getBytes());
        assertEquals(userEntity, savedImageEntity.getUserEntity());
    }
}
