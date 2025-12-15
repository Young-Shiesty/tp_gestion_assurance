package enumeration;

public enum AssuranceEnum {
    habitat("entity.Assurance Habitation"),Auto("entity.Assurance Auto"),
    Vie("entity.Assurance Vie");

    public String label;
    AssuranceEnum(String label){
        this.label=label;
    }

}
