// firebase-messaging-sw.js
// 引入 Firebase 兼容版 SDK
importScripts('https://www.gstatic.com/firebasejs/9.22.0/firebase-app-compat.js');
importScripts('https://www.gstatic.com/firebasejs/9.22.0/firebase-messaging-compat.js');

// TODO 1. ★★★ 必须填写：你的 Firebase 配置 ★★★
// 填入与 index.html 中完全一致的 Firebase 配置
firebase.initializeApp({
    apiKey: "AIzaSyA8EM5dJqs_UWavyosLBIW7W0tLdnTWI6w",
    authDomain: "message-a9706.firebaseapp.com",
    projectId: "message-a9706",
    storageBucket: "message-a9706.firebasestorage.app",
    messagingSenderId: "1064381354244",
    appId: "1:1064381354244:android:15954a2041b632dba24051"
});

// 获取 Messaging 实例
const messaging = firebase.messaging();

// 处理后台消息（当网页在后台或被最小化时触发）
messaging.onBackgroundMessage((payload) => {
    console.log('收到后台消息:', payload);

    // 自定义通知的标题和内容
    const notificationTitle = payload.notification?.title || '收到新消息';
    const notificationOptions = {
        body: payload.notification?.body || '这是一条后台推送',
        icon: '/firebase-logo.png' // 可选：通知图标路径，如果没有可以删掉这一行
    };

    // 在浏览器系统托盘显示通知
    self.registration.showNotification(notificationTitle, notificationOptions);
});