package ue;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: RestrictedCardType.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\r\b\u0080\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lue/o;", "", "", "txVariant", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "Companion", "a", "ACCEL", "PULSE", "STAR", "NYCE", "card_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class o {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ o[] $VALUES;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private final String txVariant;
    public static final o ACCEL = new o("ACCEL", 0, "accel");
    public static final o PULSE = new o("PULSE", 1, "pulse");
    public static final o STAR = new o("STAR", 2, "star");
    public static final o NYCE = new o("NYCE", 3, "nyce");

    /* JADX INFO: renamed from: ue.o$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RestrictedCardType.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lue/o$a;", "", "<init>", "()V", "", "brand", "", "a", "(Ljava/lang/String;)Z", "card_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean a(String brand) {
            s.i(brand, "brand");
            for (o oVar : o.values()) {
                if (s.e(brand, oVar.getTxVariant())) {
                    return true;
                }
            }
            return false;
        }

        private Companion() {
        }
    }

    static {
        o[] oVarArrA = a();
        $VALUES = oVarArrA;
        $ENTRIES = r30.b.a(oVarArrA);
        INSTANCE = new Companion(null);
    }

    private o(String str, int i11, String str2) {
        this.txVariant = str2;
    }

    private static final /* synthetic */ o[] a() {
        return new o[]{ACCEL, PULSE, STAR, NYCE};
    }

    public static o valueOf(String str) {
        return (o) Enum.valueOf(o.class, str);
    }

    public static o[] values() {
        return (o[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getTxVariant() {
        return this.txVariant;
    }
}
