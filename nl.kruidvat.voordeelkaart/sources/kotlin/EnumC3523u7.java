package kotlin;

import com.adyen.threeds2.R;
import com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.d;
import kotlin.Metadata;
import r30.a;
import r30.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: v3.u7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SheetDefaults.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lv3/u7;", "", "<init>", "(Ljava/lang/String;I)V", d.f21666d2, "Expanded", "PartiallyExpanded", "material3"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class EnumC3523u7 {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ EnumC3523u7[] $VALUES;
    public static final EnumC3523u7 Hidden = new EnumC3523u7(d.f21666d2, 0);
    public static final EnumC3523u7 Expanded = new EnumC3523u7("Expanded", 1);
    public static final EnumC3523u7 PartiallyExpanded = new EnumC3523u7("PartiallyExpanded", 2);

    static {
        EnumC3523u7[] enumC3523u7ArrA = a();
        $VALUES = enumC3523u7ArrA;
        $ENTRIES = b.a(enumC3523u7ArrA);
    }

    private EnumC3523u7(String str, int i11) {
    }

    private static final /* synthetic */ EnumC3523u7[] a() {
        return new EnumC3523u7[]{Hidden, Expanded, PartiallyExpanded};
    }

    public static EnumC3523u7 valueOf(String str) {
        return (EnumC3523u7) Enum.valueOf(EnumC3523u7.class, str);
    }

    public static EnumC3523u7[] values() {
        return (EnumC3523u7[]) $VALUES.clone();
    }
}
