package i70;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: SharingStarted.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Li70/j0;", "", "<init>", "(Ljava/lang/String;I)V", "START", "STOP", "STOP_AND_RESET_REPLAY_CACHE", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class j0 {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ j0[] $VALUES;
    public static final j0 START = new j0("START", 0);
    public static final j0 STOP = new j0("STOP", 1);
    public static final j0 STOP_AND_RESET_REPLAY_CACHE = new j0("STOP_AND_RESET_REPLAY_CACHE", 2);

    static {
        j0[] j0VarArrA = a();
        $VALUES = j0VarArrA;
        $ENTRIES = r30.b.a(j0VarArrA);
    }

    private j0(String str, int i11) {
    }

    private static final /* synthetic */ j0[] a() {
        return new j0[]{START, STOP, STOP_AND_RESET_REPLAY_CACHE};
    }

    public static j0 valueOf(String str) {
        return (j0) Enum.valueOf(j0.class, str);
    }

    public static j0[] values() {
        return (j0[]) $VALUES.clone();
    }
}
