package io.getarrays.contactapi.service;


import io.getarrays.contactapi.constant.Constant;
import io.getarrays.contactapi.domain.Contact;
import io.getarrays.contactapi.repo.ContactRepo;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.Optional;
import java.util.function.BiFunction;
import java.util.function.Function;

@Service
@Slf4j
@Transactional(rollbackOn = Exception.class)
//@RequiredArgsConstructor
public class ContactService {
    private static final Logger log = LoggerFactory.getLogger(ContactService.class);
    private final ContactRepo contactRepo;

    public ContactService(ContactRepo contactRepo) {
        this.contactRepo = contactRepo;
    }

    public Page<Contact>getAllContacts(int page, int size){
        return contactRepo.findAll(PageRequest.of(page, size, Sort.by("name")));
    }
    public Contact getContact(String id){
        return contactRepo.findById(id).orElseThrow(() -> new RuntimeException("Contact not found"));
    }
    public Contact createContact(Contact contact){
        return contactRepo.save(contact);
    }
//    public void deleteContact(Contact contact){
//        // Assignment
//    }
public void deleteContact(String id) {
    contactRepo.deleteById(id);
}
    public String uploadPhoto(String id, MultipartFile file){
        log.info("Saving picture for user ID: {}", id);
        Contact contact = getContact(id);
        String photoUrl = photoFunction.apply(id, file);
        contact.setPhotoUrl(photoUrl);
//        contactRepo.save(contact);
        contactRepo.saveAndFlush(contact);
        return photoUrl;
    }
    private final Function<String, String> fileExtension = filename -> Optional.of(filename).filter(name ->name.contains(".")).map(name ->"."+ name.substring(filename.lastIndexOf(".")+ 1)).orElse(".png");
    private final BiFunction<String, MultipartFile, String> photoFunction = (id, image)-> {
        String filename = id + fileExtension.apply(image.getOriginalFilename());
        try {
            Path fileStorageLocation = Paths.get("PHOTO_DIRECTORY").toAbsolutePath().normalize();
            if(!Files.exists(fileStorageLocation)){
                Files.createDirectories(fileStorageLocation);
            }
            Files.copy(image.getInputStream(), fileStorageLocation.resolve(filename), StandardCopyOption.REPLACE_EXISTING);
            return ServletUriComponentsBuilder.fromCurrentContextPath().path("/contacts/image/" + filename).toUriString();
        }catch (Exception exception){
            throw new RuntimeException("Unable to save image");
        }
    };
    public byte[] getPhoto(String filename) throws IOException {
        //Path filePath = Paths.get(Constant.PHOTO_DIRECTORY).toAbsolutePath().normalize().resolve(filename);
        Path filePath = Paths.get("PHOTO_DIRECTORY").toAbsolutePath().normalize().resolve(filename);
        System.out.println(">>> SUCHT HIER NACH: " + filePath.toAbsolutePath().toString());
        if(!Files.exists(filePath)) {
            throw new RuntimeException("Photo not found");
        }
        return Files.readAllBytes(filePath);
    }
}
