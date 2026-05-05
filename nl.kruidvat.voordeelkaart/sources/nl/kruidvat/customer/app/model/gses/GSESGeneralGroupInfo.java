package nl.kruidvat.customer.app.model.gses;

import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: GSESScore.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003JC\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u001f"}, d2 = {"Lnl/kruidvat/customer/app/model/gses/GSESGeneralGroupInfo;", "", "gsesProductImpactRating", "Lnl/kruidvat/customer/app/model/gses/GSESScoreEnum;", "gsesProductImpactRatingPerc", "Lnl/kruidvat/customer/app/model/gses/GSESData;", "gsesGPCClassAverage", "gtinToGPCClassification", "gsesCradleToGate", "<init>", "(Lnl/kruidvat/customer/app/model/gses/GSESScoreEnum;Lnl/kruidvat/customer/app/model/gses/GSESData;Lnl/kruidvat/customer/app/model/gses/GSESData;Lnl/kruidvat/customer/app/model/gses/GSESData;Lnl/kruidvat/customer/app/model/gses/GSESData;)V", "getGsesProductImpactRating", "()Lnl/kruidvat/customer/app/model/gses/GSESScoreEnum;", "getGsesProductImpactRatingPerc", "()Lnl/kruidvat/customer/app/model/gses/GSESData;", "getGsesGPCClassAverage", "getGtinToGPCClassification", "getGsesCradleToGate", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class GSESGeneralGroupInfo {
    public static final int $stable = 0;
    private final GSESData gsesCradleToGate;
    private final GSESData gsesGPCClassAverage;
    private final GSESScoreEnum gsesProductImpactRating;
    private final GSESData gsesProductImpactRatingPerc;
    private final GSESData gtinToGPCClassification;

    public GSESGeneralGroupInfo(GSESScoreEnum gsesProductImpactRating, GSESData gSESData, GSESData gSESData2, GSESData gSESData3, GSESData gSESData4) {
        s.i(gsesProductImpactRating, "gsesProductImpactRating");
        this.gsesProductImpactRating = gsesProductImpactRating;
        this.gsesProductImpactRatingPerc = gSESData;
        this.gsesGPCClassAverage = gSESData2;
        this.gtinToGPCClassification = gSESData3;
        this.gsesCradleToGate = gSESData4;
    }

    public static /* synthetic */ GSESGeneralGroupInfo copy$default(GSESGeneralGroupInfo gSESGeneralGroupInfo, GSESScoreEnum gSESScoreEnum, GSESData gSESData, GSESData gSESData2, GSESData gSESData3, GSESData gSESData4, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            gSESScoreEnum = gSESGeneralGroupInfo.gsesProductImpactRating;
        }
        if ((i11 & 2) != 0) {
            gSESData = gSESGeneralGroupInfo.gsesProductImpactRatingPerc;
        }
        if ((i11 & 4) != 0) {
            gSESData2 = gSESGeneralGroupInfo.gsesGPCClassAverage;
        }
        if ((i11 & 8) != 0) {
            gSESData3 = gSESGeneralGroupInfo.gtinToGPCClassification;
        }
        if ((i11 & 16) != 0) {
            gSESData4 = gSESGeneralGroupInfo.gsesCradleToGate;
        }
        GSESData gSESData5 = gSESData4;
        GSESData gSESData6 = gSESData2;
        return gSESGeneralGroupInfo.copy(gSESScoreEnum, gSESData, gSESData6, gSESData3, gSESData5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final GSESScoreEnum getGsesProductImpactRating() {
        return this.gsesProductImpactRating;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final GSESData getGsesProductImpactRatingPerc() {
        return this.gsesProductImpactRatingPerc;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final GSESData getGsesGPCClassAverage() {
        return this.gsesGPCClassAverage;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final GSESData getGtinToGPCClassification() {
        return this.gtinToGPCClassification;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final GSESData getGsesCradleToGate() {
        return this.gsesCradleToGate;
    }

    public final GSESGeneralGroupInfo copy(GSESScoreEnum gsesProductImpactRating, GSESData gsesProductImpactRatingPerc, GSESData gsesGPCClassAverage, GSESData gtinToGPCClassification, GSESData gsesCradleToGate) {
        s.i(gsesProductImpactRating, "gsesProductImpactRating");
        return new GSESGeneralGroupInfo(gsesProductImpactRating, gsesProductImpactRatingPerc, gsesGPCClassAverage, gtinToGPCClassification, gsesCradleToGate);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GSESGeneralGroupInfo)) {
            return false;
        }
        GSESGeneralGroupInfo gSESGeneralGroupInfo = (GSESGeneralGroupInfo) other;
        return this.gsesProductImpactRating == gSESGeneralGroupInfo.gsesProductImpactRating && s.e(this.gsesProductImpactRatingPerc, gSESGeneralGroupInfo.gsesProductImpactRatingPerc) && s.e(this.gsesGPCClassAverage, gSESGeneralGroupInfo.gsesGPCClassAverage) && s.e(this.gtinToGPCClassification, gSESGeneralGroupInfo.gtinToGPCClassification) && s.e(this.gsesCradleToGate, gSESGeneralGroupInfo.gsesCradleToGate);
    }

    public final GSESData getGsesCradleToGate() {
        return this.gsesCradleToGate;
    }

    public final GSESData getGsesGPCClassAverage() {
        return this.gsesGPCClassAverage;
    }

    public final GSESScoreEnum getGsesProductImpactRating() {
        return this.gsesProductImpactRating;
    }

    public final GSESData getGsesProductImpactRatingPerc() {
        return this.gsesProductImpactRatingPerc;
    }

    public final GSESData getGtinToGPCClassification() {
        return this.gtinToGPCClassification;
    }

    public int hashCode() {
        int iHashCode = this.gsesProductImpactRating.hashCode() * 31;
        GSESData gSESData = this.gsesProductImpactRatingPerc;
        int iHashCode2 = (iHashCode + (gSESData == null ? 0 : gSESData.hashCode())) * 31;
        GSESData gSESData2 = this.gsesGPCClassAverage;
        int iHashCode3 = (iHashCode2 + (gSESData2 == null ? 0 : gSESData2.hashCode())) * 31;
        GSESData gSESData3 = this.gtinToGPCClassification;
        int iHashCode4 = (iHashCode3 + (gSESData3 == null ? 0 : gSESData3.hashCode())) * 31;
        GSESData gSESData4 = this.gsesCradleToGate;
        return iHashCode4 + (gSESData4 != null ? gSESData4.hashCode() : 0);
    }

    public String toString() {
        return "GSESGeneralGroupInfo(gsesProductImpactRating=" + this.gsesProductImpactRating + ", gsesProductImpactRatingPerc=" + this.gsesProductImpactRatingPerc + ", gsesGPCClassAverage=" + this.gsesGPCClassAverage + ", gtinToGPCClassification=" + this.gtinToGPCClassification + ", gsesCradleToGate=" + this.gsesCradleToGate + ")";
    }
}
