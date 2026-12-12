package com.freeing.message.sending.platform.aliyunsms;

import com.freeing.message.sending.core.constants.SendChannel;
import com.freeing.message.sending.core.properties.BaseConfig;

public class AliyunSmsConfig extends BaseConfig<AliyunSmsConfig> {

    private String endpoint;

    @Override
    public SendChannel getChannel() {
        return SendChannel.SMS;
    }

    @Override
    protected AliyunSmsConfig getSelf() {
        return this;
    }

    public String getEndpoint() {
        return endpoint;
    }

    public void setEndpoint(String endpoint) {
        this.endpoint = endpoint;
    }
}
