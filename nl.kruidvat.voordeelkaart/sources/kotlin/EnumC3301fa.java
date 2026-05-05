package kotlin;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import r30.a;
import r30.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: v3.fa, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SwipeToDismissBox.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lv3/fa;", "", "<init>", "(Ljava/lang/String;I)V", "StartToEnd", "EndToStart", "Settled", "material3"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class EnumC3301fa {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ EnumC3301fa[] $VALUES;
    public static final EnumC3301fa StartToEnd = new EnumC3301fa("StartToEnd", 0);
    public static final EnumC3301fa EndToStart = new EnumC3301fa("EndToStart", 1);
    public static final EnumC3301fa Settled = new EnumC3301fa("Settled", 2);

    static {
        EnumC3301fa[] enumC3301faArrA = a();
        $VALUES = enumC3301faArrA;
        $ENTRIES = b.a(enumC3301faArrA);
    }

    private EnumC3301fa(String str, int i11) {
    }

    private static final /* synthetic */ EnumC3301fa[] a() {
        return new EnumC3301fa[]{StartToEnd, EndToStart, Settled};
    }

    public static EnumC3301fa valueOf(String str) {
        return (EnumC3301fa) Enum.valueOf(EnumC3301fa.class, str);
    }

    public static EnumC3301fa[] values() {
        return (EnumC3301fa[]) $VALUES.clone();
    }
}
