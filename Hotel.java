abstract class Hotel {
    private String codigo;
    private String tipoHabitacion;
    private double tarifaBase;
    private int numeroNoches;
    private boolean disponible;

    public Hotel(String codigo, String tipoHabitacion, double tarifaBase, int numeroNoches, boolean disponible){
        this.codigo = codigo;
        this.tipoHabitacion = tipoHabitacion;
        setTarifaBase(tarifaBase);
        setNumeroNoches(numeroNoches);
        this.disponible = disponible;
    }

    public String getCodigo(){ return codigo; }
    public void setCodigo(String codigo){ this.codigo = codigo; }

    public String getTipoHabitacion(){ return tipoHabitacion; }
    public void setTipoHabitacion(String tipoHabitacion){ this.tipoHabitacion = tipoHabitacion; }

    public boolean isDisponible(){ return disponible; }
    public void setDisponible(boolean disponible){ this.disponible = disponible; }

    public int getNumeroNoches(){ return numeroNoches; }
    public void setNumeroNoches(int numeroNoches){
        if(numeroNoches > 0) this.numeroNoches = numeroNoches;
        else System.out.println("Noches inválidas");
    }

    public double getTarifaBase(){ return tarifaBase; }
    public void setTarifaBase(double tarifaBase){
        if(tarifaBase > 0) this.tarifaBase = tarifaBase;
        else System.out.println("Tarifa inválida");
    }

    public void verificarDisponibilidad(){
        if(disponible) System.out.println("Disponible");
        else System.out.println("No disponible");
    }

    abstract double calcularHospedaje();
    abstract void mostrarDetalle();
}
