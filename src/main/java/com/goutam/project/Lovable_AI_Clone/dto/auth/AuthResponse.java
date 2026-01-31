package com.goutam.project.Lovable_AI_Clone.dto.auth;
//record was come in Java 16 (it is used to just get you cant change anything)
//this is actually we want from  a Response Dto(we want it Immutable)->private and final
//we only have getters in this
public record AuthResponse (String token,UserProfileResponse user){
}
