package org.example;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws JsonProcessingException {
        String rutaSeguidos = System.getProperty("user.dir") + "/" + "seguidos_test.txt";
        String rutaSeguidores = System.getProperty("user.dir") + "/" + "seguidores_test.txt";

        System.out.println("Parasitos de validación: " + diferencia(readDocSeguidos(rutaSeguidos), readDocSeguidores(rutaSeguidores)));
    }

    public static String readDocSeguidos(String rutaSeguidos) {
        String line = null;
        try(BufferedReader bufferedSeguidosRead = new BufferedReader(new FileReader(rutaSeguidos))){
            line = bufferedSeguidosRead.readLine();
            System.out.println("Listado de seguidos" + line);
        }catch (IOException e){
            System.out.println("Error al leer el archivo: "+ e.getMessage());
        }
        ArrayList<String> seguidosArray = new ArrayList<>(Collections.singleton(line));
        return line ;
    }

    public static String readDocSeguidores(String rutaSeguidores) {
        String line = null;
        try(BufferedReader bufferedSeguidosRead = new BufferedReader(new FileReader(rutaSeguidores))){
            line = bufferedSeguidosRead.readLine();
            System.out.println("Listado de seguidos" + line);
        }catch (IOException e){
            System.out.println("Error al leer el archivo: "+ e.getMessage());
        }
        ArrayList<String> seguidoresArray = new ArrayList<String>(Collections.singleton(line));
        return  line;
    }

    // 3. Diferencia: A - B (Elementos que están en A pero NO en B)
    public static String diferencia(String seguidos, String seguidores) {
        ObjectMapper mapper = new ObjectMapper();
        try{

        Set<String> setSeguidos = mapper.readValue(seguidos, new TypeReference<HashSet<String>>(){});
        Set<String> setSeguidores = mapper.readValue(seguidores, new TypeReference<HashSet<String>>(){});
        setSeguidos.removeAll(setSeguidores);
        return mapper.writeValueAsString(setSeguidos);

        }catch (Exception e){
            System.out.println("Error: "+ e);
            e.printStackTrace();
            return  null;
        }

    }
}