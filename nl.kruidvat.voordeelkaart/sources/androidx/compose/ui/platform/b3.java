package androidx.compose.ui.platform;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: TextToolbarStatus.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Landroidx/compose/ui/platform/b3;", "", "<init>", "(Ljava/lang/String;I)V", "Shown", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.d.f21666d2, "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b3 {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ b3[] $VALUES;
    public static final b3 Shown = new b3("Shown", 0);
    public static final b3 Hidden = new b3(com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.d.f21666d2, 1);

    static {
        b3[] b3VarArrA = a();
        $VALUES = b3VarArrA;
        $ENTRIES = r30.b.a(b3VarArrA);
    }

    private b3(String str, int i11) {
    }

    private static final /* synthetic */ b3[] a() {
        return new b3[]{Shown, Hidden};
    }

    public static b3 valueOf(String str) {
        return (b3) Enum.valueOf(b3.class, str);
    }

    public static b3[] values() {
        return (b3[]) $VALUES.clone();
    }
}
