package da0;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: ProductAdditionalInformationAttributes.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lda0/m;", "", "", "code", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "FORMULATION", "OTC_PRODUCT_INDICATOR", "USES", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class m {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ m[] $VALUES;
    public static final m FORMULATION = new m("FORMULATION", 0, "formulation");
    public static final m OTC_PRODUCT_INDICATOR = new m("OTC_PRODUCT_INDICATOR", 1, "otcProductIndicator");
    public static final m USES = new m("USES", 2, "uses");
    private final String code;

    static {
        m[] mVarArrA = a();
        $VALUES = mVarArrA;
        $ENTRIES = r30.b.a(mVarArrA);
    }

    private m(String str, int i11, String str2) {
        this.code = str2;
    }

    private static final /* synthetic */ m[] a() {
        return new m[]{FORMULATION, OTC_PRODUCT_INDICATOR, USES};
    }

    public static r30.a<m> c() {
        return $ENTRIES;
    }

    public static m valueOf(String str) {
        return (m) Enum.valueOf(m.class, str);
    }

    public static m[] values() {
        return (m[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getCode() {
        return this.code;
    }
}
