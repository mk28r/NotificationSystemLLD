import java.util.Optional;
public class Recipient {
    private final String user_id ; 
    private final Optional<String> email;
    private final Optional<String> phoneNumber;
    private final Optional<String> pushToken;

    public Recipient(String user_id , String email , String phoneNumber , String pushToken ){
        this.email = Optional.ofNullable(email);
        this.user_id = user_id;
        this.phoneNumber = Optional.ofNullable(phoneNumber);
        this.pushToken = Optional.ofNullable(pushToken);
    }

    public String getUserId(){
        return user_id ; 
    }

    public Optional<String> getEmail(){
        return email;
    }
    public Optional<String> getPhoneNumber(){
        return phoneNumber;
    }
    public Optional<String> getPushToken(){
        return pushToken;
    }

    
}
