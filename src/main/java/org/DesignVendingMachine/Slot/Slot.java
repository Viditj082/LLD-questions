package org.DesignVendingMachine.Slot;

import lombok.Getter;
import lombok.Setter;
import org.DesignVendingMachine.Product.Product;

@Getter
@Setter
public class Slot {

    private String slotId;
    private Boolean empty;
    private Product heldProduct;

    public Slot(String slotId) {
        this.slotId = slotId;
        this.empty = true;
        this.heldProduct = null;
    }

    public Boolean isSlotEmpty(){
        return this.empty;
    }
    public void occupySlot(Product product){
        if(!this.empty){
            throw new IllegalStateException("Slot is already occupied");
        }
        this.heldProduct = product;
        this.empty = false;
    }

    public void releaseSlot()
    {
        if(this.empty){
            throw new IllegalStateException("Slot is already empty");
        }
        this.heldProduct = null;
        this.empty = true;
    }

}
