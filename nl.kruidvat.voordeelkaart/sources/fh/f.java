package fh;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: GiftCardPinUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lfh/f;", "", "<init>", "()V", "", "giftCardPin", "Lfh/g;", "a", "(Ljava/lang/String;)Lfh/g;", "giftcard_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f30451a = new f();

    private f() {
    }

    public final g a(String giftCardPin) {
        s.i(giftCardPin, "giftCardPin");
        return giftCardPin.length() < 3 ? g.INVALID : giftCardPin.length() > 10 ? g.INVALID : g.VALID;
    }
}
