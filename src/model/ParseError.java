package model;

public class ParseError extends GameError{
    final int errorCode=1;
    public ParseError(String desc, Language l){
        super(desc,l);
    }

    @Override
    public int getCode() {
        return errorCode;
    }

    public String toString() {
        return "Action Instruction Parsing Error : "+Integer.toString(errorCode)+"\n"+description;
    }
}
