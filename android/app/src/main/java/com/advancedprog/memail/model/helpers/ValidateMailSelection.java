package com.advancedprog.memail.model.helpers;

/*this object is used to send the server the correct object it expects to receive,
 when checking if a mail address is already taken.
*/
public class ValidateMailSelection {
    public int step;
    public String username;

    public ValidateMailSelection(String username) {
        //fitting step for server request
        this.step = 2;
        this.username = username;
    }
}
