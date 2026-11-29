package com.freeing.message.sending.core;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PushTarget extends Target {
    private List<String> tokens;

    private String imageUrl;

    private String clickAction;

    private Map<String, String> data = new HashMap<>();

    public List<String> getTokens() {
        return tokens;
    }

    public PushTarget setTokens(List<String> token) {
        this.tokens = token;
        return this;
    }

    public PushTarget addToken(String token) {
        if (this.tokens == null) {
            this.tokens = new ArrayList<>();
        }
        this.tokens.add(token);
        return this;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public PushTarget setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
        return this;
    }

    public String getClickAction() {
        return clickAction;
    }

    public PushTarget setClickAction(String clickAction) {
        this.clickAction = clickAction;
        return this;
    }

    public Map<String, String> getData() {
        return data;
    }

    public PushTarget setData(Map<String, String> data) {
        this.data = data;
        return this;
    }

    public PushTarget putData(String key, String value) {
        if (this.data == null) {
            this.data = new HashMap<>();
        }
        this.data.put(key, value);
        return this;
    }
}
