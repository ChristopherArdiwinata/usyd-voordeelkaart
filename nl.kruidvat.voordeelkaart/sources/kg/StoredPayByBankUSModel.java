package kg;

import com.adyen.checkout.core.Environment;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.Metadata;

/* JADX INFO: renamed from: kg.s, reason: from toString */
/* JADX INFO: compiled from: StoredPaymentMethodModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0010\b\u0080\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b\u0019\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001d\u0010\u000eR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0017\u001a\u0004\b\u001e\u0010\u000eR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010!¨\u0006\""}, d2 = {"Lkg/s;", "Lkg/u;", "", "id", "imageId", "", "isRemovable", "name", OTUXParamsKeys.OT_UX_DESCRIPTION, "Lcom/adyen/checkout/core/Environment;", "environment", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Lcom/adyen/checkout/core/Environment;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "c", "Z", "d", "()Z", "g", "e", "f", "Lcom/adyen/checkout/core/Environment;", "()Lcom/adyen/checkout/core/Environment;", "drop-in_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class StoredPayByBankUSModel extends u {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final String id;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final String imageId;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isRemovable;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final String name;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final String description;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private final Environment environment;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoredPayByBankUSModel(String id2, String imageId, boolean z11, String name, String str, Environment environment) {
        super(null);
        kotlin.jvm.internal.s.i(id2, "id");
        kotlin.jvm.internal.s.i(imageId, "imageId");
        kotlin.jvm.internal.s.i(name, "name");
        kotlin.jvm.internal.s.i(environment, "environment");
        this.id = id2;
        this.imageId = imageId;
        this.isRemovable = z11;
        this.name = name;
        this.description = str;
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
    public final String getDescription() {
        return this.description;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StoredPayByBankUSModel)) {
            return false;
        }
        StoredPayByBankUSModel storedPayByBankUSModel = (StoredPayByBankUSModel) other;
        return kotlin.jvm.internal.s.e(this.id, storedPayByBankUSModel.id) && kotlin.jvm.internal.s.e(this.imageId, storedPayByBankUSModel.imageId) && this.isRemovable == storedPayByBankUSModel.isRemovable && kotlin.jvm.internal.s.e(this.name, storedPayByBankUSModel.name) && kotlin.jvm.internal.s.e(this.description, storedPayByBankUSModel.description) && kotlin.jvm.internal.s.e(this.environment, storedPayByBankUSModel.environment);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final Environment getEnvironment() {
        return this.environment;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        int iHashCode = ((((((this.id.hashCode() * 31) + this.imageId.hashCode()) * 31) + Boolean.hashCode(this.isRemovable)) * 31) + this.name.hashCode()) * 31;
        String str = this.description;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.environment.hashCode();
    }

    public String toString() {
        return "StoredPayByBankUSModel(id=" + this.id + ", imageId=" + this.imageId + ", isRemovable=" + this.isRemovable + ", name=" + this.name + ", description=" + this.description + ", environment=" + this.environment + ")";
    }
}
