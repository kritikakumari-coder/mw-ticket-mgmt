package com.finnomo.mw.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "mw_messages")
@Getter
@Setter
@Builder(toBuilder = true)
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class ResponseMessages {
    @Id
    @Column(name = "code")
    private String code;

    @Column(name = "message_hi")
    private String messageHindi;

    @Column(name = "message_en")
    private String messageEnglish;

    @Column(name = "message_ar")
    private String messageArabic;

    public String getMessage(String lang) {
        switch (lang) {
            case "en":
                return messageEnglish;
            case "hi":
                return messageHindi;
            case "ar":
                return messageArabic;
            default:
                return messageEnglish;
        }
    }

}