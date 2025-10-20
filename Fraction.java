class Fraction {
    private int x;
    private int y;

    public Fraction(int x, int y) {
        if (y == 0) {
            throw new IllegalArgumentException("Знаменатель не может быть равным нулю");
        }
        this.x = x;
        this.y = y;
        simpleFr();
    }

    public Fraction sumFr(Fraction otherFr) {
        int newX = (this.x * otherFr.y) + (otherFr.x * this.y);
        int newY = this.y * otherFr.y;
        return new Fraction(newX, newY);
    }

    public Fraction multiFr(Fraction otherFr) {
        int newX = this.x * otherFr.x;
        int newY = this.y * otherFr.y;
        return new Fraction(newX, newY);
    }

    public Fraction div(Fraction otherFr) {
        if (otherFr.x == 0) {
            throw new IllegalArgumentException("Деление на ноль");
        }
        int newX = this.x * otherFr.y;
        int newY = this.y * otherFr.x;
        return new Fraction(newX, newY);
    }

    public Fraction subtract(Fraction otherFr) {
        int newX = (this.x * otherFr.y) - (otherFr.x * this.y);
        int newY = this.y * otherFr.y;
        return new Fraction(newX, newY);
    }

    public void simpleFr() {
        int nod = findNOD(Math.abs(x), Math.abs(y));
        x /= nod;
        y /= nod;

        if (y < 0) {
            x = -x;
            y = -y;
        }
    }

    private int findNOD(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    @Override
    public String toString() {
        if (y == 1) {
            return String.valueOf(x);
        }
        return x + "/" + y;
    }
}