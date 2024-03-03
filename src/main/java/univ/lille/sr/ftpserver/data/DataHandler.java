package univ.lille.sr.ftpserver.data;

public class DataHandler {
    private ADataMod dataMod;
    private String fileNamePathToSend;
    private byte[] data_to_send;

    public byte[] getDataToSend() {
        return this.data_to_send;
    }

    public void setDataToSend(byte[] data_to_send) {
        this.data_to_send = data_to_send;
    }

    public ADataMod getDataMod() {
        return this.dataMod;
    }

    public void setDataMod(ADataMod dataModSend) {
        this.dataMod = dataModSend;
    }

    public void setFileNamePathToSend(String fileNamePathToSend) {
        this.fileNamePathToSend = fileNamePathToSend;
    }

    public String getFileNamePathToSend() {
        return this.fileNamePathToSend;
    }
}
