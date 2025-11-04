package com.example.axlie.taskmgr;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Task {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  long id;
  String title;
  String descr;
  boolean done;

    public Task(long id, String title, String descr, boolean done) {
        this.id = id;
        this.title = title;
        this.descr = descr;
        this.done = done;
    }

    public Task() {}

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescr() {
        return descr;
    }

    public void setDescr(String descr) {
        this.descr = descr;
    }

    public boolean isDone() {
        return done;
    }

    public void setDone(boolean done) {
        this.done = done;
    }
    @Override
    public String toString() {
        return "task: title " + title + ", descr " + descr + ", done " + done + "\n";
    }
}


