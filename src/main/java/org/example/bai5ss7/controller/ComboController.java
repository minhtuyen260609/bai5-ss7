package org.example.bai5ss7.controller;

import org.example.bai5ss7.model.Combo;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Controller
@RequestMapping
public class ComboController {
    private static final List<Combo> COMBO_STORE = Collections.synchronizedList(new ArrayList<>());

    @GetMapping("/")
    public String home() {
        return "redirect:/combo.html";
    }

    @GetMapping("/combo")
    public String formAlias() {
        return "redirect:/combo.html";
    }

    @PostMapping("/combo")
    public String saveCombo(@ModelAttribute("combo") Combo combo,
                            @RequestParam("banner") MultipartFile banner) {
        List<String> itemList = combo.getItemList() == null ? Collections.emptyList() : combo.getItemList();
        if (itemList.size() < 2) {
            return "redirect:/combo.html?error=min-items";
        }

        combo.setItemList(itemList);
        if (banner != null && !banner.isEmpty()) {
            combo.setBannerFileName(banner.getOriginalFilename());
        }

        COMBO_STORE.add(combo);

        String comboJson = toJson(combo);
        System.out.println(comboJson);

        return "redirect:/combo-success.html"
                + "?comboName=" + encode(combo.getComboName())
                + "&itemCount=" + itemList.size()
                + "&bannerFileName=" + encode(combo.getBannerFileName())
                + "&comboCount=" + COMBO_STORE.size()
                + "&comboJson=" + encode(comboJson);
    }

    private String toJson(Combo combo) {
        StringBuilder builder = new StringBuilder();
        builder.append("{");
        builder.append("\"comboName\":").append(toJsonValue(combo.getComboName())).append(",");
        builder.append("\"itemList\":[");

        List<String> itemList = combo.getItemList();
        for (int i = 0; i < itemList.size(); i++) {
            if (i > 0) {
                builder.append(",");
            }
            builder.append(toJsonValue(itemList.get(i)));
        }

        builder.append("],");
        builder.append("\"bannerFileName\":").append(toJsonValue(combo.getBannerFileName()));
        builder.append("}");
        return builder.toString();
    }

    private String toJsonValue(String value) {
        if (value == null) {
            return "null";
        }
        return "\"" + value
                .replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\r", "\\r")
                .replace("\n", "\\n") + "\"";
    }

    private String encode(String value) {
        return URLEncoder.encode(value == null ? "" : value, StandardCharsets.UTF_8);
    }
}
