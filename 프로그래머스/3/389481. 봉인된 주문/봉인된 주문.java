import java.util.*;

class Solution {
    public String solution(long n, String[] bans) {
        long[] arr = new long[bans.length];

        // 1. 삭제된 주문을 숫자로 변환
        for(int i = 0; i < bans.length; i++){
            arr[i] = toNumber(bans[i]);
        }

        // 2. 오름차순 정렬
        Arrays.sort(arr);

        // 3. 삭제된 주문만큼 n 보정
        for(long num : arr){
            if(num <= n){
                n++;
            }else{
                break;
            }
        }

        // 4. 숫자를 문자열로 변환
        return toString(n);
    }

    public long toNumber(String s){
        char[] ss = s.toCharArray();
        long num = 0;
        long power = 1;

        for(int i = ss.length-1; i >= 0; i--){
            num += (ss[i] - 'a' + 1) * power;
            power *= 26;
        }

        return num;
    }

    public String toString(long num){
        StringBuilder sb = new StringBuilder();

        while(num > 0){
            num--;

            char c = (char)('a' + num % 26);
            sb.append(c);

            num /= 26;
        }

        return sb.reverse().toString();
    }
}