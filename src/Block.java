import java.util.Arrays;

public class Block {
    private String[] transactions;
    private int blockHash;
    private int prevHash;

    public Block(String[] transactions,int prevHash){
        super();
        this.transactions=transactions;
        this.prevHash=prevHash;
        this.blockHash = Arrays.hashCode(new int[]{Arrays.hashCode(this.transactions),this.prevHash});
    }

    public String[] getTransactions() {
        return transactions;
    }

    public void setTransactions(String[] transactions) {
        this.transactions = transactions;
    }

    public int getBlockHash() {
        return blockHash;
    }

    public void setBlockHash(int blockHash) {
        this.blockHash = blockHash;
    }

    public int getPrevHash() {
        return prevHash;
    }

    public void setPrevHash(int prevHash) {
        this.prevHash = prevHash;
    }
}
