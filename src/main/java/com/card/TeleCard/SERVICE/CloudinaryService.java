package com.card.TeleCard.SERVICE;

import java.io.IOException;
import java.util.Map;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;

@Service
public class CloudinaryService {

	private final Cloudinary cloudinary;

	public CloudinaryService(Cloudinary cloudinary) {

		this.cloudinary = cloudinary;
	}

	// =====================================================
	// UPLOAD PAYMENT SCREENSHOT (PRIVATE/AUTHENTICATED)
	// =====================================================

	public String uploadPaymentScreenshot(MultipartFile file) {

		if (file == null || file.isEmpty()) {

			throw new IllegalArgumentException("Payment screenshot is required");
		}

		String contentType = file.getContentType();

		if (contentType == null
				|| (!contentType.equals("image/jpeg")
				&& !contentType.equals("image/png")
				&& !contentType.equals("image/webp"))) {

			throw new IllegalArgumentException("Only JPG, PNG and WEBP images are allowed");
		}

		if (file.getSize() > 5 * 1024 * 1024) {

			throw new IllegalArgumentException("Payment screenshot must be less than 5 MB");
		}

		try {

			Map<String, Object> result = cloudinary.uploader().upload(
					file.getBytes(),
					ObjectUtils.asMap(
							"folder", "telecard/payment-screenshots",
							"resource_type", "image",
							"type", "authenticated",
							"use_filename", false,
							"unique_filename", true,
							"overwrite", false
					)
			);

			// We store the public_id, not the URL - authenticated assets need
			// a freshly signed URL generated per view (see getSignedViewUrl).
			return result.get("public_id").toString();

		} catch (IOException e) {

			throw new RuntimeException("Failed to upload payment screenshot", e);
		}
	}

	// =====================================================
	// GENERATE SHORT-LIVED SIGNED URL FOR ADMIN VIEWING
	// =====================================================

	public String getSignedViewUrl(String publicId) {

		if (publicId == null || publicId.isBlank()) {

			return null;
		}

		return cloudinary.url()
				.type("authenticated")
				.signed(true)
				.resourceType("image")
				.generate(publicId);
	}
}
