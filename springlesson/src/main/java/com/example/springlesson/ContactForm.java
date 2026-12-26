package com.example.springlesson;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class ContactForm {

    @NotBlank(message = "お名前を入力してください")
    @Size(max = 20, message = "お名前は20文字以内で入力してください")
    private String name;
    
    @NotBlank(message = "ニックネームを入力してください")
    @Size(max = 10, message = "ニックネームは10文字以内で入力してください")
    private String nickname;
    
    @NotNull(message = "年齢を入力してください")
    @Min(value = 18,message = "18歳以上で入力ください")
    @Max(value = 120,message = "120歳以下で入力ください")
    private Integer age;
    
    @NotBlank(message = "メールアドレスを入力してください")
    @Email(message = "メールアドレスの形式が正しくありません")
    private String email;

    @NotBlank(message = "お問い合わせ内容を入力してください")
    @Size(max = 200, message = "お問い合わせ内容は200文字以内で入力してください")
    private String message;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
    
    public String getNickname() {
        return nickname;
    }
    
    public void setNickname(String nickname) {
        this.nickname = nickname;
    }
    
    public Integer getAge() {
        return age;
    }
    
    public void setAge(Integer age) {
        this.age = age;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}