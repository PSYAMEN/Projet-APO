package model;

public class ActionError extends GameError{
    final int errorCode=2;
    public ActionError(String desc,Language l){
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
