class Hillstations {
    void location() {
        System.out.println("Location is:");
    }

    void famousfirst() {
        System.out.println("Famous for:");
    }
}

class Manali extends Hillstations {
    void location() {
        System.out.println("Manali is in Himachal Pradesh");
    }

    void famousfirst() {
        System.out.println("It is Famous for Hadimba Temple and adventure sports");
    }
}

class Gulmarg extends Hillstations {
    void location() {
        System.out.println("Gulmarg is in J&K");
    }

    void famousfirst() {
        System.out.println("It is Famous for skiing");
    }
}

class Mussoorie extends Hillstations {
    void location() {
        System.out.println("Mussoorie is in Uttarakhand");
    }

    void famousfirst() {
        System.out.println("It is Famous for hills and scenic beauty");
    }
}

class Main {
    public static void main(String[] args) {
        Hillstations A = new Manali();
        Hillstations M = new Gulmarg();
        Hillstations Mu = new Mussoorie();
        Hillstations G = new Gulmarg();

        A.location();
        A.famousfirst();

        M.location();
        M.famousfirst();

        Mu.location();
        Mu.famousfirst();

        G.location();
        G.famousfirst();
    }
}
