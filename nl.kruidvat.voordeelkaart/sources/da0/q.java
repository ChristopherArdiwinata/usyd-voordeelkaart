package da0;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: ReviewReporting.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015¨\u0006\u0016"}, d2 = {"Lda0/q;", "", "", "displayTextResource", "", "apiValue", "<init>", "(Ljava/lang/String;IILjava/lang/String;)V", "I", "c", "()I", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "PROFANE", "COPYRIGHT", "WRONG_PRODUCT", "NOT_REVIEW", "SPAM", "CUSTOMER_IMAGE", "DUPLICATE", "OTHER", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class q {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ q[] $VALUES;
    private final String apiValue;
    private final int displayTextResource;
    public static final q PROFANE = new q("PROFANE", 0, nl.kruidvat.voordeelkaart.R.string.pdp_reviews_report_reason_profane, "profane");
    public static final q COPYRIGHT = new q("COPYRIGHT", 1, nl.kruidvat.voordeelkaart.R.string.pdp_reviews_report_reason_copyright, "copyright");
    public static final q WRONG_PRODUCT = new q("WRONG_PRODUCT", 2, nl.kruidvat.voordeelkaart.R.string.pdp_reviews_report_reason_wrong_product, "wrong_product");
    public static final q NOT_REVIEW = new q("NOT_REVIEW", 3, nl.kruidvat.voordeelkaart.R.string.pdp_reviews_report_reason_not_review, "not_review");
    public static final q SPAM = new q("SPAM", 4, nl.kruidvat.voordeelkaart.R.string.pdp_reviews_report_reason_spam, "spam");
    public static final q CUSTOMER_IMAGE = new q("CUSTOMER_IMAGE", 5, nl.kruidvat.voordeelkaart.R.string.pdp_reviews_report_reason_customer_image, "customer_image");
    public static final q DUPLICATE = new q("DUPLICATE", 6, nl.kruidvat.voordeelkaart.R.string.pdp_reviews_report_reason_duplicate, "duplicate");
    public static final q OTHER = new q("OTHER", 7, nl.kruidvat.voordeelkaart.R.string.pdp_reviews_report_reason_other, "other");

    static {
        q[] qVarArrA = a();
        $VALUES = qVarArrA;
        $ENTRIES = r30.b.a(qVarArrA);
    }

    private q(String str, int i11, int i12, String str2) {
        this.displayTextResource = i12;
        this.apiValue = str2;
    }

    private static final /* synthetic */ q[] a() {
        return new q[]{PROFANE, COPYRIGHT, WRONG_PRODUCT, NOT_REVIEW, SPAM, CUSTOMER_IMAGE, DUPLICATE, OTHER};
    }

    public static r30.a<q> d() {
        return $ENTRIES;
    }

    public static q valueOf(String str) {
        return (q) Enum.valueOf(q.class, str);
    }

    public static q[] values() {
        return (q[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getApiValue() {
        return this.apiValue;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getDisplayTextResource() {
        return this.displayTextResource;
    }
}
