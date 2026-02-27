
public class CostePersonal {
 
	static float costeDelPersonal(Trabajador[] trabajadores) {
		float costeFinal = 0.0f;
		
		for (Trabajador trabajador : trabajadores) {
            costeFinal = costeFinal + costeFinal + calculoCosteTrabajador(trabajador);
		}
		return costeFinal;
	}

    public float calculoCosteTrabajador(Trabajador trabajador){
        final float precioExtra = 20.0;
        float precioBase;
        boolean tipoTrabajador = false;

        if (esDirectivo(trabajador))
        {
            precioBase += trabajador.getNomina();
        }
        else
        {
            precioBase += trabajador.getNomina() + (trabajador.getHorasExtras() * precioExtra);                    
        }
    }

    public boolean esDirectivo(Trabajador trabajdor){

        if (trabajador.getTipoTrabajador() == Trabajador.DIRECTOR || trabajador.getTipoTrabajador() == Trabajador.SUBDIRECTOR){
            return true;
        } 
    }
}








