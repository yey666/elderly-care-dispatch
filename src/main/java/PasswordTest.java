import cn.hutool.crypto.digest.BCrypt;

public class PasswordTest {
    public static void main(String[] args) {
        // 生成密文
        String hash = BCrypt.hashpw("123456", BCrypt.gensalt());
        System.out.println("复制这行密文：" + hash);
    }
}