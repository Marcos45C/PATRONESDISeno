package PatronAdapter.Adapter;

public class Auto{
    private Motor motor;

    public void usarMotor() {
        motor.encender();
        motor.acelerar();
        motor.apagar();
    } //

    public void setMotor(Motor m) {
        motor=m;
    } //

    public static void main(String args[]) {
        Auto auto=new Auto();
        // El cliente usa el PatronAdapter.Adapter (que es un Motor)
        auto.setMotor(new MotorElectricoAdapter());
        auto.usarMotor();
    } //
}