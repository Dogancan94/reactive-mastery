package com.spring.architectural.reactive.mastery.reactive.assignment;

import com.spring.architectural.reactive.mastery.reactive.common.Util;
import reactor.core.publisher.Mono;

public class Main {

    public static void main(String[] args) {
        FileService fileService = new FileServiceImpl();
        String fileName = "C:\\SoftwareArchitect\\reactive-mastery\\src\\main\\resources\\sec02\\deneme.txt";

        // Reaktif zinciri oluşturalım
        Mono<Void> writer = fileService.write(fileName, "Merhaba, bu bir reaktif dosya yazma işlemidir.");
        writer.subscribe(Util.subscriber());

        Util.sleepSeconds(4);
    }

    public static void sequentialWrite(String fileName){
        FileService fileService = new FileServiceImpl();

        // Reaktif zinciri oluşturalım
        fileService.write(fileName, "Merhaba, bu bir reaktif dosya yazma işlemidir.")
                .then(fileService.read(fileName)) // Yazdıktan sonra oku
                .doOnNext(content -> System.out.println("Dosyadan okunan: " + content))
                .then(fileService.delete(fileName)) // Okuduktan sonra sil
                .doOnSuccess(v -> System.out.println("Dosya silindi ve işlemler bitti."))
                .doOnError(e -> System.err.println("Bir hata oluştu: " + e.getMessage()))
                .block(); // Main metodunun programı hemen kapatmaması için işlemin bitmesini bekle
    }

}
