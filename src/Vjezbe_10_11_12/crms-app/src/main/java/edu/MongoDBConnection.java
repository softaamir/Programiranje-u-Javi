package edu;

import com.mongodb.ConnectionString;
import com.mongodb.MongoClientSettings;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;
import org.bson.codecs.pojo.PojoCodecProvider;

import static org.bson.codecs.configuration.CodecRegistries.*;

public final class MongoDBConnection {
    private static MongoClient client;
    private static MongoDatabase database;

    static {
        Runtime.getRuntime().addShutdownHook(new Thread(MongoDBConnection::closeConnection));
    }

    private MongoDBConnection() {}

    public static synchronized MongoDatabase getDatabase() {
        if (client == null) {
            String uri = System.getProperty("crms.uri", "mongodb://localhost:27017");
            MongoClientSettings settings = MongoClientSettings.builder()
                    .applyConnectionString(new ConnectionString(uri))
                    .codecRegistry(fromRegistries(MongoClientSettings.getDefaultCodecRegistry(),
                            fromProviders(PojoCodecProvider.builder().automatic(true).build())))
                    .build();
            client = MongoClients.create(settings);
            database = client.getDatabase("CRMS_Database");
        }
        return database;
    }

    public static synchronized void closeConnection() {
        if (client != null) {
            client.close();
            client = null;
            database = null;
        }
    }
}
