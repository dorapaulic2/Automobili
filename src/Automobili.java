public class Automobili {


    private String marka;
    private String model;
    private int godinaProizvodnje;
    private String registracijskaOznaka;
    private int trenutnaBrzina=0;
    private boolean upaljen;


    public Automobili(String marka, String model, int godinaProizvodnje, String registracijskaOznaka, int trenutnaBrzina) {
        this.marka = marka;
        this.model = model;
        this.godinaProizvodnje = godinaProizvodnje;
        this.registracijskaOznaka = registracijskaOznaka;
        this.trenutnaBrzina = trenutnaBrzina;
        this.upaljen = false;
    }

    public String getMarka() {
        return marka;
    }

    public void setMarka(String marka) {
        this.marka = marka;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getGodinaProizvodnje() {
        return godinaProizvodnje;
    }

    public void setGodinaProizvodnje(int godinaProizvodnje) {
        this.godinaProizvodnje = godinaProizvodnje;
    }

    public String getRegistracijskaOznaka() {
        return registracijskaOznaka;
    }

    public void setRegistracijskaOznaka(String registracijskaOznaka) {
        this.registracijskaOznaka = registracijskaOznaka;
    }

    public int getTrenutnaBrzina() {
        return trenutnaBrzina;
    }

    public void setTrenutnaBrzina(int trenutnaBrzina) {
        this.trenutnaBrzina = trenutnaBrzina;
    }

    public boolean isUpaljen() {
        return upaljen;
    }

    public void setUpaljen(boolean upaljen) {
        this.upaljen = upaljen;
    }

    public void upali() {
        if (upaljen) {
            System.out.println("Auto je upaljen");
        }
        else {
            this.upaljen = true;
            System.out.println("Auto se pali");
        }
    }

    public void ugasi() {
        if (!upaljen) {
            System.out.println("Auto je vec ugašen");
        }
        else {
            this.upaljen = false;
            System.out.println("Auto se gasi");
        }

    }

    public void ubrzanje(int iznos) {
        if (upaljen) {
            trenutnaBrzina += iznos;
            System.out.println("Auto ubrzava te je brzina " + trenutnaBrzina);
        }
        else {
            System.out.println("Auto je ugašen ");
        }
    }

    public void usporavanje(int iznos) {
        trenutnaBrzina -= iznos;
        if (trenutnaBrzina < 0){
            trenutnaBrzina=0;
        }
        if (trenutnaBrzina > 0) {
            System.out.println("Auto usporava te je brzina " + trenutnaBrzina);
        }
        else {
            System.out.println("Auto je ugašen");
        }
    }

    public void zaustavi() {
        trenutnaBrzina = 0;
        System.out.println("Auto je zaustavljen");

    }
}

