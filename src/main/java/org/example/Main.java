package org.example;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;


public class Main {
    public static void main(String[] args) {

        String uri = "mongodb+srv://admin:admin@mongodb.42ucwxo.mongodb.net/MongoDB?retryWrites=true&w=majority";
        ;


        try (MongoClient client = MongoClients.create(uri)) {
            System.out.println("Conexión Sucesfully");

            MongoDatabase db = client.getDatabase("MongoDB");

            MongoCollection<Document> col = db.getCollection("tutorial");

            System.out.println("--- Consulta antes de insertar ---");
            for (Document doc : col.find()) {
                System.out.println("Título: " + doc.getString("titulo") + " | Año: " + doc.getInteger("anyo"));
            }

            Document doc = new Document("titulo", "Ejemplo")
                    .append("anyo", 2026)
                    .append("publicado", true);
            col.insertOne(doc);

            System.out.println("\n--- Consulta después de insertar ---");
            for (Document d2 : col.find(new Document("publicado", true))) {
                System.out.println(d2.toJson());
            }

        } catch (Exception e) {
            System.out.println("Error en la conexión o inserción");
            e.printStackTrace();
        }


    }
}