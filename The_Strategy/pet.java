public class pet {
    public int hunger;
    public int size;
    public boolean canGrow(){
        return (size < 50);
    }
    public String cry(){
        return "baby is crying";
    }
    public String describe(){
        return "baby is at the size: " + size;
    }
    public void feed(String food){
    hunger= hunger + 20;
    }
    public String getHunger(){
        return "baby is "+hunger/100 +"% full";
    }
    public void grow(){
        size = size + 20;
    }
    protected boolean isGrown(){
        return (size > 50);
    }
    public boolean isHungry(){
        return (hunger < 40);
    }
    public void timePasses(){
        hunger = hunger -20;

    }
    public String toString(){
        return "this is baby";
    }
}
