
package org.example.nammafixai.Service;

import org.example.nammafixai.Entity.ComplaintImage;
import org.example.nammafixai.Respositary.ComplaintImageRepository;
import org.example.nammafixai.Respositary.ComplaintRespositary;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class ComplaintImageService {

    private final ComplaintImageRepository imageRepository;
    private final ComplaintRespositary complaintRepository;

    private final String uploadDir = "uploads/complaints/";

    public ComplaintImageService(
            ComplaintImageRepository imageRepository,
            ComplaintRespositary complaintRepository) {

        this.imageRepository = imageRepository;
        this.complaintRepository = complaintRepository;
    }

    public List<ComplaintImage> uploadImages(
            Long complaintId,
            MultipartFile[] files) throws IOException {

        if (!complaintRepository.existsById(complaintId)) {
            throw new RuntimeException("Complaint not found");
        }

        Path directory = Paths.get(uploadDir);
        Files.createDirectories(directory);

        List<ComplaintImage> savedImages = new ArrayList<>();

        for (MultipartFile file : files) {

            if (file.isEmpty()) {
                continue;
            }

            String contentType = file.getContentType();

            if (contentType == null ||
                    !contentType.startsWith("image/")) {
                throw new RuntimeException("Only image files are allowed");
            }

            if (file.getSize() > 5 * 1024 * 1024) {
                throw new RuntimeException("Each image must be below 5 MB");
            }

            String originalName = file.getOriginalFilename() == null
                    ? "image"
                    : Paths.get(file.getOriginalFilename())
                    .getFileName().toString();

            String extension = originalName.contains(".")
                    ? originalName.substring(originalName.lastIndexOf("."))
                    : ".jpg";

            String fileName = UUID.randomUUID() + extension;

            Path filePath = directory.resolve(fileName);
            Files.copy(file.getInputStream(), filePath);

            ComplaintImage image = new ComplaintImage();

            image.setComplaintId(complaintId);
            image.setImageUrl("/uploads/complaints/" + fileName);
            image.setImageType(
                    ComplaintImage.ImageType.CITIZEN_EVIDENCE
            );

            savedImages.add(imageRepository.save(image));
        }

        return savedImages;
    }

    public List<ComplaintImage> getComplaintImages(Long complaintId) {
        return imageRepository.findByComplaintId(complaintId);
    }
}

