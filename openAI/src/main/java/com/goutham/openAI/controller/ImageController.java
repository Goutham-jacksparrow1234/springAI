package com.goutham.openAI.controller;


import org.springframework.ai.image.ImageModel;
import org.springframework.ai.image.ImagePrompt;
import org.springframework.ai.openai.OpenAiImageOptions;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class ImageController {
    private final ImageModel imageModel;

    public ImageController(ImageModel imageModel) {
        this.imageModel = imageModel;
    }

    @GetMapping("/image")
    String generateImage(@RequestParam("message") String message) {

        var options = OpenAiImageOptions.builder()
                .model("gpt-image-1")
                .width(256)
                .height(256)
                .build();

        var imageResponse = imageModel.call(
                new ImagePrompt(message, options)
        );

        return imageResponse.getResult().getOutput().getUrl();
    }

    @GetMapping("/image-options")
    String genateImageWithOptions(@RequestParam("message") String message) {
        var imageResponse = imageModel.call(new ImagePrompt(message,
                OpenAiImageOptions.builder()
                        .N(1)
                        .quality("hd")
                        .style("natural")
                        .height(1024)
                        .width(1024).responseFormat("url").build()));
        return imageResponse.getResult().getOutput().getUrl();
    }
}
