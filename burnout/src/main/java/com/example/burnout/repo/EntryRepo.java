package com.example.burnout.repo;

import com.example.burnout.entity.Entry;
import com.example.burnout.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface EntryRepo extends JpaRepository<Entry, Long> {
    List<Entry> findByUser(User user);
}