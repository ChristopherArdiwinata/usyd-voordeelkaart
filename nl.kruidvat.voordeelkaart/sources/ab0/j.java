package ab0;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: BabyClubStates.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lab0/j;", "", "<init>", "(Ljava/lang/String;I)V", "BIRTH_DATE", "BABY_NO_GIFT", "BABY_WITH_GIFT", "BABY_PREGNANCY", "ACTIVATED_GIFT", "ACTIVATED_NO_GIFT", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class j {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ j[] $VALUES;
    public static final j BIRTH_DATE = new j("BIRTH_DATE", 0);
    public static final j BABY_NO_GIFT = new j("BABY_NO_GIFT", 1);
    public static final j BABY_WITH_GIFT = new j("BABY_WITH_GIFT", 2);
    public static final j BABY_PREGNANCY = new j("BABY_PREGNANCY", 3);
    public static final j ACTIVATED_GIFT = new j("ACTIVATED_GIFT", 4);
    public static final j ACTIVATED_NO_GIFT = new j("ACTIVATED_NO_GIFT", 5);

    static {
        j[] jVarArrA = a();
        $VALUES = jVarArrA;
        $ENTRIES = r30.b.a(jVarArrA);
    }

    private j(String str, int i11) {
    }

    private static final /* synthetic */ j[] a() {
        return new j[]{BIRTH_DATE, BABY_NO_GIFT, BABY_WITH_GIFT, BABY_PREGNANCY, ACTIVATED_GIFT, ACTIVATED_NO_GIFT};
    }

    public static j valueOf(String str) {
        return (j) Enum.valueOf(j.class, str);
    }

    public static j[] values() {
        return (j[]) $VALUES.clone();
    }
}
