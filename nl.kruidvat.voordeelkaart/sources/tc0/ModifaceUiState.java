package tc0;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.modiface.ModiFaceProduct;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import nl.kruidvat.customer.app.model.modiface.ModiFaceMediaComponent;

/* JADX INFO: renamed from: tc0.a, reason: from toString */
/* JADX INFO: compiled from: ModifaceUseCase.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0016\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0006¢\u0006\u0004\b\u000b\u0010\fJF\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0006HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\u00022\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u0017\u001a\u0004\b\u0003\u0010\u0018R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u0010R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001d\u001a\u0004\b \u0010\u001fR\u0019\u0010#\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u001c\u0010\"R\u0017\u0010&\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u001e\u0010$\u001a\u0004\b%\u0010\u0013¨\u0006'"}, d2 = {"Ltc0/a;", "", "", "isLoading", "", "currentProductCode", "", "Lcom/ovolab/asw/consumer2/network/model/modiface/ModiFaceProduct;", "modifaceProducts", "Lnl/kruidvat/customer/app/model/modiface/ModiFaceMediaComponent;", "models", "<init>", "(ZLjava/lang/String;Ljava/util/List;Ljava/util/List;)V", "a", "(ZLjava/lang/String;Ljava/util/List;Ljava/util/List;)Ltc0/a;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "()Z", "b", "Ljava/lang/String;", "d", "c", "Ljava/util/List;", "f", "()Ljava/util/List;", "e", "Lcom/ovolab/asw/consumer2/network/model/modiface/ModiFaceProduct;", "()Lcom/ovolab/asw/consumer2/network/model/modiface/ModiFaceProduct;", "currentModifaceProduct", "I", "getCurrentPosition", "currentPosition", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class ModifaceUiState {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isLoading;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final String currentProductCode;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<ModiFaceProduct> modifaceProducts;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<ModiFaceMediaComponent> models;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final ModiFaceProduct currentModifaceProduct;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final int currentPosition;

    public ModifaceUiState() {
        this(false, null, null, null, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ModifaceUiState b(ModifaceUiState modifaceUiState, boolean z11, String str, List list, List list2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = modifaceUiState.isLoading;
        }
        if ((i11 & 2) != 0) {
            str = modifaceUiState.currentProductCode;
        }
        if ((i11 & 4) != 0) {
            list = modifaceUiState.modifaceProducts;
        }
        if ((i11 & 8) != 0) {
            list2 = modifaceUiState.models;
        }
        return modifaceUiState.a(z11, str, list, list2);
    }

    public final ModifaceUiState a(boolean isLoading, String currentProductCode, List<ModiFaceProduct> modifaceProducts, List<ModiFaceMediaComponent> models) {
        s.i(modifaceProducts, "modifaceProducts");
        s.i(models, "models");
        return new ModifaceUiState(isLoading, currentProductCode, modifaceProducts, models);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final ModiFaceProduct getCurrentModifaceProduct() {
        return this.currentModifaceProduct;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getCurrentProductCode() {
        return this.currentProductCode;
    }

    public final List<ModiFaceMediaComponent> e() {
        return this.models;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ModifaceUiState)) {
            return false;
        }
        ModifaceUiState modifaceUiState = (ModifaceUiState) other;
        return this.isLoading == modifaceUiState.isLoading && s.e(this.currentProductCode, modifaceUiState.currentProductCode) && s.e(this.modifaceProducts, modifaceUiState.modifaceProducts) && s.e(this.models, modifaceUiState.models);
    }

    public final List<ModiFaceProduct> f() {
        return this.modifaceProducts;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.isLoading) * 31;
        String str = this.currentProductCode;
        return ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.modifaceProducts.hashCode()) * 31) + this.models.hashCode();
    }

    public String toString() {
        return "ModifaceUiState(isLoading=" + this.isLoading + ", currentProductCode=" + this.currentProductCode + ", modifaceProducts=" + this.modifaceProducts + ", models=" + this.models + ")";
    }

    public ModifaceUiState(boolean z11, String str, List<ModiFaceProduct> modifaceProducts, List<ModiFaceMediaComponent> models) {
        s.i(modifaceProducts, "modifaceProducts");
        s.i(models, "models");
        this.isLoading = z11;
        this.currentProductCode = str;
        this.modifaceProducts = modifaceProducts;
        this.models = models;
        ModiFaceProduct modiFaceProduct = null;
        Object obj = null;
        if (str != null) {
            Iterator<T> it = modifaceProducts.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (s.e(((ModiFaceProduct) next).getCode(), str)) {
                    obj = next;
                    break;
                }
            }
            modiFaceProduct = (ModiFaceProduct) obj;
        }
        this.currentModifaceProduct = modiFaceProduct;
        this.currentPosition = u.x0(this.modifaceProducts, modiFaceProduct);
    }

    public /* synthetic */ ModifaceUiState(boolean z11, String str, List list, List list2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? false : z11, (i11 & 2) != 0 ? null : str, (i11 & 4) != 0 ? u.n() : list, (i11 & 8) != 0 ? u.n() : list2);
    }
}
