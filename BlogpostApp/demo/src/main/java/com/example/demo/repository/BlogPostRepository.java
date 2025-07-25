package com.example.demo.repository; 
import com.example.demo.model.BlogPost;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface BlogPostRepository extends JpaRepository<BlogPost, Long> {
    BlogPost findByPostId(Long PostId);
    Optional<BlogPost> findByUserIdAndPostId(Long userId, Long postId);
    List<BlogPost> findByUserId(Long userId);

}
