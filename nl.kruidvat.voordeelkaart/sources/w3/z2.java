package w3;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: TextFieldImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lw3/z2;", "", "<init>", "(Ljava/lang/String;I)V", "Filled", "Outlined", "material3"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class z2 {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ z2[] $VALUES;
    public static final z2 Filled = new z2("Filled", 0);
    public static final z2 Outlined = new z2("Outlined", 1);

    static {
        z2[] z2VarArrA = a();
        $VALUES = z2VarArrA;
        $ENTRIES = r30.b.a(z2VarArrA);
    }

    private z2(String str, int i11) {
    }

    private static final /* synthetic */ z2[] a() {
        return new z2[]{Filled, Outlined};
    }

    public static z2 valueOf(String str) {
        return (z2) Enum.valueOf(z2.class, str);
    }

    public static z2[] values() {
        return (z2[]) $VALUES.clone();
    }
}
