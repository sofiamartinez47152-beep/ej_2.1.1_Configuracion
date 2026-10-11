import java.util.HashMap;
import java.util.Map;

public class Configuracion {
    //Atributo estático privado que almacena la única instancia
    private static Configuracion instanciaUnica;
    //Estructura para almacenar los parámetros clave-valor
    private Map<String,String> propiedades;
    //Constructor privado para evitar que usen 'new Configuracion()' afuera
    private Configuracion(){
        System.out.println("\nCargando propiedades de configuración desde el archivo maestro");
        propiedades = new HashMap<>();
        //Simulacion de carga inicial de parámetros clave-valor
        propiedades.put("url_servidor","https://api.empresa.com");
        propiedades.put("timeout","5000");
        propiedades.put("modo_debug","true");
    }
    //Metodo estático de acceso público
    public static Configuracion getConfiguracion(){
        //Si la instancia es nula nadie la creó todavía
        if(instanciaUnica == null){
            //Se crea por primera vez
            instanciaUnica = new Configuracion();
        }
        //Devolvemos la instancia que se creo recientemente o que ya estaba creada antes.
        return instanciaUnica;
    }
    //Mecanismo de consulta global para leer un parámetro a partir de su clave.
    public String getPropiedad(String clave){
        return propiedades.get(clave);
    }
}
