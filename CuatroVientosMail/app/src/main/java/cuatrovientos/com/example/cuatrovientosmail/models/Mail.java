package cuatrovientos.com.example.cuatrovientosmail.models;

import androidx.annotation.NonNull;

import java.io.Serializable;

import cuatrovientos.com.example.cuatrovientosmail.app.MyApp;
import cuatrovientos.com.example.cuatrovientosmail.utils.Util;
import io.realm.RealmObject;
import io.realm.annotations.PrimaryKey;
import io.realm.annotations.Required;

public class Mail extends RealmObject implements Serializable {

    @PrimaryKey
    private int Id;
    @Required
    private String Subject;
    @Required
    private String Message;
    @Required
    private String SenderName;
    private String color;

    public Mail(){}
    public Mail(String subject, String message, String senderName) {
        this.Id = MyApp.mailID.incrementAndGet();
        this.Subject = subject;
        this.Message = message;
        this.SenderName = senderName;
        this.color = Util.getRandomColor();
    }
    public int getId() {
        return Id;
    }

    public String getSubject() {
        return Subject;
    }

    public String getMessage() {
        return Message;
    }

    public String getSenderName() {
        return SenderName;
    }

    public String getColor() {
        return color;
    }

}