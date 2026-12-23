package edu.repository;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.IndexOptions;
import com.mongodb.client.model.Indexes;
import edu.MongoDBConnection;
import org.bson.conversions.Bson;
import org.bson.types.ObjectId;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static com.mongodb.client.model.Filters.eq;

public abstract class BaseRepository<T> {
    protected final MongoDatabase database;
    protected final MongoCollection<T> collection;

    protected BaseRepository(String collectionName, Class<T> type) {
        database = MongoDBConnection.getDatabase();
        collection = database.getCollection(collectionName, type);
    }

    protected void uniqueIndex(String field) {
        collection.createIndex(Indexes.ascending(field), new IndexOptions().unique(true));
    }

    public void save(T entity) {
        collection.insertOne(entity);
    }

    public Optional<T> findById(ObjectId id) {
        return findOneByField("_id", id);
    }

    public List<T> findAll() {
        return collection.find().into(new ArrayList<>());
    }

    public boolean update(ObjectId id, Bson updates) {
        return collection.updateOne(eq("_id", id), updates).getMatchedCount() == 1;
    }

    public boolean replace(ObjectId id, T entity) {
        return collection.replaceOne(eq("_id", id), entity).getMatchedCount() == 1;
    }

    public boolean deleteById(ObjectId id) {
        return collection.deleteOne(eq("_id", id)).getDeletedCount() == 1;
    }

    public Optional<T> findOneByField(String field, Object value) {
        return Optional.ofNullable(collection.find(eq(field, value)).first());
    }

    public List<T> findByField(String field, Object value) {
        return collection.find(eq(field, value)).into(new ArrayList<>());
    }
}
