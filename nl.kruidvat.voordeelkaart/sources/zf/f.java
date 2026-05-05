package zf;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import sf.CardBrand;
import xf.g;
import zf.e;

/* JADX INFO: compiled from: CardSecurityCodeValidator.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lzf/f;", "", "<init>", "()V", "", "securityCode", "Lsf/c;", "cardBrand", "Lzf/e;", "a", "(Ljava/lang/String;Lsf/c;)Lzf/e;", "checkout-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f93369a = new f();

    private f() {
    }

    public final e a(String securityCode, CardBrand cardBrand) {
        s.i(securityCode, "securityCode");
        String strB = g.b(securityCode, new char[0]);
        int length = strB.length();
        if (!g.f87353a.a(strB, new char[0])) {
            return new e.a();
        }
        sf.d dVar = sf.d.AMERICAN_EXPRESS;
        return (s.e(cardBrand, new CardBrand(dVar)) && length == 4) ? new e.b() : (s.e(cardBrand, new CardBrand(dVar)) || length != 3) ? new e.a() : new e.b();
    }
}
