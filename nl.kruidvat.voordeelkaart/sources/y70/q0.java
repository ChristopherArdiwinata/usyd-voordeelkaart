package y70;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: WriteMode.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\f\n\u0002\b\n\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0007R\u0014\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Ly70/q0;", "", "", "begin", "end", "<init>", "(Ljava/lang/String;ICC)V", "C", "OBJ", "LIST", "MAP", "POLY_OBJ", "kotlinx-serialization-json"}, k = 1, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class q0 {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ q0[] $VALUES;
    public final char begin;
    public final char end;
    public static final q0 OBJ = new q0("OBJ", 0, '{', '}');
    public static final q0 LIST = new q0("LIST", 1, '[', ']');
    public static final q0 MAP = new q0("MAP", 2, '{', '}');
    public static final q0 POLY_OBJ = new q0("POLY_OBJ", 3, '[', ']');

    static {
        q0[] q0VarArrA = a();
        $VALUES = q0VarArrA;
        $ENTRIES = r30.b.a(q0VarArrA);
    }

    private q0(String str, int i11, char c11, char c12) {
        this.begin = c11;
        this.end = c12;
    }

    private static final /* synthetic */ q0[] a() {
        return new q0[]{OBJ, LIST, MAP, POLY_OBJ};
    }

    public static r30.a<q0> b() {
        return $ENTRIES;
    }

    public static q0 valueOf(String str) {
        return (q0) Enum.valueOf(q0.class, str);
    }

    public static q0[] values() {
        return (q0[]) $VALUES.clone();
    }
}
