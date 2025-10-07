package org.example.exception;

public class CustomException {
    public static void main(String[] args) {
        throwCustomCheckedException("exception", true);
    }

    private static void throwCustomCheckedException(String message, boolean shouldThrow) {
        try {
            System.out.println("try");
            if (shouldThrow) {
                throw new CheckedExceptionService(message);
            }
        } catch (Exception ex) {
            System.out.println("catch");
        }finally {
            System.out.println("finally");

        }
    }
}
