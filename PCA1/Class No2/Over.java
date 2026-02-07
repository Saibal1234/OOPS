class Overload {
    double height;
    double width;
    double depth;

    Overload(double w, double h, double d) {
        width = w;
        height = h;
        depth = d;

    }

    Overload() {
        width = -1;
        height = -1;
        depth = -1;
    }

    Overload(double len) {
        width = height = depth = len;
    }

    double volume() {
        return width * height * depth;
    }
}

class Over {
    public static void main(String[] args) {
        Overload o1 = new Overload(10, 20, 15);
        Overload o2 = new Overload();
        Overload o3 = new Overload(7);
        double vol;

        vol = o3.volume();
        System.out.println("volume= " + vol);

    }
}