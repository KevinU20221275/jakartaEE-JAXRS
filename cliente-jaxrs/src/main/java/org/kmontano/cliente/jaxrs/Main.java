package org.kmontano.cliente.jaxrs;

import jakarta.ws.rs.client.Client;
import jakarta.ws.rs.client.ClientBuilder;
import jakarta.ws.rs.client.Entity;
import jakarta.ws.rs.client.WebTarget;
import jakarta.ws.rs.core.GenericType;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.kmontano.cliente.jaxrs.models.Curso;
import org.kmontano.cliente.jaxrs.models.Instructor;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        Client client = ClientBuilder.newClient();
        WebTarget rootUri = client.target("http://localhost:8080/webapp-jaxrs/api").path("/cursos");

        System.out.println("================== por id ===============");
        Curso curso = rootUri.path("/2").request(MediaType.APPLICATION_JSON).get(Curso.class);
        System.out.println(curso);

        // opcion 2
        Response response = rootUri.path("/2").request(MediaType.APPLICATION_JSON).get();
        Curso curso1 = response.readEntity(Curso.class);
        System.out.println(curso1);


        listar(rootUri);

        response = rootUri.request(MediaType.APPLICATION_JSON).get();
        List<Curso> cursos2 = response.readEntity(new GenericType<List<Curso>>(){});
        cursos2.forEach(System.out::println);

        System.out.println("========================== creando =================");
        Curso curso2 = new Curso();
        curso2.setNombre("Angular");
        curso2.setDescripcion("web frameeork");
        curso2.setDuracion(300D);

        Instructor instructor = new Instructor();
        instructor.setId(1L);

        curso2.setInstructor(instructor);

        Entity<Curso> entityHeader = Entity.entity(curso2, MediaType.APPLICATION_JSON);
        curso = rootUri.request(MediaType.APPLICATION_JSON).post(entityHeader, Curso.class);

        System.out.println(curso);

        listar(rootUri);

        System.out.println("============ editando =================");
        Curso cursoEditado = curso;
        cursoEditado.setNombre("Microservicios con spring");
        entityHeader = Entity.entity(cursoEditado, MediaType.APPLICATION_JSON);
        curso = rootUri.path("/"+curso.getId()).request(MediaType.APPLICATION_JSON).put(entityHeader, Curso.class);
        System.out.println(curso);

        listar(rootUri);

        System.out.println("============= eliminando =========");
        rootUri.path("/"+curso.getId()).request().delete();

        listar(rootUri);
    }

    private static void listar(WebTarget rootUri) {
        System.out.println("============== listar ================");
        List<Curso> cursos = rootUri.request(MediaType.APPLICATION_JSON).get(Response.class).readEntity(new GenericType<List<Curso>>(){});
        cursos.forEach(System.out::println);
    }
}
