public class Kalkulator {

    double operand1;
    double operand2;

    public Kalkulator(double operand1, double operand2) {
        this.operand1 = operand1;
        this.operand2 = operand2;
    }

    public double add() {
        return this.operand1 + this.operand2;
    }

    public double sub() {
        return this.operand1 - this.operand2;
    }

    public double mul() {
        return this.operand1 * this.operand2;
    }

    public double div() {
        return this.operand1 / this.operand2;
    }

}
