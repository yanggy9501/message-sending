package com.freeing.message.sending.core;

import java.util.List;

public class SmsTarget extends Target {
    private List<String> phoneNumbers;

    public List<String> getPhoneNumbers() {
        return phoneNumbers;
    }

    public SmsTarget setPhoneNumbers(List<String> phoneNumbers) {
        this.phoneNumbers = phoneNumbers;
        return this;
    }
}
