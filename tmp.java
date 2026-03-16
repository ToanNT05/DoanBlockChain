import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Date;

public class BlockchainStudentManagement {

    // ====== CLASS BLOCK ======
    static class Block {

        public String hash;
        public String previousHash;
        public String data;
        public long timeStamp;
        public int nonce;

        public Block(String data, String previousHash) {
            this.data = data;
            this.previousHash = previousHash;
            this.timeStamp = new Date().getTime();
            this.hash = calculateHash();
        }

        public String calculateHash() {
            String input = previousHash + Long.toString(timeStamp) + Integer.toString(nonce) + data;
            return applySha256(input);
        }

        public void mineBlock(int difficulty) {
            String target = new String(new char[difficulty]).replace('\0', '0');

            while(!hash.substring(0, difficulty).equals(target)) {
                nonce++;
                hash = calculateHash();
            }

            System.out.println("Block mined: " + hash);
        }
    }

    // ====== BLOCKCHAIN ======
    public static ArrayList<Block> blockchain = new ArrayList<>();
    public static int difficulty = 3;

    // ====== SHA256 FUNCTION ======
    public static String applySha256(String input) {
        try {

            MessageDigest digest = MessageDigest.getInstance("SHA-256");

            byte[] hash = digest.digest(input.getBytes("UTF-8"));

            StringBuffer hexString = new StringBuffer();

            for (int i = 0; i < hash.length; i++) {
                String hex = Integer.toHexString(0xff & hash[i]);

                if(hex.length() == 1) hexString.append('0');

                hexString.append(hex);
            }

            return hexString.toString();

        } catch(Exception e) {
            throw new RuntimeException(e);
        }
    }

    // ====== MAIN PROGRAM ======
    public static void main(String[] args) {

        System.out.println("===== BLOCKCHAIN QUAN LY SINH VIEN =====");

        Block block1 = new Block(
                "SV001 | Nguyen Van A | GPA: 8.5",
                "0");

        System.out.println("Mining Block 1...");
        block1.mineBlock(difficulty);
        blockchain.add(block1);

        Block block2 = new Block(
                "SV002 | Tran Van B | GPA: 9.0",
                blockchain.get(blockchain.size()-1).hash);

        System.out.println("Mining Block 2...");
        block2.mineBlock(difficulty);
        blockchain.add(block2);

        Block block3 = new Block(
                "SV003 | Le Van C | GPA: 7.8",
                blockchain.get(blockchain.size()-1).hash);

        System.out.println("Mining Block 3...");
        block3.mineBlock(difficulty);
        blockchain.add(block3);

        System.out.println("\n===== DANH SACH BLOCK TRONG BLOCKCHAIN =====");

        for(Block block : blockchain) {

            System.out.println("Data: " + block.data);
            System.out.println("Hash: " + block.hash);
            System.out.println("Previous Hash: " + block.previousHash);
            System.out.println("-----------------------------------");

        }
    }
}