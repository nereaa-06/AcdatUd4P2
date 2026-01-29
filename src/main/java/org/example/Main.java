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


            Document doc = new Document("titulo", "Ejemplo")
                    .append("anyo", 2026)
                    .append("publicado", true);

            col.insertOne(doc);

        } catch (Exception e) {
            System.out.println("Error en la conexión o inserción");
            e.printStackTrace();
        }


    }
}