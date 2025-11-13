package com.tracker.financetracker.controller;

import com.tracker.financetracker.domain.service.interfaces.ImageService;
import com.tracker.financetracker.security.userPrincipal.UserPrincipal;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/images")
@SecurityRequirement(name = "bearerAuth")
@RequiredArgsConstructor
public class ImageController {
    private final ImageService imageService;

    @RequestBody(content = @Content(mediaType = MediaType.MULTIPART_FORM_DATA_VALUE))
    @PostMapping(value = "/create", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @PreAuthorize("hasRole('ROLE_User')")
    public void createImage(@AuthenticationPrincipal UserPrincipal userPrincipal, MultipartFile image) throws IOException {
        imageService.saveImage(userPrincipal.getUserId(), image);
    }

    @GetMapping(value = "/find/user_avatar", produces = MediaType.MULTIPART_FORM_DATA_VALUE)
    @PreAuthorize("hasRole('ROLE_User')")
    public ResponseEntity<byte[]> getImage(@AuthenticationPrincipal UserPrincipal userPrincipal) {
        var image = imageService.getImage(userPrincipal.getUserId());
        if (image == null) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok()
                .contentType(MediaType.valueOf(image.getContentType()))
                .contentLength(image.getSize())
                .body(image.getBytes());
    }
}
