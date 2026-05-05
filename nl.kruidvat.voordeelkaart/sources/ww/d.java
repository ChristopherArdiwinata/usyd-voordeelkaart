package ww;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: SessionEvent.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\r\b\u0080\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lww/d;", "Liv/f;", "", "", "number", "<init>", "(Ljava/lang/String;II)V", "I", "getNumber", "()I", "COLLECTION_UNKNOWN", "COLLECTION_SDK_NOT_INSTALLED", "COLLECTION_ENABLED", "COLLECTION_DISABLED", "COLLECTION_DISABLED_REMOTE", "COLLECTION_SAMPLED", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d implements iv.f {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ d[] $VALUES;
    private final int number;
    public static final d COLLECTION_UNKNOWN = new d("COLLECTION_UNKNOWN", 0, 0);
    public static final d COLLECTION_SDK_NOT_INSTALLED = new d("COLLECTION_SDK_NOT_INSTALLED", 1, 1);
    public static final d COLLECTION_ENABLED = new d("COLLECTION_ENABLED", 2, 2);
    public static final d COLLECTION_DISABLED = new d("COLLECTION_DISABLED", 3, 3);
    public static final d COLLECTION_DISABLED_REMOTE = new d("COLLECTION_DISABLED_REMOTE", 4, 4);
    public static final d COLLECTION_SAMPLED = new d("COLLECTION_SAMPLED", 5, 5);

    static {
        d[] dVarArrA = a();
        $VALUES = dVarArrA;
        $ENTRIES = r30.b.a(dVarArrA);
    }

    private d(String str, int i11, int i12) {
        this.number = i12;
    }

    private static final /* synthetic */ d[] a() {
        return new d[]{COLLECTION_UNKNOWN, COLLECTION_SDK_NOT_INSTALLED, COLLECTION_ENABLED, COLLECTION_DISABLED, COLLECTION_DISABLED_REMOTE, COLLECTION_SAMPLED};
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) $VALUES.clone();
    }

    @Override // iv.f
    public int getNumber() {
        return this.number;
    }
}
