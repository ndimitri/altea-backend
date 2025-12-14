package be.storm.stockmanagementspring.il.utils;

import java.util.List;
import org.thymeleaf.context.Context;

public class MailerThread implements Runnable{

  private final MailerUtils mailerUtils;
  private final String subject;
  private final String templateName;
  private final Context context;
  private final List<String> to;

  public MailerThread(MailerUtils mailerUtils, String subject, String templateName, Context context, String... to) {
    this.mailerUtils = mailerUtils;
    this.subject = subject;
    this.templateName = templateName;
    this.context = context;
    this.to = List.of(to);
  }


  @Override
  public void run() {
    mailerUtils.send(
        subject,
        templateName,
        context,
        to.toArray(new String[0])
    );
  }
}
