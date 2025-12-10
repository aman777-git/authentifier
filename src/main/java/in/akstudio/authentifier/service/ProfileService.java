package in.akstudio.authentifier.service;

import in.akstudio.authentifier.io.ProfileRequest;
import in.akstudio.authentifier.io.ProfileResponse;

public interface ProfileService {

    // create method
    ProfileResponse createProfile(ProfileRequest request);

    ProfileResponse getProfile(String email);

    void sendResetOtp(String email);

    void resetPassword(String email,String otp,String newPassword);

    void sendOtp(String email);

    void verifyOtp(String  email, String otp);





}
