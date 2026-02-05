package cuentas;

public class Main {

    public static void operativa_cuenta(CCuenta cuenta1, float cantidad) {
        try {
            cuenta1.ingresar(cantidad);
            cuenta1.retirar(50);
        } catch (Exception e) {
            System.out.println("Error en la operativa");
        }
    }

    public static void main(String[] args) {

        CCuenta cuenta1 = new CCuenta("Antonio", "12345", 1000, 0);

        operativa_cuenta(cuenta1, 200);

        System.out.println("El saldo actual es " + cuenta1.estado());
    }
}
