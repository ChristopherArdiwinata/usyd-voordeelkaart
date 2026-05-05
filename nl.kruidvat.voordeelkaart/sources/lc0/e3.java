package lc0;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: GandalfState.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Llc0/e3;", "", "", "state", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "DEFAULT", "LOGGED", "NON_LOGGED", "BABY_CLUB_MEMBER", "NON_BABY_CLUB_MEMBER", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e3 {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ e3[] $VALUES;
    private final String state;
    public static final e3 DEFAULT = new e3("DEFAULT", 0, "default");
    public static final e3 LOGGED = new e3("LOGGED", 1, "logged");
    public static final e3 NON_LOGGED = new e3("NON_LOGGED", 2, "non_logged");
    public static final e3 BABY_CLUB_MEMBER = new e3("BABY_CLUB_MEMBER", 3, "baby_club_member");
    public static final e3 NON_BABY_CLUB_MEMBER = new e3("NON_BABY_CLUB_MEMBER", 4, "non_baby_club_member");

    static {
        e3[] e3VarArrA = a();
        $VALUES = e3VarArrA;
        $ENTRIES = r30.b.a(e3VarArrA);
    }

    private e3(String str, int i11, String str2) {
        this.state = str2;
    }

    private static final /* synthetic */ e3[] a() {
        return new e3[]{DEFAULT, LOGGED, NON_LOGGED, BABY_CLUB_MEMBER, NON_BABY_CLUB_MEMBER};
    }

    public static r30.a<e3> b() {
        return $ENTRIES;
    }

    public static e3 valueOf(String str) {
        return (e3) Enum.valueOf(e3.class, str);
    }

    public static e3[] values() {
        return (e3[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getState() {
        return this.state;
    }
}
