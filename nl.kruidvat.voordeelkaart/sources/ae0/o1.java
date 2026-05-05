package ae0;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: TaxonomyDestinations.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lae0/o1;", "", "", "destination", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "OVERVIEW", "CATEGORY_DETAILS", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class o1 {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ o1[] $VALUES;
    private final String destination;
    public static final o1 OVERVIEW = new o1("OVERVIEW", 0, "OVERVIEW");
    public static final o1 CATEGORY_DETAILS = new o1("CATEGORY_DETAILS", 1, "CATEGORY_DETAILS/{category}/{title}/{uid}");

    static {
        o1[] o1VarArrA = a();
        $VALUES = o1VarArrA;
        $ENTRIES = r30.b.a(o1VarArrA);
    }

    private o1(String str, int i11, String str2) {
        this.destination = str2;
    }

    private static final /* synthetic */ o1[] a() {
        return new o1[]{OVERVIEW, CATEGORY_DETAILS};
    }

    public static o1 valueOf(String str) {
        return (o1) Enum.valueOf(o1.class, str);
    }

    public static o1[] values() {
        return (o1[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getDestination() {
        return this.destination;
    }
}
