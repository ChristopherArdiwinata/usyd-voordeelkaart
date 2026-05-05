package gh;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: GooglePayButtonStyling.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Lgh/f;", "", "", "value", "<init>", "(Ljava/lang/String;II)V", "I", "b", "()I", "BUY", "BOOK", "CHECKOUT", "DONATE", "ORDER", "PAY", "SUBSCRIBE", "PLAIN", "googlepay_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class f {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ f[] $VALUES;
    private final int value;
    public static final f BUY = new f("BUY", 0, 1);
    public static final f BOOK = new f("BOOK", 1, 2);
    public static final f CHECKOUT = new f("CHECKOUT", 2, 3);
    public static final f DONATE = new f("DONATE", 3, 4);
    public static final f ORDER = new f("ORDER", 4, 5);
    public static final f PAY = new f("PAY", 5, 6);
    public static final f SUBSCRIBE = new f("SUBSCRIBE", 6, 7);
    public static final f PLAIN = new f("PLAIN", 7, 8);

    static {
        f[] fVarArrA = a();
        $VALUES = fVarArrA;
        $ENTRIES = r30.b.a(fVarArrA);
    }

    private f(String str, int i11, int i12) {
        this.value = i12;
    }

    private static final /* synthetic */ f[] a() {
        return new f[]{BUY, BOOK, CHECKOUT, DONATE, ORDER, PAY, SUBSCRIBE, PLAIN};
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getValue() {
        return this.value;
    }
}
