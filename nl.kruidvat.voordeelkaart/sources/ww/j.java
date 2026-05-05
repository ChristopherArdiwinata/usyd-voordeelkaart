package ww;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: SessionEvent.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\t\b\u0080\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lww/j;", "Liv/f;", "", "", "number", "<init>", "(Ljava/lang/String;II)V", "I", "getNumber", "()I", "EVENT_TYPE_UNKNOWN", "SESSION_START", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class j implements iv.f {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ j[] $VALUES;
    public static final j EVENT_TYPE_UNKNOWN = new j("EVENT_TYPE_UNKNOWN", 0, 0);
    public static final j SESSION_START = new j("SESSION_START", 1, 1);
    private final int number;

    static {
        j[] jVarArrA = a();
        $VALUES = jVarArrA;
        $ENTRIES = r30.b.a(jVarArrA);
    }

    private j(String str, int i11, int i12) {
        this.number = i12;
    }

    private static final /* synthetic */ j[] a() {
        return new j[]{EVENT_TYPE_UNKNOWN, SESSION_START};
    }

    public static j valueOf(String str) {
        return (j) Enum.valueOf(j.class, str);
    }

    public static j[] values() {
        return (j[]) $VALUES.clone();
    }

    @Override // iv.f
    public int getNumber() {
        return this.number;
    }
}
