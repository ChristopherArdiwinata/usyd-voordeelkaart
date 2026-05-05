package kotlin;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import r30.a;
import r30.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: v3.n9, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SnackbarHost.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lv3/n9;", "", "<init>", "(Ljava/lang/String;I)V", "Dismissed", "ActionPerformed", "material3"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class EnumC3420n9 {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ EnumC3420n9[] $VALUES;
    public static final EnumC3420n9 Dismissed = new EnumC3420n9("Dismissed", 0);
    public static final EnumC3420n9 ActionPerformed = new EnumC3420n9("ActionPerformed", 1);

    static {
        EnumC3420n9[] enumC3420n9ArrA = a();
        $VALUES = enumC3420n9ArrA;
        $ENTRIES = b.a(enumC3420n9ArrA);
    }

    private EnumC3420n9(String str, int i11) {
    }

    private static final /* synthetic */ EnumC3420n9[] a() {
        return new EnumC3420n9[]{Dismissed, ActionPerformed};
    }

    public static EnumC3420n9 valueOf(String str) {
        return (EnumC3420n9) Enum.valueOf(EnumC3420n9.class, str);
    }

    public static EnumC3420n9[] values() {
        return (EnumC3420n9[]) $VALUES.clone();
    }
}
