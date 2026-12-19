
package org.example.nammafixai.Controller;

import org.example.nammafixai.Entity.ComplaintImage;
import org.example.nammafixai.Service.ComplaintImageService;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

@RestController
@RequestMapping("/api/complaint-images")
@CrossOrigin(origins = "*")
public class ComplaintImageController {

    private final ComplaintImageService imageService;

    private final Path uploadDirectory =
            Paths.get("uploads/complaints").toAbsolutePath().normalize();

    public ComplaintImageController(ComplaintImageService imageService) {
        this.imageService = imageService;
    }

    // UPLOAD PHOTOS
    @PostMapping("/upload/{complaintId}")
    public ResponseEntity<?> uploadImages(
            @PathVariable Long complaintId,
            @RequestParam("files") MultipartFile[] files) {

        try {
            return ResponseEntity.ok(
                    imageService.uploadImages(complaintId, files)
            );
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // GET COMPLAINT PHOTOS
    @GetMapping("/{complaintId}")
    public ResponseEntity<List<ComplaintImage>> getImages(
            @PathVariable Long complaintId) {

        return ResponseEntity.ok(
                imageService.getComplaintImages(complaintId)
        );
    }

    // VIEW UPLOADED PHOTO
    @GetMapping("/view/{fileName:.+}")
    public ResponseEntity<Resource> viewImage(
            @PathVariable String fileName) {

        try {
            Path filePath = uploadDirectory
                    .resolve(fileName)
                    .normalize();

            if (!filePath.startsWith(uploadDirectory)) {
                return ResponseEntity.badRequest().build();
            }

            Resource resource =
                    new UrlResource(filePath.toUri());

            if (!resource.exists() || !resource.isReadable()) {
                return ResponseEntity.notFound().build();
            }

            String contentType = Files.probeContentType(filePath);

            MediaType mediaType = contentType == null
                    ? MediaType.APPLICATION_OCTET_STREAM
                    : MediaType.parseMediaType(contentType);

            return ResponseEntity.ok()
                    .contentType(mediaType)
                    .body(resource);

        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }
}
