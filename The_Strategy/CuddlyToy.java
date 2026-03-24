public class CuddlyToy extends pet{
    final int ADULT_SIZE = 70;
    @Override
    public void grow(){
        size = size + 0;
    }
    @Override
    public void feed(String food){
    hunger= hunger + 0;
    }
    @Override
    public String getHunger(){
        return "baby is full";
    }
    @Override
    public String cry(){
        return "cuddlytoy is squeaks";
    }
    @Override
    public boolean isHungry(){
        return false;
    }
}
