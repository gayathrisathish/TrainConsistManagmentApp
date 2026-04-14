public class CargoBogie {
    private final String bogieId;
    private final String shape;
    private String cargo;

    public CargoBogie(String bogieId, String shape) {
        this.bogieId = bogieId;
        this.shape = shape;
    }

    public void assignCargo(String cargo) {
        // Safety rule: petroleum is not allowed in rectangular bogies.
        if ("rectangular".equalsIgnoreCase(shape) && "petroleum".equalsIgnoreCase(cargo)) {
            throw new CargoSafetyException(
                "Unsafe assignment: " + cargo + " cannot be assigned to " + shape + " bogie " + bogieId
            );
        }
        this.cargo = cargo;
    }

    @Override
    public String toString() {
        return "CargoBogie{" +
            "bogieId='" + bogieId + '\'' +
            ", shape='" + shape + '\'' +
            ", cargo='" + (cargo == null ? "UNASSIGNED" : cargo) + '\'' +
            '}';
    }
}
