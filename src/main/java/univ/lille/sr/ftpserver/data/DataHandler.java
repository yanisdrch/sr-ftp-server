package univ.lille.sr.ftpserver.data;

public class DataHandler {
    private ADataMod dataMod;
    private String fileNamePathToSend;
    private String fileNamePathToReceive;
    private byte[] data_to_send;
    private byte[] data_to_receive;

    public byte[] getDataToSend() {
        return this.data_to_send;
    }

    public byte[] getDataToReceive() {
        return this.data_to_receive;
    }

    public void setDataToSend(byte[] data_to_send) {
        this.data_to_send = data_to_send;
    }

    public void setDataToReceive(byte[] data_to_receive) {
        this.data_to_receive = data_to_receive;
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

    public void setFileNamePathToReceive(String fileNamePathToReceive) {
        this.fileNamePathToReceive = fileNamePathToReceive;
    }

    public String getFileNamePathToReceive() {
        return this.fileNamePathToReceive;
    }

    public String getFileNamePathToSend() {
        return this.fileNamePathToSend;
    }

    
}
