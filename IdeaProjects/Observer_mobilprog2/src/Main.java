public class Main {
    public static void main(String[] args) {
        LiveData liveData = new LiveData();
        ObserverImplementation ObsImp1 = new ObserverImplementation(liveData);
        ObserverImplementation ObsImp2 = new ObserverImplementation(liveData);

        liveData.setDataToStore(1);
        liveData.setDataToStore(2);
        liveData.removeObserver(ObsImp2);
        liveData.setDataToStore(3);


    }
}