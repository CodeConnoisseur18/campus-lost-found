package com.campuslostfound.service;
import com.campuslostfound.model.Item;
import com.campuslostfound.model.ItemType;
import com.campuslostfound.model.ItemStatus;
import java.util.*;
public class MatchService {
    public List<Item> findMatches(Item target,List<Item> allItems)
    {
        List<Item> matches=new ArrayList<>();
        for(Item item : allItems)
        {
            if(item.getItemId().equals(target.getItemId()))
                continue;
            if(item.getType() == target.getType())
                continue;
            if(item.getStatus() != ItemStatus.ACTIVE)
                continue;
            if(item.getCategory().equalsIgnoreCase(target.getCategory()) && item.getName().equalsIgnoreCase(target.getName()) && item.getLocation().equalsIgnoreCase(target.getLocation))
                matches.add(item);
        }
        return matches;
    }
}
