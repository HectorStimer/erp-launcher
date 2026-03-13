package com.teorema.launcher.service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.stream.Collectors;

public class LauncherService {

    private final Path binPath;

    public LauncherService() {
        this.binPath = Paths.get("teorema", "bin");
    }

    public List<String> getInstalledModules() throws IOException {
        return Files.list(binPath)
                .filter(p -> p.toString().endsWith(".exe"))
                .map(p -> p.getFileName().toString().replace(".exe", ""))
                .collect(Collectors.toList());
    }

    public String getLocalVersion() {
        Path versionFile = binPath.resolve("version.txt");
        try {
            return Files.readString(versionFile).trim();
        } catch (IOException e) {
            return "0.0.0";
        }
    }

    public void saveVersion(String version) throws IOException {
        Files.createDirectories(binPath);
        Files.writeString(binPath.resolve("version.txt"), version);
    }

    public Path getModulePath(String fileName) {
        return binPath.resolve(fileName);
    }

    public void openModule(String fileName) throws IOException {
        Path modulePath = binPath.resolve(fileName);
        new ProcessBuilder(modulePath.toAbsolutePath().toString())
                .start();
    }
}