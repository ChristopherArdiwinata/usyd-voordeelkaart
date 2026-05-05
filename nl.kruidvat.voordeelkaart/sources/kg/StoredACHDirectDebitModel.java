package kg;

import com.adyen.checkout.core.Environment;
import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: renamed from: kg.q, reason: from toString */
/* JADX INFO: compiled from: StoredPaymentMethodModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000f\b\u0080\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0018\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u001c\u0010\rR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001f¨\u0006 "}, d2 = {"Lkg/q;", "Lkg/u;", "", "id", "imageId", "", "isRemovable", "lastFour", "Lcom/adyen/checkout/core/Environment;", "environment", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Lcom/adyen/checkout/core/Environment;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "c", "Z", "d", "()Z", "f", "e", "Lcom/adyen/checkout/core/Environment;", "()Lcom/adyen/checkout/core/Environment;", "drop-in_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class StoredACHDirectDebitModel extends u {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final String id;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final String imageId;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isRemovable;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final String lastFour;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final Environment environment;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoredACHDirectDebitModel(String id2, String imageId, boolean z11, String lastFour, Environment environment) {
        super(null);
        kotlin.jvm.internal.s.i(id2, "id");
        kotlin.jvm.internal.s.i(imageId, "imageId");
        kotlin.jvm.internal.s.i(lastFour, "lastFour");
        kotlin.jvm.internal.s.i(environment, "environment");
        this.id = id2;
        this.imageId = imageId;
        this.isRemovable = z11;
        this.lastFour = lastFour;
        this.environment = environment;
    }

    @Override // kg.u
    /* JADX INFO: renamed from: b, reason: from getter */
    public String getId() {
        return this.id;
    }

    @Override // kg.u
    /* JADX INFO: renamed from: c, reason: from getter */
    public String getImageId() {
        return this.imageId;
    }

    @Override // kg.u
    /* JADX INFO: renamed from: d, reason: from getter */
    public boolean getIsRemovable() {
        return this.isRemovable;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final Environment getEnvironment() {
        return this.environment;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StoredACHDirectDebitModel)) {
            return false;
        }
        StoredACHDirectDebitModel storedACHDirectDebitModel = (StoredACHDirectDebitModel) other;
        return kotlin.jvm.internal.s.e(this.id, storedACHDirectDebitModel.id) && kotlin.jvm.internal.s.e(this.imageId, storedACHDirectDebitModel.imageId) && this.isRemovable == storedACHDirectDebitModel.isRemovable && kotlin.jvm.internal.s.e(this.lastFour, storedACHDirectDebitModel.lastFour) && kotlin.jvm.internal.s.e(this.environment, storedACHDirectDebitModel.environment);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getLastFour() {
        return this.lastFour;
    }

    public int hashCode() {
        return (((((((this.id.hashCode() * 31) + this.imageId.hashCode()) * 31) + Boolean.hashCode(this.isRemovable)) * 31) + this.lastFour.hashCode()) * 31) + this.environment.hashCode();
    }

    public String toString() {
        return "StoredACHDirectDebitModel(id=" + this.id + ", imageId=" + this.imageId + ", isRemovable=" + this.isRemovable + ", lastFour=" + this.lastFour + ", environment=" + this.environment + ")";
    }
}
