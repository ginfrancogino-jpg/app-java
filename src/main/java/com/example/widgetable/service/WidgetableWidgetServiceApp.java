package com.example.widgetable.service;

import com.example.widgetable.model.WidgetableWidgetApp;
import com.example.widgetable.repository.WidgetableWidgetRepositoryApp;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class WidgetableWidgetServiceApp {

    private final WidgetableWidgetRepositoryApp widgetRepository;

    @Autowired
    public WidgetableWidgetServiceApp(WidgetableWidgetRepositoryApp widgetRepository) {
        this.widgetRepository = widgetRepository;
    }

    public List<WidgetableWidgetApp> getAllWidgets() {
        return widgetRepository.findAll();
    }

    public Optional<WidgetableWidgetApp> getWidgetById(Long id) {
        return widgetRepository.findById(id);
    }

    public WidgetableWidgetApp createWidget(WidgetableWidgetApp widget) {
        return widgetRepository.save(widget);
    }

    public WidgetableWidgetApp updateWidget(Long id, WidgetableWidgetApp widgetDetails) {
        WidgetableWidgetApp widget = widgetRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Widget not found with id " + id));
        widget.setName(widgetDetails.getName());
        widget.setDescription(widgetDetails.getDescription());
        return widgetRepository.save(widget);
    }

    public void deleteWidget(Long id) {
        widgetRepository.deleteById(id);
    }
}