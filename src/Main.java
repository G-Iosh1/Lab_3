void main(){
    double x = 12.3e-1;
    double y = 15.4;
    double z = 0.252e3;

    double r1 = Math.pow(y, x + 1 );
    double r2 = Math.cbrt(Math.abs(y - 2)) + 3;
    double a = r1 / r2;

    double r3 = x + y / 2;
    double r4 = 2 * Math.abs(x + y);
    double b = r3 / r4;

    double r5 = (x + 1);
    double r6 = -1 / Math.sin(z);
    double c = Math.pow(r5, r6);

    double g = a + b * c;
    System.out.println("g = " + g);
}