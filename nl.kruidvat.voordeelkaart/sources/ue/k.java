package ue;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: InstallmentOption.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\n\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0013\b\u0002\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lue/k;", "", "", "type", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "ONE_TIME", "REGULAR", "REVOLVING", "card_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class k {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ k[] $VALUES;
    public static final k ONE_TIME = new k("ONE_TIME", 0, null);
    public static final k REGULAR = new k("REGULAR", 1, "regular");
    public static final k REVOLVING = new k("REVOLVING", 2, "revolving");
    private final String type;

    static {
        k[] kVarArrA = a();
        $VALUES = kVarArrA;
        $ENTRIES = r30.b.a(kVarArrA);
    }

    private k(String str, int i11, String str2) {
        this.type = str2;
    }

    private static final /* synthetic */ k[] a() {
        return new k[]{ONE_TIME, REGULAR, REVOLVING};
    }

    public static k valueOf(String str) {
        return (k) Enum.valueOf(k.class, str);
    }

    public static k[] values() {
        return (k[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getType() {
        return this.type;
    }
}
