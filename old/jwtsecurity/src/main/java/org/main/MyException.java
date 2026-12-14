package org.main;

public class MyException{

    public static class InvalidUser extends RuntimeException{
        public InvalidUser(String userDetailsNotFound){
            super(userDetailsNotFound);
        }
    }

    public static class InvalidJwtToken extends RuntimeException{
        public InvalidJwtToken(String invalidJwtToken){
            super(invalidJwtToken);
        }
    }
}
