package jp.co.metateam.training;

public class Training {
    public static void main(String[] args) {
        // 問1
     int pastweight = 10;
     int presentweight = 30;
     int increase=presentweight - pastweight;
     System.out.println(increase);
        // 問2
     int n =50;
     int m =3;
     int p =10;
     int result = n-(m*p);
     System.out.println(result);
        // 問3
     String[] words = {"book", "pen", "car", "computer"};
     int max = words [0].length(); //自分で基準決め
     int min = words[0].length();
     int variation = 0;//ゴールこれ

     for(int i = 1; i< words.length(); i++){//比較ループ 計算
        int num = words[i].length();//整理するための一時的なbox
        if(num > max) max = num;
        if(num < min) min = num;
     }
     variation = max - min;//ばらつき引き算
     System.out.println(variation);
}
