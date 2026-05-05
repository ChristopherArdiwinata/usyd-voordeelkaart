package ue;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: InputFieldUIState.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lue/j;", "", "<init>", "(Ljava/lang/String;I)V", "REQUIRED", "OPTIONAL", "HIDDEN", "card_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class j {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ j[] $VALUES;
    public static final j REQUIRED = new j("REQUIRED", 0);
    public static final j OPTIONAL = new j("OPTIONAL", 1);
    public static final j HIDDEN = new j("HIDDEN", 2);

    static {
        j[] jVarArrA = a();
        $VALUES = jVarArrA;
        $ENTRIES = r30.b.a(jVarArrA);
    }

    private j(String str, int i11) {
    }

    private static final /* synthetic */ j[] a() {
        return new j[]{REQUIRED, OPTIONAL, HIDDEN};
    }

    public static j valueOf(String str) {
        return (j) Enum.valueOf(j.class, str);
    }

    public static j[] values() {
        return (j[]) $VALUES.clone();
    }
}
