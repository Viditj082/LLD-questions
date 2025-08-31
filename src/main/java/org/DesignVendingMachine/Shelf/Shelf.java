package org.DesignVendingMachine.Shelf;

import lombok.Getter;
import lombok.Setter;
import org.DesignVendingMachine.Product.Product;
import org.DesignVendingMachine.Slot.Slot;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class Shelf {

    private String shelf_id;
    private int capacity;
    private int current_count;
    private List<Slot> slots = new ArrayList<>();

    public Shelf(String shelf_id, int capacity) {
        this.shelf_id = shelf_id;
        this.capacity = capacity;
        this.current_count = 0;
    }

    public boolean isFull() {
        return current_count >= capacity;
    }

    public boolean isEmpty() {
        return current_count == 0;
    }

    public void addProduct(Product product) {
        if (!isFull()) {
            current_count++;
        } else {
            throw new IllegalStateException("Shelf is full");
        }
    }

    public void removeProduct(String slotId) {
        if (!isEmpty()) {
            current_count--;

            for(Slot slot: slots)
            {
                if(slot.getSlotId().equals(slotId))
                {
                    slot.releaseSlot();
                    return;
                }
            }
        } else {
            throw new IllegalStateException("Shelf is empty");
        }



    }



}
