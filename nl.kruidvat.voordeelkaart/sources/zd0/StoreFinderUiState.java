package zd0;

import com.adyen.threeds2.R;
import com.google.android.gms.maps.model.LatLng;
import com.ovolab.asw.consumer2.network.model.user.User;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import fa0.UIError;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import sb0.x7;

/* JADX INFO: renamed from: zd0.h1, reason: from toString */
/* JADX INFO: compiled from: StoreFinderViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b(\b\u0087\b\u0018\u00002\u00020\u0001B¹\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\f\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u000e\u0012\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\r\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u001a\u0010\u001bJÂ\u0001\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\f\u001a\u00020\u00022\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u000e2\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\r2\b\b\u0002\u0010\u0017\u001a\u00020\u00022\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010!\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010$\u001a\u00020\u00022\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b$\u0010%R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010&\u001a\u0004\b'\u0010(R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u0010\u001fR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b/\u00104\u001a\u0004\b5\u00106R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b7\u0010&\u001a\u0004\b8\u0010(R\u001f\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b-\u0010;R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?R\u001f\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b5\u0010:\u001a\u0004\b<\u0010;R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b1\u00106R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\b7\u0010BR\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\r8\u0006¢\u0006\f\n\u0004\b'\u0010:\u001a\u0004\b9\u0010;R\u0017\u0010\u0017\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bC\u0010&\u001a\u0004\b@\u0010(R\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G¨\u0006H"}, d2 = {"Lzd0/h1;", "", "", "isLoading", "Lfa0/d;", "error", "Lzd0/j;", "destination", "", "userPositionAddress", "Lcom/google/android/gms/maps/model/LatLng;", "userPosition", "showEmptyPage", "", "Lzd0/f1;", "closestStores", "", "timestamp", "storesList", "defaultMapCoordinates", "storeDetails", "Lsb0/x7;", "storeServices", "isFetchingPosition", "Lcom/ovolab/asw/consumer2/network/model/user/User;", "user", "<init>", "(ZLfa0/d;Lzd0/j;Ljava/lang/String;Lcom/google/android/gms/maps/model/LatLng;ZLjava/util/List;Ljava/lang/Long;Ljava/util/List;Lcom/google/android/gms/maps/model/LatLng;Lzd0/f1;Ljava/util/List;ZLcom/ovolab/asw/consumer2/network/model/user/User;)V", "a", "(ZLfa0/d;Lzd0/j;Ljava/lang/String;Lcom/google/android/gms/maps/model/LatLng;ZLjava/util/List;Ljava/lang/Long;Ljava/util/List;Lcom/google/android/gms/maps/model/LatLng;Lzd0/f1;Ljava/util/List;ZLcom/ovolab/asw/consumer2/network/model/user/User;)Lzd0/h1;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "l", "()Z", "b", "Lfa0/d;", "getError", "()Lfa0/d;", "c", "Lzd0/j;", "e", "()Lzd0/j;", "d", "Ljava/lang/String;", "j", "Lcom/google/android/gms/maps/model/LatLng;", "i", "()Lcom/google/android/gms/maps/model/LatLng;", "f", "getShowEmptyPage", "g", "Ljava/util/List;", "()Ljava/util/List;", "h", "Ljava/lang/Long;", "getTimestamp", "()Ljava/lang/Long;", "k", "Lzd0/f1;", "()Lzd0/f1;", "m", "n", "Lcom/ovolab/asw/consumer2/network/model/user/User;", "getUser", "()Lcom/ovolab/asw/consumer2/network/model/user/User;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class StoreFinderUiState {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isLoading;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final UIError error;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final j destination;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final String userPositionAddress;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final LatLng userPosition;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean showEmptyPage;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<StoreFinderStoreStockUiModel> closestStores;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
    private final Long timestamp;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<StoreFinderStoreStockUiModel> storesList;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata and from toString */
    private final LatLng defaultMapCoordinates;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata and from toString */
    private final StoreFinderStoreStockUiModel storeDetails;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<x7> storeServices;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isFetchingPosition;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata and from toString */
    private final User user;

    public StoreFinderUiState() {
        this(false, null, null, null, null, false, null, null, null, null, null, null, false, null, 16383, null);
    }

    public final StoreFinderUiState a(boolean isLoading, UIError error, j destination, String userPositionAddress, LatLng userPosition, boolean showEmptyPage, List<StoreFinderStoreStockUiModel> closestStores, Long timestamp, List<StoreFinderStoreStockUiModel> storesList, LatLng defaultMapCoordinates, StoreFinderStoreStockUiModel storeDetails, List<? extends x7> storeServices, boolean isFetchingPosition, User user) {
        kotlin.jvm.internal.s.i(storeServices, "storeServices");
        return new StoreFinderUiState(isLoading, error, destination, userPositionAddress, userPosition, showEmptyPage, closestStores, timestamp, storesList, defaultMapCoordinates, storeDetails, storeServices, isFetchingPosition, user);
    }

    public final List<StoreFinderStoreStockUiModel> c() {
        return this.closestStores;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final LatLng getDefaultMapCoordinates() {
        return this.defaultMapCoordinates;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final j getDestination() {
        return this.destination;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StoreFinderUiState)) {
            return false;
        }
        StoreFinderUiState storeFinderUiState = (StoreFinderUiState) other;
        return this.isLoading == storeFinderUiState.isLoading && kotlin.jvm.internal.s.e(this.error, storeFinderUiState.error) && this.destination == storeFinderUiState.destination && kotlin.jvm.internal.s.e(this.userPositionAddress, storeFinderUiState.userPositionAddress) && kotlin.jvm.internal.s.e(this.userPosition, storeFinderUiState.userPosition) && this.showEmptyPage == storeFinderUiState.showEmptyPage && kotlin.jvm.internal.s.e(this.closestStores, storeFinderUiState.closestStores) && kotlin.jvm.internal.s.e(this.timestamp, storeFinderUiState.timestamp) && kotlin.jvm.internal.s.e(this.storesList, storeFinderUiState.storesList) && kotlin.jvm.internal.s.e(this.defaultMapCoordinates, storeFinderUiState.defaultMapCoordinates) && kotlin.jvm.internal.s.e(this.storeDetails, storeFinderUiState.storeDetails) && kotlin.jvm.internal.s.e(this.storeServices, storeFinderUiState.storeServices) && this.isFetchingPosition == storeFinderUiState.isFetchingPosition && kotlin.jvm.internal.s.e(this.user, storeFinderUiState.user);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final StoreFinderStoreStockUiModel getStoreDetails() {
        return this.storeDetails;
    }

    public final List<x7> g() {
        return this.storeServices;
    }

    public final List<StoreFinderStoreStockUiModel> h() {
        return this.storesList;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.isLoading) * 31;
        UIError uIError = this.error;
        int iHashCode2 = (iHashCode + (uIError == null ? 0 : uIError.hashCode())) * 31;
        j jVar = this.destination;
        int iHashCode3 = (iHashCode2 + (jVar == null ? 0 : jVar.hashCode())) * 31;
        String str = this.userPositionAddress;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        LatLng latLng = this.userPosition;
        int iHashCode5 = (((iHashCode4 + (latLng == null ? 0 : latLng.hashCode())) * 31) + Boolean.hashCode(this.showEmptyPage)) * 31;
        List<StoreFinderStoreStockUiModel> list = this.closestStores;
        int iHashCode6 = (iHashCode5 + (list == null ? 0 : list.hashCode())) * 31;
        Long l11 = this.timestamp;
        int iHashCode7 = (iHashCode6 + (l11 == null ? 0 : l11.hashCode())) * 31;
        List<StoreFinderStoreStockUiModel> list2 = this.storesList;
        int iHashCode8 = (iHashCode7 + (list2 == null ? 0 : list2.hashCode())) * 31;
        LatLng latLng2 = this.defaultMapCoordinates;
        int iHashCode9 = (iHashCode8 + (latLng2 == null ? 0 : latLng2.hashCode())) * 31;
        StoreFinderStoreStockUiModel storeFinderStoreStockUiModel = this.storeDetails;
        int iHashCode10 = (((((iHashCode9 + (storeFinderStoreStockUiModel == null ? 0 : storeFinderStoreStockUiModel.hashCode())) * 31) + this.storeServices.hashCode()) * 31) + Boolean.hashCode(this.isFetchingPosition)) * 31;
        User user = this.user;
        return iHashCode10 + (user != null ? user.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final LatLng getUserPosition() {
        return this.userPosition;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getUserPositionAddress() {
        return this.userPositionAddress;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final boolean getIsFetchingPosition() {
        return this.isFetchingPosition;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final boolean getIsLoading() {
        return this.isLoading;
    }

    public String toString() {
        return "StoreFinderUiState(isLoading=" + this.isLoading + ", error=" + this.error + ", destination=" + this.destination + ", userPositionAddress=" + this.userPositionAddress + ", userPosition=" + this.userPosition + ", showEmptyPage=" + this.showEmptyPage + ", closestStores=" + this.closestStores + ", timestamp=" + this.timestamp + ", storesList=" + this.storesList + ", defaultMapCoordinates=" + this.defaultMapCoordinates + ", storeDetails=" + this.storeDetails + ", storeServices=" + this.storeServices + ", isFetchingPosition=" + this.isFetchingPosition + ", user=" + this.user + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public StoreFinderUiState(boolean z11, UIError uIError, j jVar, String str, LatLng latLng, boolean z12, List<StoreFinderStoreStockUiModel> list, Long l11, List<StoreFinderStoreStockUiModel> list2, LatLng latLng2, StoreFinderStoreStockUiModel storeFinderStoreStockUiModel, List<? extends x7> storeServices, boolean z13, User user) {
        kotlin.jvm.internal.s.i(storeServices, "storeServices");
        this.isLoading = z11;
        this.error = uIError;
        this.destination = jVar;
        this.userPositionAddress = str;
        this.userPosition = latLng;
        this.showEmptyPage = z12;
        this.closestStores = list;
        this.timestamp = l11;
        this.storesList = list2;
        this.defaultMapCoordinates = latLng2;
        this.storeDetails = storeFinderStoreStockUiModel;
        this.storeServices = storeServices;
        this.isFetchingPosition = z13;
        this.user = user;
    }

    public /* synthetic */ StoreFinderUiState(boolean z11, UIError uIError, j jVar, String str, LatLng latLng, boolean z12, List list, Long l11, List list2, LatLng latLng2, StoreFinderStoreStockUiModel storeFinderStoreStockUiModel, List list3, boolean z13, User user, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? false : z11, (i11 & 2) != 0 ? null : uIError, (i11 & 4) != 0 ? null : jVar, (i11 & 8) != 0 ? null : str, (i11 & 16) != 0 ? null : latLng, (i11 & 32) != 0 ? false : z12, (i11 & 64) != 0 ? null : list, (i11 & 128) != 0 ? null : l11, (i11 & 256) != 0 ? null : list2, (i11 & 512) != 0 ? null : latLng2, (i11 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? null : storeFinderStoreStockUiModel, (i11 & 2048) != 0 ? kotlin.collections.u.n() : list3, (i11 & 4096) == 0 ? z13 : false, (i11 & 8192) != 0 ? null : user);
    }
}
