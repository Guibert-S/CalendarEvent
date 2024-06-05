package com.example.calendarevent.repository;

import com.example.calendarevent.model.SportCalendarEvent;
import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;


@Repository
public interface SportCalendarRepository extends JpaRepository<SportCalendarEvent, Long> {

    @Query("SELECT sce FROM SportCalendarEvent sce WHERE sce.date = ?1")
    List<SportCalendarEvent> findByDate(Date date);

    @Query("SELECT sce FROM SportCalendarEvent sce WHERE sce.siteId= ?1")
    List<SportCalendarEvent> findBySiteId(String siteId);
}
