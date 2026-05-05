package o3;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: SelectionHandles.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lo3/c1;", "", "<init>", "(Ljava/lang/String;I)V", "Left", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.d.f21697t2, "Right", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c1 {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ c1[] $VALUES;
    public static final c1 Left = new c1("Left", 0);
    public static final c1 Middle = new c1(com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.d.f21697t2, 1);
    public static final c1 Right = new c1("Right", 2);

    static {
        c1[] c1VarArrA = a();
        $VALUES = c1VarArrA;
        $ENTRIES = r30.b.a(c1VarArrA);
    }

    private c1(String str, int i11) {
    }

    private static final /* synthetic */ c1[] a() {
        return new c1[]{Left, Middle, Right};
    }

    public static c1 valueOf(String str) {
        return (c1) Enum.valueOf(c1.class, str);
    }

    public static c1[] values() {
        return (c1[]) $VALUES.clone();
    }
}
