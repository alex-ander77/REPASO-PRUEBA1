class Suite extends Hotel {
    private boolean jacuzzi;
    private boolean servicioPremium;

    public Suite(String codigo, int noches){
        super(codigo, "Suite", 80, noches, true);
        this.jacuzzi = true;
        this.servicioPremium = true;
    }

    @Override
    public double calcularHospedaje(){
        double subtotal = getTarifaBase() * getNumeroNoches();
        return subtotal + 20; // recargo premium
    }

    @Override
    public void mostrarDetalle(){
        System.out.println("Suite de lujo");
        System.out.println("Total: " + calcularHospedaje());
    }
}
