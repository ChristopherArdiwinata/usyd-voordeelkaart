package i2;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: AnimationSpec.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Li2/e1;", "", "<init>", "(Ljava/lang/String;I)V", "Restart", "Reverse", "animation-core"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e1 {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ e1[] $VALUES;
    public static final e1 Restart = new e1("Restart", 0);
    public static final e1 Reverse = new e1("Reverse", 1);

    static {
        e1[] e1VarArrA = a();
        $VALUES = e1VarArrA;
        $ENTRIES = r30.b.a(e1VarArrA);
    }

    private e1(String str, int i11) {
    }

    private static final /* synthetic */ e1[] a() {
        return new e1[]{Restart, Reverse};
    }

    public static e1 valueOf(String str) {
        return (e1) Enum.valueOf(e1.class, str);
    }

    public static e1[] values() {
        return (e1[]) $VALUES.clone();
    }
}
