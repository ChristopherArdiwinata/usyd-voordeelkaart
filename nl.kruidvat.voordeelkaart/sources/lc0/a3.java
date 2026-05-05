package lc0;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: GandalfPageUseCase.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Llc0/a3;", "", "<init>", "(Ljava/lang/String;I)V", "HOME", "FOLDER", "PAGE", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a3 {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ a3[] $VALUES;
    public static final a3 HOME = new a3("HOME", 0);
    public static final a3 FOLDER = new a3("FOLDER", 1);
    public static final a3 PAGE = new a3("PAGE", 2);

    static {
        a3[] a3VarArrA = a();
        $VALUES = a3VarArrA;
        $ENTRIES = r30.b.a(a3VarArrA);
    }

    private a3(String str, int i11) {
    }

    private static final /* synthetic */ a3[] a() {
        return new a3[]{HOME, FOLDER, PAGE};
    }

    public static a3 valueOf(String str) {
        return (a3) Enum.valueOf(a3.class, str);
    }

    public static a3[] values() {
        return (a3[]) $VALUES.clone();
    }
}
