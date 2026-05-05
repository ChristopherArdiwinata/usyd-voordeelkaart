package kotlin;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import r30.a;
import r30.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: h2.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AnimatedVisibility.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lh2/x;", "", "<init>", "(Ljava/lang/String;I)V", "PreEnter", "Visible", "PostExit", "animation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class EnumC2252x {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ EnumC2252x[] $VALUES;
    public static final EnumC2252x PreEnter = new EnumC2252x("PreEnter", 0);
    public static final EnumC2252x Visible = new EnumC2252x("Visible", 1);
    public static final EnumC2252x PostExit = new EnumC2252x("PostExit", 2);

    static {
        EnumC2252x[] enumC2252xArrA = a();
        $VALUES = enumC2252xArrA;
        $ENTRIES = b.a(enumC2252xArrA);
    }

    private EnumC2252x(String str, int i11) {
    }

    private static final /* synthetic */ EnumC2252x[] a() {
        return new EnumC2252x[]{PreEnter, Visible, PostExit};
    }

    public static EnumC2252x valueOf(String str) {
        return (EnumC2252x) Enum.valueOf(EnumC2252x.class, str);
    }

    public static EnumC2252x[] values() {
        return (EnumC2252x[]) $VALUES.clone();
    }
}
