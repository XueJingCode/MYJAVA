package Apple;

public class Demo03 {
    public static void main(String[] args) {
        IPhone16ProMax ip16pm = new IPhone16ProMax();
        ip16pm.autoFocus();
        ip16pm.connectWifi();
        ip16pm.call();

        IPadAir2025 ipa2025 = new IPadAir2025();
        ipa2025.useKeyboard();
        ipa2025.autoFocus();
        ipa2025.connectWifi();
        ipa2025.call();
        ipa2025.usePencil();
    }
}
