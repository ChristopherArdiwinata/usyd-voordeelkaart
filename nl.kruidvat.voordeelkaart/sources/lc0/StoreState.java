package lc0;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.store.StoreStock;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: lc0.q3, reason: from toString */
/* JADX INFO: compiled from: GandalfStates.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJF\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\u00022\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u0017\u001a\u0004\b\u0003\u0010\u0018R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001eR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0017\u001a\u0004\b \u0010\u0018R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u001f\u0010\"¨\u0006#"}, d2 = {"Llc0/q3;", "", "", "isInProgress", "", "error", "Llc0/l3;", "locationAvailability", "isFavorite", "Lcom/ovolab/asw/consumer2/network/model/store/StoreStock;", "nearestStore", "<init>", "(ZLjava/lang/String;Llc0/l3;ZLcom/ovolab/asw/consumer2/network/model/store/StoreStock;)V", "a", "(ZLjava/lang/String;Llc0/l3;ZLcom/ovolab/asw/consumer2/network/model/store/StoreStock;)Llc0/q3;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "()Z", "b", "Ljava/lang/String;", "getError", "c", "Llc0/l3;", "()Llc0/l3;", "d", "e", "Lcom/ovolab/asw/consumer2/network/model/store/StoreStock;", "()Lcom/ovolab/asw/consumer2/network/model/store/StoreStock;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class StoreState {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isInProgress;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final String error;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final LocationAvailability locationAvailability;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isFavorite;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final StoreStock nearestStore;

    public StoreState() {
        this(false, null, null, false, null, 31, null);
    }

    public static /* synthetic */ StoreState b(StoreState storeState, boolean z11, String str, LocationAvailability locationAvailability, boolean z12, StoreStock storeStock, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = storeState.isInProgress;
        }
        if ((i11 & 2) != 0) {
            str = storeState.error;
        }
        if ((i11 & 4) != 0) {
            locationAvailability = storeState.locationAvailability;
        }
        if ((i11 & 8) != 0) {
            z12 = storeState.isFavorite;
        }
        if ((i11 & 16) != 0) {
            storeStock = storeState.nearestStore;
        }
        StoreStock storeStock2 = storeStock;
        LocationAvailability locationAvailability2 = locationAvailability;
        return storeState.a(z11, str, locationAvailability2, z12, storeStock2);
    }

    public final StoreState a(boolean isInProgress, String error, LocationAvailability locationAvailability, boolean isFavorite, StoreStock nearestStore) {
        kotlin.jvm.internal.s.i(locationAvailability, "locationAvailability");
        return new StoreState(isInProgress, error, locationAvailability, isFavorite, nearestStore);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final LocationAvailability getLocationAvailability() {
        return this.locationAvailability;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final StoreStock getNearestStore() {
        return this.nearestStore;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final boolean getIsFavorite() {
        return this.isFavorite;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StoreState)) {
            return false;
        }
        StoreState storeState = (StoreState) other;
        return this.isInProgress == storeState.isInProgress && kotlin.jvm.internal.s.e(this.error, storeState.error) && kotlin.jvm.internal.s.e(this.locationAvailability, storeState.locationAvailability) && this.isFavorite == storeState.isFavorite && kotlin.jvm.internal.s.e(this.nearestStore, storeState.nearestStore);
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.isInProgress) * 31;
        String str = this.error;
        int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.locationAvailability.hashCode()) * 31) + Boolean.hashCode(this.isFavorite)) * 31;
        StoreStock storeStock = this.nearestStore;
        return iHashCode2 + (storeStock != null ? storeStock.hashCode() : 0);
    }

    public String toString() {
        return "StoreState(isInProgress=" + this.isInProgress + ", error=" + this.error + ", locationAvailability=" + this.locationAvailability + ", isFavorite=" + this.isFavorite + ", nearestStore=" + this.nearestStore + ")";
    }

    public StoreState(boolean z11, String str, LocationAvailability locationAvailability, boolean z12, StoreStock storeStock) {
        kotlin.jvm.internal.s.i(locationAvailability, "locationAvailability");
        this.isInProgress = z11;
        this.error = str;
        this.locationAvailability = locationAvailability;
        this.isFavorite = z12;
        this.nearestStore = storeStock;
    }

    public /* synthetic */ StoreState(boolean z11, String str, LocationAvailability locationAvailability, boolean z12, StoreStock storeStock, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? false : z11, (i11 & 2) != 0 ? null : str, (i11 & 4) != 0 ? new LocationAvailability(false, null, 3, null) : locationAvailability, (i11 & 8) != 0 ? false : z12, (i11 & 16) != 0 ? null : storeStock);
    }
}
