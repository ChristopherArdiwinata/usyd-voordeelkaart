package dg0;

import com.adyen.threeds2.R;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes6.dex */
public class a {
    public static int a(BigInteger bigInteger) {
        return b(bigInteger.bitLength());
    }

    public static int b(int i11) {
        if (i11 < 2048) {
            return i11 >= 1024 ? 80 : 20;
        }
        if (i11 < 3072) {
            return R.styleable.AppCompatTheme_toolbarNavigationButtonStyle;
        }
        if (i11 >= 7680) {
            return i11 >= 15360 ? 256 : 192;
        }
        return 128;
    }
}
