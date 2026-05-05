package ue;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: CVCVisibility.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lue/p;", "", "<init>", "(Ljava/lang/String;I)V", "SHOW", "HIDE", "card_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class p {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ p[] $VALUES;
    public static final p SHOW = new p("SHOW", 0);
    public static final p HIDE = new p("HIDE", 1);

    static {
        p[] pVarArrA = a();
        $VALUES = pVarArrA;
        $ENTRIES = r30.b.a(pVarArrA);
    }

    private p(String str, int i11) {
    }

    private static final /* synthetic */ p[] a() {
        return new p[]{SHOW, HIDE};
    }

    public static p valueOf(String str) {
        return (p) Enum.valueOf(p.class, str);
    }

    public static p[] values() {
        return (p[]) $VALUES.clone();
    }
}
