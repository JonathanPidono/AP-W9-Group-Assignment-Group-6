package week9driver;

import java.util.ArrayList;

public class MedalRepository<T extends CoreMedal> {

    private ArrayList<T> items = new ArrayList<>();

    public void addMedal(T item) {
        items.add(item);
    }

    public T findByName(String name) {
        for (int i = 0; i < items.size(); i++) {
            if (items.get(i).getName().equalsIgnoreCase(name)) {
                return items.get(i);
            }
        }
        return null;
    }

    public ArrayList<T> findBySlot(CoreMedal.SlotType slotType) {
        ArrayList<T> result = new ArrayList<>();
        for (int i = 0; i < items.size(); i++) {
            if (items.get(i).getSlotType() == slotType) {
                result.add(items.get(i));
            }
        }
        return result;
    }

    public ArrayList<T> getAllMedals() {
        return items;
    }
}