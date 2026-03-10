package Apple;

public interface IWifi {
    void connectWifi();
}

interface IPencil{
    void usePencil();
}

interface ICamera{
    void autoFocus();
}

interface IPhone extends IWifi,ICamera{
    void call();
}

interface IPad extends IPencil,ICamera,IPhone {
    void useKeyboard();
}