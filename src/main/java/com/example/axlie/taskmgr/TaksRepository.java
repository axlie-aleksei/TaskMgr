package com.example.axlie.taskmgr;

import org.springframework.data.jpa.repository.JpaRepository;

public interface TaksRepository extends JpaRepository<Task, Long> {
}
