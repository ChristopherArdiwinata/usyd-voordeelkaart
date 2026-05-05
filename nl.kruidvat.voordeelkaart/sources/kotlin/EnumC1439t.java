package kotlin;

import com.adyen.threeds2.R;
import com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i;
import kotlin.Metadata;
import r30.a;
import r30.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: ca0.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ProductDetailsExt.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lca0/t;", "", "", "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "PROMO", "ASSORTMENT", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class EnumC1439t {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ EnumC1439t[] $VALUES;
    private final String value;
    public static final EnumC1439t PROMO = new EnumC1439t("PROMO", 0, i.f21752m);
    public static final EnumC1439t ASSORTMENT = new EnumC1439t("ASSORTMENT", 1, "A");

    static {
        EnumC1439t[] enumC1439tArrA = a();
        $VALUES = enumC1439tArrA;
        $ENTRIES = b.a(enumC1439tArrA);
    }

    private EnumC1439t(String str, int i11, String str2) {
        this.value = str2;
    }

    private static final /* synthetic */ EnumC1439t[] a() {
        return new EnumC1439t[]{PROMO, ASSORTMENT};
    }

    public static EnumC1439t valueOf(String str) {
        return (EnumC1439t) Enum.valueOf(EnumC1439t.class, str);
    }

    public static EnumC1439t[] values() {
        return (EnumC1439t[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getValue() {
        return this.value;
    }
}
