package pb0;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.product.MissedPromotion;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: UpsellDestination.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0006j\u0002\b\t¨\u0006\n"}, d2 = {"Lpb0/a;", "", "", "destination", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "Companion", "a", "PROMO", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ a[] $VALUES;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    public static final a PROMO = new a("PROMO", 0, "PROMO");
    private final String destination;

    /* JADX INFO: renamed from: pb0.a$a, reason: collision with other inner class name and from kotlin metadata */
    /* JADX INFO: compiled from: UpsellDestination.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lpb0/a$a;", "", "<init>", "()V", "", "index", "Lcom/ovolab/asw/consumer2/network/model/product/MissedPromotion;", "missedPromo", "", "a", "(ILcom/ovolab/asw/consumer2/network/model/product/MissedPromotion;)Ljava/lang/String;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String a(int index, MissedPromotion missedPromo) {
            return a.PROMO.destination + "_" + index + "_" + (missedPromo != null ? missedPromo.getPromotionCode() : null);
        }

        private Companion() {
        }
    }

    static {
        a[] aVarArrA = a();
        $VALUES = aVarArrA;
        $ENTRIES = r30.b.a(aVarArrA);
        INSTANCE = new Companion(null);
    }

    private a(String str, int i11, String str2) {
        this.destination = str2;
    }

    private static final /* synthetic */ a[] a() {
        return new a[]{PROMO};
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) $VALUES.clone();
    }
}
