package org.DesignVendingMachine;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.DesignVendingMachine.Product.Product;
import org.DesignVendingMachine.Shelf.Shelf;
import org.DesignVendingMachine.Slot.Slot;

import java.util.List;

@AllArgsConstructor
@Getter
@Setter
public class VendingMachine {

    private String machineId;

    private List<Shelf> shelfs;

    public Boolean addProduct(String shelfId, String slotId, Product product)
    {
        for(Shelf shelf: shelfs)
        {
            if(shelf.getShelf_id().equals(shelfId))
            {
                for(Slot slot: shelf.getSlots())
                {
                    if(slot.getSlotId().equals(slotId))
                    {
                        if(slot.isSlotEmpty())
                        {
                            slot.occupySlot(product);
                            shelf.addProduct(product);
                            return true;
                        }
                        else
                        {
                            throw new IllegalStateException("Slot is already occupied");
                        }
                    }
                }
                throw new IllegalArgumentException("Slot not found");
            }
        }
        throw new IllegalArgumentException("Shelf not found");
    }

    public Boolean executeInstruction(Instruction instruction)
    {
        String shelfId = String.valueOf(Integer.parseInt(instruction.getInstructionId())/4);
        String slotId = String.valueOf(Integer.parseInt(instruction.getInstructionId())%4);
        for(Shelf shelf: shelfs)
        {
            if(shelf.getShelf_id().equals(shelfId))
            {
                for(Slot slot: shelf.getSlots())
                {
                    if(slot.getSlotId().equals(slotId))
                    {
                        if(!slot.isSlotEmpty())
                        {
                            Product product = slot.getHeldProduct();
                            if(instruction.getPayment() >= product.getPrice())
                            {
                                shelf.removeProduct(slotId);
                                return true;
                            }
                            else
                            {
                                throw new IllegalStateException("Insufficient payment");
                            }
                        }
                        else
                        {
                            throw new IllegalStateException("Slot is empty");
                        }
                    }
                }
                throw new IllegalArgumentException("Slot not found");
            }
        }

        return false;
    }
}
