package panels.suportcomp;

public class SupportMethod {
    public static String getChoseong(String rawString) {
        String[] chs = { 
            "ㄱ", "ㄲ", "ㄴ", "ㄷ", "ㄸ", 
            "ㄹ", "ㅁ", "ㅂ", "ㅃ", "ㅅ", 
            "ㅆ", "ㅇ", "ㅈ", "ㅉ", "ㅊ", 
            "ㅋ", "ㅌ", "ㅍ", "ㅎ" 
        };
        StringBuilder Choseong = new StringBuilder();
        char c;
        for (int i = 0; i < rawString.length(); i++) {
            char chName = rawString.charAt(i);
            if(chName >= (int)'가' && chName <= (int)'힣') {
                int uniVal = chName - 0xAC00;
                int cho = ((uniVal - (uniVal % 28))/28)/21;

                Choseong.append(chs[cho]);
            }
            else
                Choseong.append(chName);
        }
        return Choseong.toString();
    }
}