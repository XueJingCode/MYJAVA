package Apple;

public class IPhone16ProMax implements IPhone {
    @Override
    public void autoFocus() {
        System.out.println("IPhone16ProMax自动对焦");
    }

    @Override
    public void connectWifi() {
        System.out.println("IPhone16ProMax连接wifi");
    }
    @Override
    public void call() {
        System.out.println("IPhone16ProMax打电话");
    }
}
