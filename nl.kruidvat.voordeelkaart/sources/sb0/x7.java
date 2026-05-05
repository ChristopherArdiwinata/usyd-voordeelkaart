package sb0;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: CheckoutViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\n\u0010\tj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lsb0/x7;", "", "", "text", "icon", "<init>", "(Ljava/lang/String;III)V", "I", "d", "()I", "c", "DELIVERY", "PHOTO", "RECYCLE", "PHARMACY", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class x7 {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ x7[] $VALUES;
    private final int icon;
    private final int text;
    public static final x7 DELIVERY = new x7("DELIVERY", 0, nl.kruidvat.voordeelkaart.R.string.store_delivery, nl.kruidvat.voordeelkaart.R.drawable.ic_delivery_box);
    public static final x7 PHOTO = new x7("PHOTO", 1, nl.kruidvat.voordeelkaart.R.string.store_photo, nl.kruidvat.voordeelkaart.R.drawable.ic_store_photo);
    public static final x7 RECYCLE = new x7("RECYCLE", 2, nl.kruidvat.voordeelkaart.R.string.store_recycle, nl.kruidvat.voordeelkaart.R.drawable.ic_recycle);
    public static final x7 PHARMACY = new x7("PHARMACY", 3, nl.kruidvat.voordeelkaart.R.string.store_pharmacy, nl.kruidvat.voordeelkaart.R.drawable.ic_pharmacy);

    static {
        x7[] x7VarArrA = a();
        $VALUES = x7VarArrA;
        $ENTRIES = r30.b.a(x7VarArrA);
    }

    private x7(String str, int i11, int i12, int i13) {
        this.text = i12;
        this.icon = i13;
    }

    private static final /* synthetic */ x7[] a() {
        return new x7[]{DELIVERY, PHOTO, RECYCLE, PHARMACY};
    }

    public static r30.a<x7> b() {
        return $ENTRIES;
    }

    public static x7 valueOf(String str) {
        return (x7) Enum.valueOf(x7.class, str);
    }

    public static x7[] values() {
        return (x7[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getText() {
        return this.text;
    }
}
