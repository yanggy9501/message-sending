package com.freeing.message.sending.test.spring;

import com.freeing.message.sending.core.*;
import com.freeing.message.sending.core.constants.SendChannel;
import com.freeing.message.sending.core.manager.MessageSendManager;
import com.freeing.message.sending.test.inapp.bean.TransInfo;

import jakarta.activation.URLDataSource;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.net.URL;
import java.util.List;
import java.util.Map;

@SpringBootTest
public class TestSendMessage {

    @Autowired private MessageSendService messageSendService;

    @Test
    public void testBean() {
        MessageSendManager messageSendManager = messageSendService.getMessageSendManager();
        System.out.println(messageSendManager);
        System.out.println(messageSendService.getMessageTemplateLoader());
        System.out.println(messageSendService.getAspectList());
        System.out.println(messageSendService.getThreadPool());
        System.out.println(messageSendService.getMessageTemplateRenders());
        System.out.println("-------");
    }

    @Test
    public void testInApp1() {
        messageSendService
                .of(
                        "hello test-inapp",
                        "this is test inapp content: transNo=#{transNo}, amount=#{amount}")
                .channel(SendChannel.IN_APP)
                .addTarget(
                        new InAppTarget()
                                .setPublisher("p-user1")
                                .addReceiver("r-user1")
                                .addReceiver("r-user2")
                                .setData(new TransInfo("1", "FX2026", "10.00")))
                .variables(Map.of("transNo", "FX2026", "amount", "10.00"))
                .putAttr("k1", "v1")
                .putAttr("k2", "v2")
                .asyncSend();
    }

    @Test
    public void testInApp2() {
        messageSendService
                .of("trans_issue")
                .channel(SendChannel.IN_APP)
                .addTarget(
                        new InAppTarget()
                                .setPublisher("p-user1")
                                .addReceiver("r-user1")
                                .addReceiver("r-user2")
                                .setData(new TransInfo("1", "FX2026", "10.00")))
                .variables(Map.of("transType", "ISSUE", "amount", "10.00", "status", "success"))
                .putAttr("k1", "v1")
                .putAttr("k2", "v2")
                .syncSend();
    }

    @Test
    public void testMail() {
        URL resource = this.getClass().getClassLoader().getResource("1.png");
        messageSendService
                .of("trans_issue")
                .channel(SendChannel.MAIL, "user1")
                .addTarget(
                        new MailTarget()
                                .setTo(List.of("xxx@qq.com"))
                                .setCc(List.of("your-mail@qq.com"))
                                .addAttachment(new URLDataSource(resource)))
                .variables(Map.of("transType", "ISSUE", "amount", "10.00", "status", "success"))
                .putAttr("k1", "v1")
                .putAttr("k2", "v2")
                .syncSend();
        System.out.println(messageSendService);
    }

    @Test
    public void testFirebase() {
        String token =
                "f0Zi9_KTFqUwixhv-c3aYh:APA91bH4eiRbcpO0Z2AD-LSC6UMkP6L838DDtKiBH6-BhKqTvTxo5xHQ5e7xuGyysM9dPV6iroQNZ9NCMzlVPpKFYDG6K0SxypJYfvK7dJCMsG0qIKpwRuA";
        messageSendService
                .of("Send Firebase Message", "This is test firebase message")
                .channel(SendChannel.PUSH)
                .addTarget(
                        new PushTarget()
                                .addToken(token)
                                .setData(Map.of("data1", "value1", "data2", "value2")))
                .putAttr("k1", "v1")
                .putAttr("k2", "v2")
                .syncSend();
        System.out.println("-------- END ---------");
    }

    @Test
    public void testAliSms() {
        messageSendService
                .of("sign", "content")
                .channel(SendChannel.SMS)
                .addTarget(new SmsTarget().setPhoneNumbers(List.of("13012341234")))
                .putAttr("k1", "v1")
                .syncSend();
    }
}
