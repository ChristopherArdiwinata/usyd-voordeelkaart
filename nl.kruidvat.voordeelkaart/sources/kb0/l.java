package kb0;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: OrderConfirmationViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lkb0/l;", "", "<init>", "(Ljava/lang/String;I)V", "INTERNAL_EMAIL", "NEWSLETTER_SUBSCRIPTION", "OFFERS_SUBSCRIPTION", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class l {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ l[] $VALUES;
    public static final l INTERNAL_EMAIL = new l("INTERNAL_EMAIL", 0);
    public static final l NEWSLETTER_SUBSCRIPTION = new l("NEWSLETTER_SUBSCRIPTION", 1);
    public static final l OFFERS_SUBSCRIPTION = new l("OFFERS_SUBSCRIPTION", 2);

    static {
        l[] lVarArrA = a();
        $VALUES = lVarArrA;
        $ENTRIES = r30.b.a(lVarArrA);
    }

    private l(String str, int i11) {
    }

    private static final /* synthetic */ l[] a() {
        return new l[]{INTERNAL_EMAIL, NEWSLETTER_SUBSCRIPTION, OFFERS_SUBSCRIPTION};
    }

    public static l valueOf(String str) {
        return (l) Enum.valueOf(l.class, str);
    }

    public static l[] values() {
        return (l[]) $VALUES.clone();
    }
}
