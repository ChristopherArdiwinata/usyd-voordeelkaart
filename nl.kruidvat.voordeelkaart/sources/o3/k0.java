package o3;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: PlatformSelectionBehaviors.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lo3/k0;", "", "<init>", "(Ljava/lang/String;I)V", "EditableText", "StaticText", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class k0 {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ k0[] $VALUES;
    public static final k0 EditableText = new k0("EditableText", 0);
    public static final k0 StaticText = new k0("StaticText", 1);

    static {
        k0[] k0VarArrA = a();
        $VALUES = k0VarArrA;
        $ENTRIES = r30.b.a(k0VarArrA);
    }

    private k0(String str, int i11) {
    }

    private static final /* synthetic */ k0[] a() {
        return new k0[]{EditableText, StaticText};
    }

    public static k0 valueOf(String str) {
        return (k0) Enum.valueOf(k0.class, str);
    }

    public static k0[] values() {
        return (k0[]) $VALUES.clone();
    }
}
