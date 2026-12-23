package model;

public abstract class GameError {
    String description;
    Language langue;

    GameError(String desc, Language l){
        this.description=desc;
        this.langue=l;
    }

    public Language getLangue() {
        return langue;
    }

    public String getDescription() {
        return description;
    }

    public abstract int getCode();
}
