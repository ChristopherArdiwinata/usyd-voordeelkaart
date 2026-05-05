package fh;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import x60.r;

/* JADX INFO: compiled from: GiftCardNumberUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\u0007J\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lfh/d;", "", "<init>", "()V", "", "inputString", "a", "(Ljava/lang/String;)Ljava/lang/String;", "text", "b", "giftCardNumber", "Lfh/e;", "c", "(Ljava/lang/String;)Lfh/e;", "giftcard_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f30450a = new d();

    private d() {
    }

    public final String a(String inputString) {
        s.i(inputString, "inputString");
        String strB = b(inputString);
        StringBuilder sb2 = new StringBuilder();
        while (strB.length() > 0) {
            String strR1 = r.r1(strB, 4);
            if (sb2.length() > 0) {
                sb2.append(' ');
            }
            sb2.append(strR1);
            strB = r.H0(strB, strR1);
        }
        String string = sb2.toString();
        s.h(string, "toString(...)");
        return string;
    }

    public final String b(String text) {
        s.i(text, "text");
        return r.P(text, " ", "", false, 4, null);
    }

    public final e c(String giftCardNumber) {
        s.i(giftCardNumber, "giftCardNumber");
        String strB = b(giftCardNumber);
        return strB.length() < 15 ? e.INVALID : strB.length() > 32 ? e.INVALID : e.VALID;
    }
}
