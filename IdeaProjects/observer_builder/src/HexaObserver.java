public class HexaObserver implements Observer{

    @Override
    public void update(String state) {
        int data = Integer.parseInt(state);
        System.out.println(Integer.toHexString(data));
    }
}
