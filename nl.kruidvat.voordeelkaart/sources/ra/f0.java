package ra;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: OutOfQuotaPolicy.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lra/f0;", "", "<init>", "(Ljava/lang/String;I)V", "RUN_AS_NON_EXPEDITED_WORK_REQUEST", "DROP_WORK_REQUEST", "work-runtime_release"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class f0 {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ f0[] $VALUES;
    public static final f0 RUN_AS_NON_EXPEDITED_WORK_REQUEST = new f0("RUN_AS_NON_EXPEDITED_WORK_REQUEST", 0);
    public static final f0 DROP_WORK_REQUEST = new f0("DROP_WORK_REQUEST", 1);

    static {
        f0[] f0VarArrA = a();
        $VALUES = f0VarArrA;
        $ENTRIES = r30.b.a(f0VarArrA);
    }

    private f0(String str, int i11) {
    }

    private static final /* synthetic */ f0[] a() {
        return new f0[]{RUN_AS_NON_EXPEDITED_WORK_REQUEST, DROP_WORK_REQUEST};
    }

    public static f0 valueOf(String str) {
        return (f0) Enum.valueOf(f0.class, str);
    }

    public static f0[] values() {
        return (f0[]) $VALUES.clone();
    }
}
