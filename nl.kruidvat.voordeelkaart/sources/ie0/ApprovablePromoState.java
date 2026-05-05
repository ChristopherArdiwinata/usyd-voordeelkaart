package ie0;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: renamed from: ie0.b, reason: from toString */
/* JADX INFO: compiled from: ProductUseCase.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0019\u001a\u0004\b\u0012\u0010\u000e¨\u0006\u001a"}, d2 = {"Lie0/b;", "", "Lda0/e;", "type", "", "isApproved", "", "quantity", "<init>", "(Lda0/e;ZI)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Lda0/e;", "b", "()Lda0/e;", "Z", "c", "()Z", "I", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class ApprovablePromoState {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final da0.e type;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isApproved;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final int quantity;

    public ApprovablePromoState(da0.e type, boolean z11, int i11) {
        kotlin.jvm.internal.s.i(type, "type");
        this.type = type;
        this.isApproved = z11;
        this.quantity = i11;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getQuantity() {
        return this.quantity;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final da0.e getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getIsApproved() {
        return this.isApproved;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ApprovablePromoState)) {
            return false;
        }
        ApprovablePromoState approvablePromoState = (ApprovablePromoState) other;
        return this.type == approvablePromoState.type && this.isApproved == approvablePromoState.isApproved && this.quantity == approvablePromoState.quantity;
    }

    public int hashCode() {
        return (((this.type.hashCode() * 31) + Boolean.hashCode(this.isApproved)) * 31) + Integer.hashCode(this.quantity);
    }

    public String toString() {
        return "ApprovablePromoState(type=" + this.type + ", isApproved=" + this.isApproved + ", quantity=" + this.quantity + ")";
    }
}
