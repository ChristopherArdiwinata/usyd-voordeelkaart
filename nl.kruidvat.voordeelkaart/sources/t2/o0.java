package t2;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: Size.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lt2/o0;", "", "<init>", "(Ljava/lang/String;I)V", "Vertical", "Horizontal", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.h.f21737j, "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class o0 {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ o0[] $VALUES;
    public static final o0 Vertical = new o0("Vertical", 0);
    public static final o0 Horizontal = new o0("Horizontal", 1);
    public static final o0 Both = new o0(com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.h.f21737j, 2);

    static {
        o0[] o0VarArrA = a();
        $VALUES = o0VarArrA;
        $ENTRIES = r30.b.a(o0VarArrA);
    }

    private o0(String str, int i11) {
    }

    private static final /* synthetic */ o0[] a() {
        return new o0[]{Vertical, Horizontal, Both};
    }

    public static o0 valueOf(String str) {
        return (o0) Enum.valueOf(o0.class, str);
    }

    public static o0[] values() {
        return (o0[]) $VALUES.clone();
    }
}
