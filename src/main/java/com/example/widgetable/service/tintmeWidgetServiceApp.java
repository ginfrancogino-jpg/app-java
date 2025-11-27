package com.example.widgetable.service;

import com.example.widgetable.model.tintmeWidgetApp;
import com.example.widgetable.repository.tintmeWidgetRepositoryApp;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class tintmeWidgetServiceApp {

    private final tintmeWidgetRepositoryApp widgetRepository;

    @Autowired
    public tintmeWidgetServiceApp(tintmeWidgetRepositoryApp widgetRepository) {
        this.widgetRepository = widgetRepository;
    }

    public List<tintmeWidgetApp> getAllWidgets() {
        return widgetRepository.findAll();
    }

    public Optional<tintmeWidgetApp> getWidgetById(Long id) {
        return widgetRepository.findById(id);
    }

    public tintmeWidgetApp createWidget(tintmeWidgetApp widget) {
        return widgetRepository.save(widget);
    }

    public tintmeWidgetApp updateWidget(Long id, tintmeWidgetApp widgetDetails) {
        tintmeWidgetApp widget = widgetRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Widget not found with id " + id));
        widget.setName(widgetDetails.getName());
        widget.setDescription(widgetDetails.getDescription());
        return widgetRepository.save(widget);
    }

    public void deleteWidget(Long id) {
        widgetRepository.deleteById(id);
    }
}