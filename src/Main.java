import java.util.ArrayList;
import java.util.List;

class Main{
    public static void main() {
        List<Block> BlockChain = new ArrayList<>();

        System.out.println("First Block details...");
        String[] initVal1 = {"Raju had 100 rupees","Sam had 500 rupees","Baburao had 200 rupees"};
        Block block1 = new Block(initVal1,0);
        BlockChain.add(block1);
        System.out.println("PrevHash:"+block1.getPrevHash());
        System.out.println("CurrentHash:"+block1.getBlockHash());

        System.out.println("Second block details....");
        String[] initVal2 = {"Maru had 150 rupees","Pakia had 250 rupees"};
        Block block2 = new Block(initVal2, block1.getBlockHash());
        BlockChain.add(block2);
        System.out.println("PrevHash:"+block2.getPrevHash());
        System.out.println("CurrentHash:"+block2.getBlockHash());
    }
}
