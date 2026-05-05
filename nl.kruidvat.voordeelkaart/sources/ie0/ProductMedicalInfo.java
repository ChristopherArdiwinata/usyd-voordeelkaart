package ie0;

import com.adyen.threeds2.R;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: renamed from: ie0.d0, reason: from toString */
/* JADX INFO: compiled from: ProductUseCase.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0016\u0010\u000bR\u001f\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018¨\u0006\u0019"}, d2 = {"Lie0/d0;", "", "", "otcWarningTitle", "pharmacyOtcWarning", "", "Lda0/b;", "apdItems", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "c", "Ljava/util/List;", "()Ljava/util/List;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class ProductMedicalInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final String otcWarningTitle;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final String pharmacyOtcWarning;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<da0.b> apdItems;

    /* JADX WARN: Multi-variable type inference failed */
    public ProductMedicalInfo(String str, String str2, List<? extends da0.b> list) {
        this.otcWarningTitle = str;
        this.pharmacyOtcWarning = str2;
        this.apdItems = list;
    }

    public final List<da0.b> a() {
        return this.apdItems;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getOtcWarningTitle() {
        return this.otcWarningTitle;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getPharmacyOtcWarning() {
        return this.pharmacyOtcWarning;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductMedicalInfo)) {
            return false;
        }
        ProductMedicalInfo productMedicalInfo = (ProductMedicalInfo) other;
        return kotlin.jvm.internal.s.e(this.otcWarningTitle, productMedicalInfo.otcWarningTitle) && kotlin.jvm.internal.s.e(this.pharmacyOtcWarning, productMedicalInfo.pharmacyOtcWarning) && kotlin.jvm.internal.s.e(this.apdItems, productMedicalInfo.apdItems);
    }

    public int hashCode() {
        String str = this.otcWarningTitle;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.pharmacyOtcWarning;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<da0.b> list = this.apdItems;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "ProductMedicalInfo(otcWarningTitle=" + this.otcWarningTitle + ", pharmacyOtcWarning=" + this.pharmacyOtcWarning + ", apdItems=" + this.apdItems + ")";
    }
}
