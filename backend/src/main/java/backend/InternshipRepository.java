package backend;

import org.springframework.data.mongodb.repository.MongoRepository;

public interface InternshipRepository extends MongoRepository<Internship, String> {
}