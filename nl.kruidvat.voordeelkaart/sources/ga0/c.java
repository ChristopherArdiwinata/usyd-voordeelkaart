package ga0;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: GandalfLayout.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Lga0/c;", "", "", "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "DEFAULT", "DONATE_POINTS", "BABY_CLUB", "FREE_PRODUCTS", "MISSING_POINTS", "EXTRA_POINTS", "DISMISSIBLE", "CLUB_OFFERS", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ c[] $VALUES;
    private final String value;
    public static final c DEFAULT = new c("DEFAULT", 0, "default");
    public static final c DONATE_POINTS = new c("DONATE_POINTS", 1, "donate_points");
    public static final c BABY_CLUB = new c("BABY_CLUB", 2, "baby_club");
    public static final c FREE_PRODUCTS = new c("FREE_PRODUCTS", 3, "free_products");
    public static final c MISSING_POINTS = new c("MISSING_POINTS", 4, "missing_points");
    public static final c EXTRA_POINTS = new c("EXTRA_POINTS", 5, "extra_points");
    public static final c DISMISSIBLE = new c("DISMISSIBLE", 6, "dismissible");
    public static final c CLUB_OFFERS = new c("CLUB_OFFERS", 7, "clubacties");

    static {
        c[] cVarArrA = a();
        $VALUES = cVarArrA;
        $ENTRIES = r30.b.a(cVarArrA);
    }

    private c(String str, int i11, String str2) {
        this.value = str2;
    }

    private static final /* synthetic */ c[] a() {
        return new c[]{DEFAULT, DONATE_POINTS, BABY_CLUB, FREE_PRODUCTS, MISSING_POINTS, EXTRA_POINTS, DISMISSIBLE, CLUB_OFFERS};
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getValue() {
        return this.value;
    }
}
