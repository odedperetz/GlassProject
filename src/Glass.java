
public class Glass {

    // מחלקה "כוס" תכונות: גודל(תכולה), חומר , יש/אין ידית , צבע , כמות נוכחית

    private int capacity;
    private int currentAmount;
    private String color;
    private String material;
    private boolean hasHandle;

    // בנאי , פעולה בונה

    public Glass ( int capacity , String color , String material , boolean hasHandle) {
        this.capacity = capacity;
        this.material = material;
        this.color = color;
        this.hasHandle = hasHandle;
        this.currentAmount = 0;
    }

    /*
    קיצור בתכנת אינטליג'יי
    right click -> Generate -> Getter/Setter -> select all (ctrl a) -> ok
     */

    // getters גטים פעולות מאחזרות


    public int getCapacity() {
        return capacity;
    }

    public int getCurrentAmount() {
        return currentAmount;
    }

    public String getColor() {
        return color;
    }

    public String getMaterial() {
        return material;
    }

    public boolean hasHandle() {
        return hasHandle;
    }

    // setters סטים פעולות קובעות


    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public void setCurrentAmount(int currentAmount) {
        this.currentAmount = currentAmount;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public void setMaterial(String material) {
        this.material = material;
    }

    public void setHasHandle(boolean hasHandle) {
        this.hasHandle = hasHandle;
    }

    public boolean equal(Glass other)
    {
        if (this.color.equals(other.color))
            return true;
        return false;

    }



}
