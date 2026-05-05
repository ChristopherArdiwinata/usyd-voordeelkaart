package kotlin;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import r30.a;
import r30.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: CartViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, d2 = {"Lfb0/l8;", "", "", "icon", "", "brand", "<init>", "(Ljava/lang/String;IILjava/lang/String;)V", "I", "d", "()I", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "IDEAL", "MASTERCARD", "VISA", "THUISWINKEL", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class l8 {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ l8[] $VALUES;
    private final String brand;
    private final int icon;
    public static final l8 IDEAL = new l8("IDEAL", 0, nl.kruidvat.voordeelkaart.R.drawable.ic_ideal, "iDeal | Wero");
    public static final l8 MASTERCARD = new l8("MASTERCARD", 1, nl.kruidvat.voordeelkaart.R.drawable.ic_mastercard, "Mastercard");
    public static final l8 VISA = new l8("VISA", 2, nl.kruidvat.voordeelkaart.R.drawable.ic_visa, "Visa");
    public static final l8 THUISWINKEL = new l8("THUISWINKEL", 3, nl.kruidvat.voordeelkaart.R.drawable.ic_thuiswinkel, "Thuiswinkel");

    static {
        l8[] l8VarArrA = a();
        $VALUES = l8VarArrA;
        $ENTRIES = b.a(l8VarArrA);
    }

    private l8(String str, int i11, int i12, String str2) {
        this.icon = i12;
        this.brand = str2;
    }

    private static final /* synthetic */ l8[] a() {
        return new l8[]{IDEAL, MASTERCARD, VISA, THUISWINKEL};
    }

    public static a<l8> c() {
        return $ENTRIES;
    }

    public static l8 valueOf(String str) {
        return (l8) Enum.valueOf(l8.class, str);
    }

    public static l8[] values() {
        return (l8[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getBrand() {
        return this.brand;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getIcon() {
        return this.icon;
    }
}
