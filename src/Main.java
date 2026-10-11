public class Main {
    public static void main(String[] args){
        //Obtenemos la única instancia
        Configuracion config = Configuracion.getConfiguracion();
        //Consultamos un parámetro por su clave
        String url = config.getPropiedad("url_servidor");
        System.out.println("URL del servidor: "+url);
    }
}
