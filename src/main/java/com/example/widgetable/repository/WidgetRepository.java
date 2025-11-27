package com.example.widgetable.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.widgetable.model.Widget;

public interface WidgetRepository extends JpaRepository<Widget, Long> {
}