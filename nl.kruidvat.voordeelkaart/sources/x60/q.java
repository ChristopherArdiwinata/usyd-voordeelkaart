package x60;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: Regex.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u0010\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u001b\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\b\u001a\u0004\b\t\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\b\u001a\u0004\b\u000b\u0010\nj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, d2 = {"Lx60/q;", "Lx60/f;", "", "", "value", "mask", "<init>", "(Ljava/lang/String;III)V", "I", "getValue", "()I", "getMask", "IGNORE_CASE", "MULTILINE", "LITERAL", "UNIX_LINES", "COMMENTS", "DOT_MATCHES_ALL", "CANON_EQ", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class q implements f {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ q[] $VALUES;
    private final int mask;
    private final int value;
    public static final q IGNORE_CASE = new q("IGNORE_CASE", 0, 2, 0, 2, null);
    public static final q MULTILINE = new q("MULTILINE", 1, 8, 0, 2, null);
    public static final q LITERAL = new q("LITERAL", 2, 16, 0, 2, null);
    public static final q UNIX_LINES = new q("UNIX_LINES", 3, 1, 0, 2, null);
    public static final q COMMENTS = new q("COMMENTS", 4, 4, 0, 2, null);
    public static final q DOT_MATCHES_ALL = new q("DOT_MATCHES_ALL", 5, 32, 0, 2, null);
    public static final q CANON_EQ = new q("CANON_EQ", 6, 128, 0, 2, null);

    static {
        q[] qVarArrA = a();
        $VALUES = qVarArrA;
        $ENTRIES = r30.b.a(qVarArrA);
    }

    private q(String str, int i11, int i12, int i13) {
        this.value = i12;
        this.mask = i13;
    }

    private static final /* synthetic */ q[] a() {
        return new q[]{IGNORE_CASE, MULTILINE, LITERAL, UNIX_LINES, COMMENTS, DOT_MATCHES_ALL, CANON_EQ};
    }

    public static q valueOf(String str) {
        return (q) Enum.valueOf(q.class, str);
    }

    public static q[] values() {
        return (q[]) $VALUES.clone();
    }

    @Override // x60.f
    public int getValue() {
        return this.value;
    }

    /* synthetic */ q(String str, int i11, int i12, int i13, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i11, i12, (i14 & 2) != 0 ? i12 : i13);
    }
}
