package com.freeing.message.sending.platform.aliyunsms;

import com.freeing.message.sending.core.MessageSend;
import com.freeing.message.sending.core.SmsMessage;
import com.freeing.message.sending.core.constants.SendChannel;
import com.freeing.message.sending.core.exception.SendMessageException;

public class DefaultAliyunSmsMessageSend implements MessageSend<SmsMessage> {

    private final String platform;
    private final String group;
    private final AliyunSmsConfig config;
    private com.aliyun.dysmsapi20180501.Client client;

    public DefaultAliyunSmsMessageSend(AliyunSmsConfig config) {
        this.platform = config.getPlatform();
        this.group = config.getGroup();
        this.config = config;
        this.client = createClient();
    }

    @Override
    public SendChannel getSendChannel() {
        return config.getChannel();
    }

    @Override
    public String getPlatform() {
        return platform;
    }

    @Override
    public String getGroup() {
        return group;
    }

    /**
     * 使用凭据初始化账号 Client
     *
     * @return Client
     * @throws Exception
     */
    private com.aliyun.dysmsapi20180501.Client createClient() {
        // 工程代码建议使用更安全的无 AK 方式，凭据配置方式请参见：https://help.aliyun.com/document_detail/378657.html。
        com.aliyun.credentials.Client credential = new com.aliyun.credentials.Client();
        com.aliyun.teaopenapi.models.Config config =
                new com.aliyun.teaopenapi.models.Config().setCredential(credential);
        config.endpoint = this.config.getEndpoint();
        try {
            return new com.aliyun.dysmsapi20180501.Client(config);
        } catch (Exception e) {
            throw new SendMessageException("Create aliyun-sms Client failed", e);
        }
    }

    @Override
    public void send(SmsMessage message) {
        System.out.println(message);
    }
}
