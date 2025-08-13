import cn.hutool.core.util.HexUtil;



public class SM4Test {
    public static void main(String[] args) {
        // key必须是16位
        byte[] key = "1234567887654321".getBytes();//128bit(16byte)
        byte[] plaintext = "123456781234567812345678123456781234567812345678".getBytes();//128bit(16byte)


        SM4 sm4_t = new SM4(key);
        byte[] ciphertext_t = sm4_t.encrypt(plaintext);//自己写的函数加密结果
        System.out.println("自己写的函数加密结果\t" + new String(HexUtil.encodeHex(ciphertext_t)));
        //e863652f50ad5ed9fcc038b25deb0710

        byte[] res = sm4_t.decrypt(ciphertext_t);
        System.out.println("解密后的结果\t\t\t" + new String(res) );
        //true

        //byte[] padding = sm4_t.encrypt(HexUtil.decodeHex("10101010101010101010101010101010"));
        //System.out.println("填充位数据加密结果\t\t" + new String(HexUtil.encodeHex(padding)));
        //1db94f833e5b4cf024c8f8d61d70d48c
    }
}
