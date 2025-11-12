package com.breadhardit.travelagencykata;

import lombok.Value;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j
public class StructuralPatternExercices {
    /*
     * We have a calories-counter API. The users can ask how much calories food have.
     * User can ask for a list of items. And this item's can be dishes or ingredients.
     * A dish has a list of ingredients, and each ingredient has calories.
     * Te number of calories to return in a query is the summary of the calories of
     * the elements queried
     */
    public static class Menu{
        static List<Eateable> menu;

        public Menu(List<Eateable> menu) {
            this.menu = menu;
        }
    }

    public interface Eateable{
        Long getCalories();
    }

    @Value
    public class Food implements Eateable{
        String name;
        Long caloresPer100g;
        Long weight;
        public Long getCalories() {
            return caloresPer100g * weight;
        }

        public Food(String name, Long caloresPer100g, Long weight) {
            this.name = name;
            this.caloresPer100g = caloresPer100g;
            this.weight = weight;
        }

        public Long getCaloresPer100g(){
            return caloresPer100g;
        }

    }
    @Value
    public static class Dish implements Eateable{
        String name;
        List<Food> foodList;

        public Dish(String name, List<Food> foodList) {
            this.name = name;
            this.foodList = foodList;
        }

        public void addIngredient(Food food) {
            this.foodList.add(food);
        }
        // Returns the calories of the dish as the sum of calories of each Food
        public Long getCalories() {
            return this.foodList.stream().collect(Collectors.summarizingLong(Food::getCalories)).getSum();
        }
    }
    public Long getCalores() {
        /* TODO
         * Refactor classes and codify a method which returns the sum of calories of a Menu.
         * A menu can is a list of Dishes, or individuals Food, see following example
         * Use the proper structural pattern
         */
        Long calories=0L;
        for(Eateable eateable : Menu.menu){
            calories+=eateable.getCalories();
        }
        return calories;
    }
    @Test
    public void testCalories() {
        Food potato = new Food("POTATO", 80L, 300L);
        Food bread = new Food("BREAD", 320L, 100L);
        Food tomato = new Food("TOMATO", 85L, 50L);
        Food burger = new Food("BURGER", 340L, 120L);
        Food lettuce = new Food("LETTUCE", 16L, 120L);
        Food apple = new Food("APPLE", 34L, 180L);
        Food ketchup = new Food("KETCHUP", 180L, 15L);
        Food beer = new Food("BEER", 80L, 330L);
        Dish completeBuger = new Dish("COMPLETE BURGER", List.of(potato, bread, burger));
        Dish greenSalad = new Dish("GREEN SALAD", List.of(lettuce, tomato));
        List<Object> menu = List.of(greenSalad, completeBuger, ketchup, apple);
        System.out.println("Calories:"+ getCalores());
        //log.info("Calories: {}", getCalores());
    }
}
