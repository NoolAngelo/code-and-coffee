package com.example.codeandcoffee.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;

import com.example.codeandcoffee.model.Coffee;
import com.example.codeandcoffee.repository.CoffeeRepository;

import java.util.List;

/**
 * ViewModel for the Coffee Menu screen.
 * Manages coffee list data and filtering.
 */
public class CoffeeMenuViewModel extends ViewModel {
    
    private final CoffeeRepository repository;

    public CoffeeMenuViewModel() {
        repository = CoffeeRepository.getInstance();
    }

    public LiveData<List<Coffee>> getCoffeeList() {
        return repository.getAllCoffees();
    }

    public void filterByCategory(String category) {
        repository.filterCoffees(category);
    }

    public void clearFilter() {
        repository.filterCoffees(null);
    }
}
