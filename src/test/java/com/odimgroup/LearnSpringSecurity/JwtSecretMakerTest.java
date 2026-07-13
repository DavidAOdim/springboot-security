package com.odimgroup.LearnSpringSecurity;

import io.jsonwebtoken.Jwts;
import jakarta.xml.bind.DatatypeConverter;
import org.junit.jupiter.api.Test;

import javax.crypto.SecretKey;

public class JwtSecretMakerTest {

    @Test
    public void generateSecretKey(){
        SecretKey key = Jwts.SIG.HS512.key().build(); //gives us a secret key
        String encodedKey = DatatypeConverter.printHexBinary(key.getEncoded()); //convert to string
        System.out.printf("\nKey = [%s]\n", encodedKey);
    }
}
