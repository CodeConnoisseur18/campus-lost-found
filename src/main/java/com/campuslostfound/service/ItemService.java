package com.campuslostfound.service;
import com.campuslostfound.Item;
import com.campuslostfound.ItemType;
import com.campuslostfound.ItemStatus;
import java.util.*;
public class ItemService {
    private List<Item> items;
    public ItemService()
    {
        items=new ArrayList<>();
    }
    public void reportLostItem(Item item)
    {
        if(item.getType()!=ItemType.LOST)
        {
            System.out.println("Invalid item type!");
            return;
        }
        items.add(item);
        System.out.println("Lost item reported successfully!");
    }
    public void reportFoundItem(Item item)
    {
        if(item.getType()!=ItemType.FOUND)
        {
            System.out.println("Invalid item type!");
            return;
        }
        items.add(item);
        System.out.println("Found item reported successfully!");
    }
    public List<Item> getAllItems()
    {
        return new ArrayList<>(items);
    }
    public List<Item> searchByName(String keyword)
    {
        List<Item> results=new ArrayList<>();
        for(Item item:items)
        {
            if(item.getName().toLowerCase().contains(keyword.toLowerCase()))
            {
                results.add(item);
            }
        }
        return results;
    }
    public boolean updateItemStatus(String itemId,ItemStatus newStatus)
    {
        for(com.campuslostfound.model.Item item : items)
        {
            if(item.getItemId().equals(itemId))
            {
                item.setStatus(newStatus);
                return true;
            }
        }
        return false;
    }
}
