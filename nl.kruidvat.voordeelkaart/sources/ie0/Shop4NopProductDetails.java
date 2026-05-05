package ie0;

import com.adyen.threeds2.R;
import da0.b;
import kotlin.Metadata;

/* JADX INFO: renamed from: ie0.m0, reason: from toString */
/* JADX INFO: compiled from: Shop4NopOnlineProductsUseCase.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0014\u0010\u0013¨\u0006\u0015"}, d2 = {"Lie0/m0;", "", "Lda0/b$c;", "info", "label", "<init>", "(Lda0/b$c;Lda0/b$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lda0/b$c;", "()Lda0/b$c;", "b", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class Shop4NopProductDetails {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final b.TextBottomSheetItem info;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final b.TextBottomSheetItem label;

    public Shop4NopProductDetails(b.TextBottomSheetItem info, b.TextBottomSheetItem label) {
        kotlin.jvm.internal.s.i(info, "info");
        kotlin.jvm.internal.s.i(label, "label");
        this.info = info;
        this.label = label;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final b.TextBottomSheetItem getInfo() {
        return this.info;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final b.TextBottomSheetItem getLabel() {
        return this.label;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Shop4NopProductDetails)) {
            return false;
        }
        Shop4NopProductDetails shop4NopProductDetails = (Shop4NopProductDetails) other;
        return kotlin.jvm.internal.s.e(this.info, shop4NopProductDetails.info) && kotlin.jvm.internal.s.e(this.label, shop4NopProductDetails.label);
    }

    public int hashCode() {
        return (this.info.hashCode() * 31) + this.label.hashCode();
    }

    public String toString() {
        return "Shop4NopProductDetails(info=" + this.info + ", label=" + this.label + ")";
    }
}
