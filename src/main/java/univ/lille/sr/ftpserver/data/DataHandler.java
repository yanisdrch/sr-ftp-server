package univ.lille.sr.ftpserver.data;

public class DataHandler {
    private byte[] data_to_send;

    public byte[] getDataToSend() {
        return this.data_to_send;
    }

    public void setDataToSend(byte[] data_to_send) {
        this.data_to_send = data_to_send;
    }
}
