public class CuddlyToy extends pet{
    @Override
    public void grow(){
        size = size + 30;
    }
    @Override
    public void feed(String food){
    hunger= hunger + 30;
    }
    @Override
    public String getHunger(){
        return "baby is "+hunger/100 +"% full";
    }
    @Override
    public String cry(){
        return "cuddlytoy is crying";
    }
    @Override
    public boolean isHungry(){
        return (hunger < 50);
    }
}
