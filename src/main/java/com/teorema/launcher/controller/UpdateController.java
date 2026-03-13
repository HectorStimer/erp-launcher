package com.teorema.launcher.controller;

import com.teorema.launcher.model.CheckResponse;
import com.teorema.launcher.model.ModuleInfo;
import com.teorema.launcher.service.ApiService;
import com.teorema.launcher.service.LauncherService;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.control.TextArea;

import java.io.FileOutputStream;
import java.nio.file.Path;
import java.util.List;

public class UpdateController {

    @FXML private Label labelCurrentVersion;
    @FXML private Label labelLatestVersion;
    @FXML private Label labelReleaseNotes;
    @FXML private Label labelProgress;
    @FXML private ProgressBar progressBar;
    @FXML private TextArea logArea;

    private final ApiService apiService = new ApiService("http://localhost:8080");
    private final LauncherService launcherService = new LauncherService();

    @FXML
    public void initialize() {
        new Thread(this::runUpdate).start();
    }

    private void runUpdate() {
        try {
            log("Lendo módulos instalados...");
            List<String> modules = launcherService.getInstalledModules();
            String localVersion = launcherService.getLocalVersion();

            log("Versão local: " + localVersion);
            log("Módulos encontrados: " + modules);

            updateUI(() -> {
                labelCurrentVersion.setText("Versão atual: " + localVersion);
            });

            log("Verificando atualizações...");
            CheckResponse response = apiService.check(localVersion, modules);

            updateUI(() -> {
                labelLatestVersion.setText("Versão nova: " + response.getLatestVersion());
                labelReleaseNotes.setText(response.getReleaseNotes());
            });

            if (!response.isNeedsUpdate()) {
                log("Sistema já está atualizado!");
                abrirHub(response);
                return;
            }

            log("Atualização disponível: " + response.getLatestVersion());
            List<ModuleInfo> modulesToUpdate = response.getModules();

            for (int i = 0; i < modulesToUpdate.size(); i++) {
                ModuleInfo module = modulesToUpdate.get(i);
                log("Baixando " + module.getFileName() + "...");

                Path dest = launcherService.getModulePath(module.getFileName());
                try (FileOutputStream fos = new FileOutputStream(dest.toFile())) {
                    apiService.downloadModule(module.getFileId(), module.getFileName(), fos);
                }

                final double progress = (double) (i + 1) / modulesToUpdate.size();
                updateUI(() -> {
                    progressBar.setProgress(progress);
                    labelProgress.setText("Baixando " + module.getFileName() + "...");
                });

                log(module.getFileName() + " atualizado!");
            }

            launcherService.saveVersion(response.getLatestVersion());
            log("Atualização concluída!");

            updateUI(() -> {
                progressBar.setProgress(1.0);
                labelProgress.setText("Concluído!");
            });

            Thread.sleep(1500);
            abrirHub(response);

        } catch (Exception e) {
            log("Erro: " + e.getMessage());
        }
    }

    private void abrirHub(CheckResponse response) {

    }

    private void log(String message) {
        updateUI(() -> logArea.appendText(message + "\n"));
    }

    private void updateUI(Runnable action) {
        Platform.runLater(action);
    }
}