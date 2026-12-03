    package com.example.crud.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PutMapping;
import com.example.crud.model.FoodModel;

@RestController 
@CrossOrigin ("*")
public class FoodController {
    
    public static ArrayList<FoodModel> food= new ArrayList<>();
  public FoodController(){


   
   food.add(new FoodModel(1L, "Pizza", "Cheese Pizza", 200));
    food.add(new FoodModel(2L, "Burger", "Cheese Burger", 100));
  }



    @GetMapping ("/api/food")
    public List<FoodModel> getFood()
    {
        return food;

    }


    @PostMapping ("/api/food")
    public String addFood(@RequestBody FoodModel foodModel)
    {
        food.add(foodModel);

        return "food succesfull post";
    }


    @PutMapping ("/api/food/{id}")
    public String updateFood(@PathVariable Long id ,@RequestBody FoodModel updateFood)
    {


        for(FoodModel f : food){
            if(f.getId().equals(id)){
                f.setName(updateFood.getName());
                f.setDesc(updateFood.getDesc());
                f.setPrice(updateFood.getPrice());

                return "food update successfully";
            }
        }

        return "food not found";


    }


    @DeleteMapping ("/api/food/{id}")
    public String deleteFood(@PathVariable Long id){

        for(FoodModel f: food)
        {
            if(f.getId().equals(id)){
                food.remove(f);
                return "food delete succesfully";
            }
            
        }
        return "food not found";
    }

}
