package com.stock.financial.mail;

import java.util.Properties;
import javax.mail.*;
import javax.mail.event.MessageCountAdapter;
import javax.mail.event.MessageCountEvent;

import com.sun.mail.imap.IMAPFolder;
import com.sun.mail.imap.IMAPStore;

/**
 * @ClassName: MailTest
 * @description: TODO
 * @author: gary
 * @date: Created in 2024/7/30
 * @Version: 1.0
 **/
public class MailTest {

    public static void main(String[] args) {
        Properties properties = new Properties();
        properties.put("mail.store.protocol", "imap");
        properties.put("mail.imap.host", "pop-ent.21cn.com");
        properties.put("mail.imap.port", "143");
        properties.put("mail.imap.starttls.enable", "true");

        try {
            Session emailSession = Session.getDefaultInstance(properties);
            IMAPStore store = (IMAPStore) emailSession.getStore("imap");
            store.connect("gary.zeng@queclink.com", "6gV$fpdHaGgTPU#D");

            IMAPFolder emailFolder = (IMAPFolder) store.getFolder("INBOX");
            emailFolder.open(Folder.READ_WRITE);

            // 定义一个监听器来处理新邮件到达事件
            emailFolder.addMessageCountListener(new MessageCountAdapter() {
                @Override
                public void messagesAdded(MessageCountEvent event) {
                    Message[] messages = event.getMessages();
                    for (Message message : messages) {
                        try {
                            System.out.println("Email Subject: " + message.getSubject());
                        } catch (MessagingException e) {
                            e.printStackTrace();
                        }
                    }
                }
            });

            // 进入 IDLE 模式以等待新邮件
            while (true) {
                try {
                    emailFolder.idle();
                } catch (MessagingException e) {
                    // 如果文件夹关闭异常，重新打开文件夹
                    emailFolder = (IMAPFolder) store.getFolder("INBOX");
                    emailFolder.open(Folder.READ_WRITE);
                    e.printStackTrace();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
