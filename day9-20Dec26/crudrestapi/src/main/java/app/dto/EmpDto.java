package app.dto;

public class EmpDto {
    private String name;
    private float fee;

    public EmpDto(){}

    public EmpDto(String name, float fee) {
        this.name = name;
        this.fee = fee;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public float getFee() {
        return fee;
    }

    public void setFee(float fee) {
        this.fee = fee;
    }
}
