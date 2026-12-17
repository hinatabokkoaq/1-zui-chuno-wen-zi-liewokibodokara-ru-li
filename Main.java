import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            // 1) 最初の文字列をキーボードから入力しString型の変数str1に代入する
            String str1 = sc.nextLine();

            // 2) 2つ目の文字列をキーボードから入力しString型の変数str2に代入する
            String str2 = sc.nextLine();

            // 3) 文字列 str1 の中で最後に現れる、文字列 str2 と同じ部分を探し、その開始位置を変数posに代入
            int pos = str1.lastIndexOf(str2);
            if (pos == -1) {
                System.out.println("文字列 str1 の中に str2 が見つかりませんでした。");
                return;
            }

            // 4) 書き換え可能な文字列(sb)を作成し、str1の最初からposの前までの文字列を小文字に変換した文字列で初期化する
            StringBuilder sb = new StringBuilder(str1.substring(0, pos).toLowerCase());

            // 5) sb に、str2 を大文字に変換した文字列を追加する
            sb.append(str2.toUpperCase());

            // 6) sbを表示する
            System.out.println(sb);
        }
    }
}
