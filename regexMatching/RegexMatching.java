package regexMatching;

import java.util.regex.Pattern;

public class RegexMatching {

    public boolean isMatch(String s, String p) {
        return Pattern.compile(p).matcher(s).matches();
    }

}
