package com.example.codeandcoffee.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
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
    private final MutableLiveData<List<Coffee>> coffeeList = new MutableLiveData<>();
    private final MutableLiveData<String> currentFilter = new MutableLiveData<>("");

    public CoffeeMenuViewModel() {
        repository = CoffeeRepository.getInstance();
        // Initialize with all coffees
        coffeeList.setValue(repository.getAllCoffees().getValue());
    }

    public LiveData<List<Coffee>> getCoffeeList() {
        return repository.getAllCoffees();
    }

    public LiveData<String> getCurrentFilter() {
        return currentFilter;
    }

    public void filterByCategory(String category) {
        currentFilter.setValue(category);
        repository.filterCoffees(category);
    }

    public void clearFilter() {
        currentFilter.setValue("");
        repository.filterCoffees(null);
    }

    public int getCartItemCount() {
        return repository.getCartItemCount();
    }
}
