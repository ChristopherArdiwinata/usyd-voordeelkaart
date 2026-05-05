package nl.kruidvat.customer.app.model.gses;

import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: GSESScore.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J9\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001c"}, d2 = {"Lnl/kruidvat/customer/app/model/gses/ProductGSESModel;", "", "generalGroup", "Lnl/kruidvat/customer/app/model/gses/GSESGeneralGroupInfo;", "circularFootprint", "Lnl/kruidvat/customer/app/model/gses/GSESFootprintInfo;", "environmentalFootprint", "healthFootprint", "<init>", "(Lnl/kruidvat/customer/app/model/gses/GSESGeneralGroupInfo;Lnl/kruidvat/customer/app/model/gses/GSESFootprintInfo;Lnl/kruidvat/customer/app/model/gses/GSESFootprintInfo;Lnl/kruidvat/customer/app/model/gses/GSESFootprintInfo;)V", "getGeneralGroup", "()Lnl/kruidvat/customer/app/model/gses/GSESGeneralGroupInfo;", "getCircularFootprint", "()Lnl/kruidvat/customer/app/model/gses/GSESFootprintInfo;", "getEnvironmentalFootprint", "getHealthFootprint", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class ProductGSESModel {
    public static final int $stable = 8;
    private final GSESFootprintInfo circularFootprint;
    private final GSESFootprintInfo environmentalFootprint;
    private final GSESGeneralGroupInfo generalGroup;
    private final GSESFootprintInfo healthFootprint;

    public ProductGSESModel(GSESGeneralGroupInfo gSESGeneralGroupInfo, GSESFootprintInfo gSESFootprintInfo, GSESFootprintInfo gSESFootprintInfo2, GSESFootprintInfo gSESFootprintInfo3) {
        this.generalGroup = gSESGeneralGroupInfo;
        this.circularFootprint = gSESFootprintInfo;
        this.environmentalFootprint = gSESFootprintInfo2;
        this.healthFootprint = gSESFootprintInfo3;
    }

    public static /* synthetic */ ProductGSESModel copy$default(ProductGSESModel productGSESModel, GSESGeneralGroupInfo gSESGeneralGroupInfo, GSESFootprintInfo gSESFootprintInfo, GSESFootprintInfo gSESFootprintInfo2, GSESFootprintInfo gSESFootprintInfo3, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            gSESGeneralGroupInfo = productGSESModel.generalGroup;
        }
        if ((i11 & 2) != 0) {
            gSESFootprintInfo = productGSESModel.circularFootprint;
        }
        if ((i11 & 4) != 0) {
            gSESFootprintInfo2 = productGSESModel.environmentalFootprint;
        }
        if ((i11 & 8) != 0) {
            gSESFootprintInfo3 = productGSESModel.healthFootprint;
        }
        return productGSESModel.copy(gSESGeneralGroupInfo, gSESFootprintInfo, gSESFootprintInfo2, gSESFootprintInfo3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final GSESGeneralGroupInfo getGeneralGroup() {
        return this.generalGroup;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final GSESFootprintInfo getCircularFootprint() {
        return this.circularFootprint;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final GSESFootprintInfo getEnvironmentalFootprint() {
        return this.environmentalFootprint;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final GSESFootprintInfo getHealthFootprint() {
        return this.healthFootprint;
    }

    public final ProductGSESModel copy(GSESGeneralGroupInfo generalGroup, GSESFootprintInfo circularFootprint, GSESFootprintInfo environmentalFootprint, GSESFootprintInfo healthFootprint) {
        return new ProductGSESModel(generalGroup, circularFootprint, environmentalFootprint, healthFootprint);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductGSESModel)) {
            return false;
        }
        ProductGSESModel productGSESModel = (ProductGSESModel) other;
        return s.e(this.generalGroup, productGSESModel.generalGroup) && s.e(this.circularFootprint, productGSESModel.circularFootprint) && s.e(this.environmentalFootprint, productGSESModel.environmentalFootprint) && s.e(this.healthFootprint, productGSESModel.healthFootprint);
    }

    public final GSESFootprintInfo getCircularFootprint() {
        return this.circularFootprint;
    }

    public final GSESFootprintInfo getEnvironmentalFootprint() {
        return this.environmentalFootprint;
    }

    public final GSESGeneralGroupInfo getGeneralGroup() {
        return this.generalGroup;
    }

    public final GSESFootprintInfo getHealthFootprint() {
        return this.healthFootprint;
    }

    public int hashCode() {
        GSESGeneralGroupInfo gSESGeneralGroupInfo = this.generalGroup;
        int iHashCode = (gSESGeneralGroupInfo == null ? 0 : gSESGeneralGroupInfo.hashCode()) * 31;
        GSESFootprintInfo gSESFootprintInfo = this.circularFootprint;
        int iHashCode2 = (iHashCode + (gSESFootprintInfo == null ? 0 : gSESFootprintInfo.hashCode())) * 31;
        GSESFootprintInfo gSESFootprintInfo2 = this.environmentalFootprint;
        int iHashCode3 = (iHashCode2 + (gSESFootprintInfo2 == null ? 0 : gSESFootprintInfo2.hashCode())) * 31;
        GSESFootprintInfo gSESFootprintInfo3 = this.healthFootprint;
        return iHashCode3 + (gSESFootprintInfo3 != null ? gSESFootprintInfo3.hashCode() : 0);
    }

    public String toString() {
        return "ProductGSESModel(generalGroup=" + this.generalGroup + ", circularFootprint=" + this.circularFootprint + ", environmentalFootprint=" + this.environmentalFootprint + ", healthFootprint=" + this.healthFootprint + ")";
    }
}
