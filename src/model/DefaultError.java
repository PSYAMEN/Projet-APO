package model;

public class DefaultError extends GameError{
    final int errorCode=0;
    DefaultError(String desc,Language l){
        super(desc,l);
    }
    @Override
    public int getCode() {
        return errorCode;
    }

    @Override
    public String toString() {
        return "Invalid Action Error : "+Integer.toString(errorCode)+"\n"+description;
    }
}
