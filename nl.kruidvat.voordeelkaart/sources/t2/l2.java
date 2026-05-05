package t2;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: RowColumnImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lt2/l2;", "", "<init>", "(Ljava/lang/String;I)V", "Horizontal", "Vertical", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class l2 {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ l2[] $VALUES;
    public static final l2 Horizontal = new l2("Horizontal", 0);
    public static final l2 Vertical = new l2("Vertical", 1);

    static {
        l2[] l2VarArrA = a();
        $VALUES = l2VarArrA;
        $ENTRIES = r30.b.a(l2VarArrA);
    }

    private l2(String str, int i11) {
    }

    private static final /* synthetic */ l2[] a() {
        return new l2[]{Horizontal, Vertical};
    }

    public static l2 valueOf(String str) {
        return (l2) Enum.valueOf(l2.class, str);
    }

    public static l2[] values() {
        return (l2[]) $VALUES.clone();
    }
}
