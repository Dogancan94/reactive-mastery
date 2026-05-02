package com.spring.architectural.reactive.mastery.reactive.assignment;

import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public class FileServiceImpl implements FileService {
    @Override
    public Mono<String> read(String filename) {
        return Mono.fromCallable(() -> Files.readString(Path.of(filename)))
                .subscribeOn(Schedulers.boundedElastic());
    }

    @Override
    public Mono<Void> write(String filename, String content) {
        return Mono.fromRunnable(() -> {
            try {
                Files.writeString(Path.of(filename), content,
                        StandardOpenOption.CREATE,
                        StandardOpenOption.TRUNCATE_EXISTING);
            } catch (IOException e) {
                throw new RuntimeException("Dosya yazma hatası: " + filename, e);
            }
        }).subscribeOn(Schedulers.boundedElastic()).then();
    }

    @Override
    public Mono<Void> delete(String filename) {
        return Mono.fromRunnable(() -> {
            try {
                Files.delete(Path.of(filename));
            } catch (IOException e) {
                throw new RuntimeException("Dosya silme hatası: " + filename, e);
            }
        }).subscribeOn(Schedulers.boundedElastic()).then();
    }
}
