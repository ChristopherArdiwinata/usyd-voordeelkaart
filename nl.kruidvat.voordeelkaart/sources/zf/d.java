package zf;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import xf.g;
import zf.c;

/* JADX INFO: compiled from: CardNumberValidator.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lzf/d;", "", "<init>", "()V", "", "normalizedNumber", "", "a", "(Ljava/lang/String;)Z", "number", "enableLuhnCheck", "Lzf/c;", "b", "(Ljava/lang/String;Z)Lzf/c;", "checkout-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f93368a = new d();

    private d() {
    }

    private final boolean a(String normalizedNumber) {
        String string = new StringBuffer(normalizedNumber).reverse().toString();
        s.h(string, "toString(...)");
        int length = string.length();
        int i11 = 0;
        int i12 = 0;
        for (int i13 = 0; i13 < length; i13++) {
            int iDigit = Character.digit(string.charAt(i13), 10);
            if (i13 % 2 == 0) {
                i11 += iDigit;
            } else {
                i12 += iDigit * 2;
                if (iDigit >= 5) {
                    i12 -= 9;
                }
            }
        }
        return (i11 + i12) % 10 == 0;
    }

    public final c b(String number, boolean enableLuhnCheck) {
        s.i(number, "number");
        String strB = g.b(number, new char[0]);
        int length = strB.length();
        return !g.f87353a.a(strB, new char[0]) ? new c.a.C1356a() : length > 19 ? new c.a.C1357c() : length < 12 ? new c.a.d() : (!enableLuhnCheck || a(strB)) ? new c.b() : new c.a.b();
    }
}
