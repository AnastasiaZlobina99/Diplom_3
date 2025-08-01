package praktikum.models;

public class UserResponse {
    private boolean success;
    private User user;
    private String accessToken;
    private String refreshToken;



    public UserResponse(boolean success, User user, String accessToken, String refreshToken) {
        this.success = success;
        this.user = user;
        this.accessToken = accessToken;
        this.refreshToken = refreshToken;
    }


    public String getAccessToken() {
        return accessToken;
    }

}
