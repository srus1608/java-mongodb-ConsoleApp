package com.cisco.dao;

import java.util.ArrayList;
import java.util.List;

import org.bson.types.ObjectId;

import com.cisco.beans.Profile;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Updates;
import com.mongodb.client.result.DeleteResult;
import com.mongodb.client.result.InsertOneResult;
import com.mongodb.client.result.UpdateResult;

public class ProfileDAOImpl {
	// save, findAll, findById, updateById, deleteById
	// findById that accepts the _id and returns the Profile
	public Profile findById(ObjectId id) {
		MongoCollection<Profile> collection = MongoDBUtil.getDatabase().getCollection("profiles", Profile.class);
		Profile profile = collection.find(Filters.eq("_id", id)).first();
		return profile;
	}
	public Profile save(Profile profile) {
		MongoCollection<Profile> collection = MongoDBUtil.getDatabase().getCollection("profiles", Profile.class);
		InsertOneResult result = collection.insertOne(profile);
		ObjectId insertedId = result.getInsertedId().asObjectId().getValue();
		return findById(insertedId);
	}
	
    public List<Profile> findAll() {
        MongoCollection<Profile> collection = MongoDBUtil.getDatabase().getCollection("profiles", Profile.class);
        List<Profile> list = new ArrayList<>();
        for (Profile p : collection.find()) {
            list.add(p);
        }
        return list;
    }

   
    public boolean updateById(ObjectId id, long newPhone) {
        MongoCollection<Profile> collection = MongoDBUtil.getDatabase().getCollection("profiles", Profile.class);
        UpdateResult result = collection.updateOne(Filters.eq("_id", id), Updates.set("phone", newPhone));
        return result.getModifiedCount() > 0;
    }

   
    public boolean deleteById(ObjectId id) {
        MongoCollection<Profile> collection = MongoDBUtil.getDatabase().getCollection("profiles", Profile.class);
        DeleteResult result = collection.deleteOne(Filters.eq("_id", id));
        return result.getDeletedCount() > 0;
    }

	
}
















//package com.cisco.dao;
//
//import org.bson.types.ObjectId;
//
//import com.cisco.beans.Profile;
//import com.mongodb.client.MongoCollection;
//import com.mongodb.client.model.Filters;
//import com.mongodb.client.result.InsertOneResult;
//
//public class ProfileDAOImpl {
//	// save, findAll, findById, updateById, deleteById
//	// findById that accepts the _id and returns the Profile
//	public Profile findById(ObjectId id) {
//		MongoCollection<Profile> collection = MongoDBUtil.getDatabase().getCollection("profile", Profile.class);
//		Profile profile = collection.find(Filters.eq("_id", id)).first();
//		return profile;
//	}
//	public Profile save(Profile profile) {
//		MongoCollection<Profile> collection = MongoDBUtil.getDatabase().getCollection("profile", Profile.class);
//		InsertOneResult result = collection.insertOne(profile);
//		ObjectId insertedId = result.getInsertedId().asObjectId().getValue();
//		return findById(insertedId);
//	}
//}