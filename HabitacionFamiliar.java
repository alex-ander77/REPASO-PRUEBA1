class HabitacionFamiliar extends Hotel {
    private int capacidadPersonas;
    private double descuentoFamiliar;

    public HabitacionFamiliar(String codigo, int noches, int capacidad){
        super(codigo, "Familiar", 60, noches, true);
        this.capacidadPersonas = capacidad;
        this.descuentoFamiliar = 0.1; // 10%
    }

    @Override
    public double calcularHospedaje(){
        double subtotal = getTarifaBase() * getNumeroNoches();
        return subtotal - (subtotal * descuentoFamiliar);
    }

    @Override
    public void mostrarDetalle(){
        System.out.println("Habitación Familiar");
        System.out.println("Total con descuento: " + calcularHospedaje());
    }
}
