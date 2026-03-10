package Apple;

public class IPadAir2025 implements IPad {
    @Override
    public void useKeyboard() {
        System.out.println("IPadAir2025使用键盘");
    }

    @Override
    public void autoFocus() {
        System.out.println("IPadAir2025自动对焦");
    }

    @Override
    public void connectWifi() {
        System.out.println("IPadAir2025连接wifi");
    }

    @Override
    public void call() {
        System.out.println("IPadAir2025打电话");
    }

    @Override
    public void usePencil() {
        System.out.println("IPadAir2025使用铅笔");
    }
}
