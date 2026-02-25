public class Cau1_1 {
    public static void main(String[] args) {
        String s = "Check... 1 2";
        int max = 0;
        int character = 0;
        int number = 0;
        int epic = 0;
        char[] arr = s.toCharArray();
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] >= 'a' && arr[i] <= 'z') {
                character++;
            }else if(arr[i] >= '0' && arr[i] <= '9') {
                number++;
            }else if(arr[i] >= 'A' && arr[i] <= 'Z') {
                character++;
            }else{
                epic++;
            }
        }
        if (epic > max) {
            max = epic;
        }
        if (number > max) {
            max = number;
        }
        if (character > max) {
            max = character;
        }
        System.out.print(max);
    }
}
