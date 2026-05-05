package fz;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import r30.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: GandalfLayoutType.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, d2 = {"Lfz/a;", "", "", "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "BOXED", "DEFAULT", "STACKED", "STICKY", "MINI_TILE", "HEADER", "RANKED", "BOUTIQUE", "BOUTIQUE_PRODUCT", "core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ a[] $VALUES;
    private final String value;
    public static final a BOXED = new a("BOXED", 0, "boxed");
    public static final a DEFAULT = new a("DEFAULT", 1, "default");
    public static final a STACKED = new a("STACKED", 2, "stacked");
    public static final a STICKY = new a("STICKY", 3, "sticky");
    public static final a MINI_TILE = new a("MINI_TILE", 4, "mini_tile");
    public static final a HEADER = new a("HEADER", 5, "header");
    public static final a RANKED = new a("RANKED", 6, "ranked");
    public static final a BOUTIQUE = new a("BOUTIQUE", 7, "boutique");
    public static final a BOUTIQUE_PRODUCT = new a("BOUTIQUE_PRODUCT", 8, "boutique_product");

    static {
        a[] aVarArrA = a();
        $VALUES = aVarArrA;
        $ENTRIES = b.a(aVarArrA);
    }

    private a(String str, int i11, String str2) {
        this.value = str2;
    }

    private static final /* synthetic */ a[] a() {
        return new a[]{BOXED, DEFAULT, STACKED, STICKY, MINI_TILE, HEADER, RANKED, BOUTIQUE, BOUTIQUE_PRODUCT};
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) $VALUES.clone();
    }
}
