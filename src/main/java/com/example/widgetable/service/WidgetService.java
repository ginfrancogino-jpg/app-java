package com.example.widgetable.service;

import com.example.widgetable.model.Widget;
import com.example.widgetable.repository.WidgetRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class WidgetService {

    private final WidgetRepository widgetRepository;

    @Autowired
    public WidgetService(WidgetRepository widgetRepository) {
        this.widgetRepository = widgetRepository;
    }

    public List<Widget> getAllWidgets() {
        return widgetRepository.findAll();
    }

    public Optional<Widget> getWidgetById(Long id) {
        return widgetRepository.findById(id);
    }

    public Widget createWidget(Widget widget) {
        return widgetRepository.save(widget);
    }

    public Widget updateWidget(Long id, Widget widgetDetails) {
        Widget widget = widgetRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Widget not found with id " + id));
        widget.setName(widgetDetails.getName());
        widget.setDescription(widgetDetails.getDescription());
        return widgetRepository.save(widget);
    }

    public void deleteWidget(Long id) {
        widgetRepository.deleteById(id);
    }
}