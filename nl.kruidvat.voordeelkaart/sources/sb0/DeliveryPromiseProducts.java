package sb0;

import com.adyen.threeds2.R;
import ib0.KVOnlineOrderEntryUiModel;
import java.util.List;
import kotlin.Metadata;
import yd0.DeliveryPromiseUiModel;

/* JADX INFO: renamed from: sb0.q6, reason: from toString */
/* JADX INFO: compiled from: CheckoutViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0018\u001a\u0004\b\u0014\u0010\u001a¨\u0006\u001b"}, d2 = {"Lsb0/q6;", "", "Lyd0/t;", "deliveryPromise", "", "Lib0/j;", "missingProducts", "availableProducts", "<init>", "(Lyd0/t;Ljava/util/List;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lyd0/t;", "b", "()Lyd0/t;", "Ljava/util/List;", "c", "()Ljava/util/List;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class DeliveryPromiseProducts {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final DeliveryPromiseUiModel deliveryPromise;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<KVOnlineOrderEntryUiModel> missingProducts;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<KVOnlineOrderEntryUiModel> availableProducts;

    public DeliveryPromiseProducts(DeliveryPromiseUiModel deliveryPromiseUiModel, List<KVOnlineOrderEntryUiModel> missingProducts, List<KVOnlineOrderEntryUiModel> availableProducts) {
        kotlin.jvm.internal.s.i(missingProducts, "missingProducts");
        kotlin.jvm.internal.s.i(availableProducts, "availableProducts");
        this.deliveryPromise = deliveryPromiseUiModel;
        this.missingProducts = missingProducts;
        this.availableProducts = availableProducts;
    }

    public final List<KVOnlineOrderEntryUiModel> a() {
        return this.availableProducts;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final DeliveryPromiseUiModel getDeliveryPromise() {
        return this.deliveryPromise;
    }

    public final List<KVOnlineOrderEntryUiModel> c() {
        return this.missingProducts;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeliveryPromiseProducts)) {
            return false;
        }
        DeliveryPromiseProducts deliveryPromiseProducts = (DeliveryPromiseProducts) other;
        return kotlin.jvm.internal.s.e(this.deliveryPromise, deliveryPromiseProducts.deliveryPromise) && kotlin.jvm.internal.s.e(this.missingProducts, deliveryPromiseProducts.missingProducts) && kotlin.jvm.internal.s.e(this.availableProducts, deliveryPromiseProducts.availableProducts);
    }

    public int hashCode() {
        DeliveryPromiseUiModel deliveryPromiseUiModel = this.deliveryPromise;
        return ((((deliveryPromiseUiModel == null ? 0 : deliveryPromiseUiModel.hashCode()) * 31) + this.missingProducts.hashCode()) * 31) + this.availableProducts.hashCode();
    }

    public String toString() {
        return "DeliveryPromiseProducts(deliveryPromise=" + this.deliveryPromise + ", missingProducts=" + this.missingProducts + ", availableProducts=" + this.availableProducts + ")";
    }
}
