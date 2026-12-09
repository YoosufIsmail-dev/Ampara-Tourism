package com.ampara.tourism.repository;

import com.ampara.tourism.entity.FoodOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface FoodOrderRepository extends JpaRepository<FoodOrder, Long> {
    
    // ⭐ புதிதாகச் சேர்க்கப்பட்டது: Lazy Loading எரரை தவிர்க்க
    @Query("SELECT f FROM FoodOrder f LEFT JOIN FETCH f.foodItem ORDER BY f.id DESC")
    List<FoodOrder> findAllWithFoodItem();
}