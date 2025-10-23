package com.karesova.shopping.item;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class ShoppingCart {
    private List<Item> items = new ArrayList<>();
    private String owner;

    public ShoppingCart(String owner){
        this.owner = owner;
    }

    public void addItem(Item item){
        items.add(item);
    }

    public Item getItem(int index){
        return items.get(index);
    }


    public List<Item> getAllItems(){
        return new ArrayList<>(items); //tímto new ArrayList mu dám kopii a neovlivní můj seznam - jinak bych nepoznala
        //co kdo měnil apod
    }

    public void sortItems(){
        items.sort(Comparator.comparing(Item :: getDescription));//aby věděl dle čeho řadit
    }

    public void sortItems(Comparator<Item> comparator){
        //items.sort(comparator); --> toto by bylo kdybych neměla Comparable v items
        items.sort(null);
    }

    @Override
    public String toString(){
        return "Košík zákazníka: " + owner + ":\n" + items;
    }
}
