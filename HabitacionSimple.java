class HabitacionSimple extends Hotel {
    private boolean desayunoIncluido;
    private double costoServicioBasico;

    public HabitacionSimple(String codigo, int noches){
        super(codigo, "Simple", 35, noches, true);
        this.desayunoIncluido = true;
        this.costoServicioBasico = 5;
    }

    @Override
    public double calcularHospedaje(){
        double subtotal = getTarifaBase() * getNumeroNoches();
        return subtotal + costoServicioBasico;
    }

    @Override
    public void mostrarDetalle(){
        System.out.println("Habitación Simple");
        System.out.println("Total: " + calcularHospedaje());
    }
}

