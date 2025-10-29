package cn.huyang.web.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@RestController
@Controller
public class PptController {

    private final Path uploadDir = Paths.get("uploads");
    private final Path convertedDir = Paths.get("src/main/resources/static/converted");

    public PptController() {
        try {
            if (!Files.exists(uploadDir)) Files.createDirectories(uploadDir);
            if (!Files.exists(convertedDir)) Files.createDirectories(convertedDir);
        } catch (IOException e) {
            throw new RuntimeException("无法创建目录!", e);
        }
    }

    /**
     * 显示上传页面
     */
    @GetMapping("/")
    public String index() {
        return "index.html";
    }

    /**
     * 处理文件上传，成功后重定向到一个成功页面
     */
    @PostMapping("/upload")
    public String handleFileUpload(@RequestParam("pptfile") MultipartFile file, RedirectAttributes redirectAttributes) {
        if (file.isEmpty()) {
            redirectAttributes.addFlashAttribute("message", "错误：请选择一个文件上传。");
            return "redirect:/";
        }

        File tempFile = new File(uploadDir.toFile(), System.currentTimeMillis() + "-" + file.getOriginalFilename());
        try {
            file.transferTo(tempFile.toPath());

            String sofficeCommand = "soffice";
            ProcessBuilder processBuilder = new ProcessBuilder(
                    sofficeCommand, "--headless", "--convert-to", "pdf",
                    tempFile.getAbsolutePath(), "--outdir", convertedDir.toAbsolutePath().toString()
            );

            Process process = processBuilder.start();
            if (!process.waitFor(5, TimeUnit.MINUTES)) {
                process.destroyForcibly();
                throw new IOException("转换超时");
            }

            if (process.exitValue() != 0) {
                throw new IOException("LibreOffice转换失败");
            }

            // 重定向到成功页面
            return "redirect:/upload-success.html";

        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
            redirectAttributes.addFlashAttribute("message", "错误：文件转换失败。");
            return "redirect:/";
        } finally {
            if (tempFile.exists()) tempFile.delete();
        }
    }

    /**
     * 新增API接口：获取所有已转换的PDF文件列表
     * @return 一个包含所有PDF文件名的JSON数组
     */
    @GetMapping("/api/files")
    @ResponseBody // 这个注解让Spring Boot直接返回JSON数据
    public List<String> getConvertedFiles() {
        try (Stream<Path> stream = Files.list(convertedDir)) {
            return stream
                    .filter(file -> !Files.isDirectory(file))
                    .map(Path::getFileName)
                    .map(Path::toString)
                    .filter(name -> name.toLowerCase().endsWith(".pdf"))
                    .sorted() // 按文件名排序
                    .collect(Collectors.toList());
        } catch (IOException e) {
            e.printStackTrace();
            // 如果出错，返回一个空列表
            return Collections.emptyList();
        }
    }
}