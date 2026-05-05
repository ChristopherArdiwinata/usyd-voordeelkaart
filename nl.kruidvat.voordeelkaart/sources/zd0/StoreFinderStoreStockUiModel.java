package zd0;

import com.adyen.threeds2.R;
import com.google.android.gms.maps.model.LatLng;
import com.ovolab.asw.consumer2.network.model.GeoPoint;
import com.ovolab.asw.consumer2.network.model.store.OpeningSchedule;
import com.ovolab.asw.consumer2.network.model.store.StoreStock;
import com.ovolab.asw.consumer2.network.model.store.WeekdayOpening;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import lb0.KVWeekdayOpeningUiModel;

/* JADX INFO: renamed from: zd0.f1, reason: from toString */
/* JADX INFO: compiled from: StoreFinderStoreStockUiModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\nJ#\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u0011J\u0013\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010!\u001a\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Lzd0/f1;", "", "Lcom/ovolab/asw/consumer2/network/model/store/StoreStock;", "storeStock", "Lcom/google/android/gms/maps/model/LatLng;", "userPosition", "<init>", "(Lcom/ovolab/asw/consumer2/network/model/store/StoreStock;Lcom/google/android/gms/maps/model/LatLng;)V", "", "a", "(Lcom/google/android/gms/maps/model/LatLng;)Ljava/lang/Integer;", "Landroid/content/Context;", "context", "", "", "Lv4/r1;", "c", "(Landroid/content/Context;)Ljava/util/Map;", "", "Llb0/k;", "d", "()Ljava/util/List;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/ovolab/asw/consumer2/network/model/store/StoreStock;", "b", "()Lcom/ovolab/asw/consumer2/network/model/store/StoreStock;", "Lcom/google/android/gms/maps/model/LatLng;", "getUserPosition", "()Lcom/google/android/gms/maps/model/LatLng;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class StoreFinderStoreStockUiModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final StoreStock storeStock;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final LatLng userPosition;

    public StoreFinderStoreStockUiModel(StoreStock storeStock, LatLng latLng) {
        kotlin.jvm.internal.s.i(storeStock, "storeStock");
        this.storeStock = storeStock;
        this.userPosition = latLng;
    }

    public final Integer a(LatLng userPosition) {
        GeoPoint geoPoint;
        Double latitude;
        Double longitude;
        if (userPosition != null && (geoPoint = this.storeStock.getGeoPoint()) != null && (latitude = geoPoint.getLatitude()) != null) {
            double dDoubleValue = latitude.doubleValue();
            GeoPoint geoPoint2 = this.storeStock.getGeoPoint();
            if (geoPoint2 != null && (longitude = geoPoint2.getLongitude()) != null) {
                return Integer.valueOf(((int) dx.f.b(new LatLng(dDoubleValue, longitude.doubleValue()), userPosition)) / 1000);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final StoreStock getStoreStock() {
        return this.storeStock;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x009d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Map<java.lang.String, v4.r1> c(android.content.Context r9) {
        /*
            Method dump skipped, instruction units count: 338
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: zd0.StoreFinderStoreStockUiModel.c(android.content.Context):java.util.Map");
    }

    public final List<KVWeekdayOpeningUiModel> d() {
        OpeningSchedule openingHours = this.storeStock.getOpeningHours();
        List<WeekdayOpening> weekDayOpeningList = openingHours != null ? openingHours.getWeekDayOpeningList() : null;
        if (weekDayOpeningList == null) {
            weekDayOpeningList = kotlin.collections.u.n();
        }
        ArrayList arrayList = new ArrayList(kotlin.collections.u.y(weekDayOpeningList, 10));
        Iterator<T> it = weekDayOpeningList.iterator();
        while (it.hasNext()) {
            arrayList.add(lb0.e.b((WeekdayOpening) it.next()));
        }
        return arrayList;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StoreFinderStoreStockUiModel)) {
            return false;
        }
        StoreFinderStoreStockUiModel storeFinderStoreStockUiModel = (StoreFinderStoreStockUiModel) other;
        return kotlin.jvm.internal.s.e(this.storeStock, storeFinderStoreStockUiModel.storeStock) && kotlin.jvm.internal.s.e(this.userPosition, storeFinderStoreStockUiModel.userPosition);
    }

    public int hashCode() {
        int iHashCode = this.storeStock.hashCode() * 31;
        LatLng latLng = this.userPosition;
        return iHashCode + (latLng == null ? 0 : latLng.hashCode());
    }

    public String toString() {
        return "StoreFinderStoreStockUiModel(storeStock=" + this.storeStock + ", userPosition=" + this.userPosition + ")";
    }

    public /* synthetic */ StoreFinderStoreStockUiModel(StoreStock storeStock, LatLng latLng, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(storeStock, (i11 & 2) != 0 ? null : latLng);
    }
}
