package org.example.bai5ss7.model;

import java.util.ArrayList;
import java.util.List;

public class Combo {
    private String comboName;
    private List<String> itemList = new ArrayList<>();
    private String bannerFileName;

    public String getComboName() {
        return comboName;
    }

    public void setComboName(String comboName) {
        this.comboName = comboName;
    }

    public List<String> getItemList() {
        return itemList;
    }

    public void setItemList(List<String> itemList) {
        this.itemList = itemList == null ? new ArrayList<>() : new ArrayList<>(itemList);
    }

    public String getBannerFileName() {
        return bannerFileName;
    }

    public void setBannerFileName(String bannerFileName) {
        this.bannerFileName = bannerFileName;
    }
}
