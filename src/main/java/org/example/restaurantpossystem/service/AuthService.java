package org.example.restaurantpossystem.service;

import lombok.RequiredArgsConstructor;
import org.example.restaurantpossystem.dto.LoginRequest;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authenticationManager;


    //token က ဒီနေရာမှာ စစ်ဆေးဖို့ စောင့်နေတဲ့ username နဲ့ password ကို သယ်ပေးတဲ့ Spring object ပါ။
    // authenticate(token) အောင်မြင်ရင် staff ရဲ့ username နဲ့ role ပါတဲ့ Authentication ကို ပြန်ပေးတယ်။
    // Username သို့မဟုတ် password မှားရင် BadCredentialsException တက်မယ်။
    public Authentication login (LoginRequest request){
        var token  = UsernamePasswordAuthenticationToken.unauthenticated(
                request.userName(),
                request.password()
        );
        return  authenticationManager.authenticate(token);
    }
}
