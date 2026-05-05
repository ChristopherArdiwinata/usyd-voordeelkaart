package yd0;

import android.content.Context;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.store.OpeningSchedule;
import com.ovolab.asw.consumer2.network.model.store.StoreStock;
import com.ovolab.asw.consumer2.network.model.store.WeekdayOpening;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import lb0.KVWeekdayOpeningUiModel;

/* JADX INFO: renamed from: yd0.p2, reason: from toString */
/* JADX INFO: compiled from: StoreStockUiModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0013\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u0018\u0010!¨\u0006\""}, d2 = {"Lyd0/p2;", "", "Landroid/content/Context;", "context", "Lcom/ovolab/asw/consumer2/network/model/store/StoreStock;", "storeStock", "Lyd0/v;", "pickupStoreResponse", "<init>", "(Landroid/content/Context;Lcom/ovolab/asw/consumer2/network/model/store/StoreStock;Lyd0/v;)V", "", "Llb0/k;", "b", "()Ljava/util/List;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Lcom/ovolab/asw/consumer2/network/model/store/StoreStock;", "getStoreStock", "()Lcom/ovolab/asw/consumer2/network/model/store/StoreStock;", "c", "Lyd0/v;", "()Lyd0/v;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class StoreStockUiModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final StoreStock storeStock;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final PickupStoreResponseUiModel pickupStoreResponse;

    public StoreStockUiModel(Context context, StoreStock storeStock, PickupStoreResponseUiModel pickupStoreResponse) {
        kotlin.jvm.internal.s.i(context, "context");
        kotlin.jvm.internal.s.i(storeStock, "storeStock");
        kotlin.jvm.internal.s.i(pickupStoreResponse, "pickupStoreResponse");
        this.context = context;
        this.storeStock = storeStock;
        this.pickupStoreResponse = pickupStoreResponse;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final PickupStoreResponseUiModel getPickupStoreResponse() {
        return this.pickupStoreResponse;
    }

    public final List<KVWeekdayOpeningUiModel> b() {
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
        if (!(other instanceof StoreStockUiModel)) {
            return false;
        }
        StoreStockUiModel storeStockUiModel = (StoreStockUiModel) other;
        return kotlin.jvm.internal.s.e(this.context, storeStockUiModel.context) && kotlin.jvm.internal.s.e(this.storeStock, storeStockUiModel.storeStock) && kotlin.jvm.internal.s.e(this.pickupStoreResponse, storeStockUiModel.pickupStoreResponse);
    }

    public int hashCode() {
        return (((this.context.hashCode() * 31) + this.storeStock.hashCode()) * 31) + this.pickupStoreResponse.hashCode();
    }

    public String toString() {
        return "StoreStockUiModel(context=" + this.context + ", storeStock=" + this.storeStock + ", pickupStoreResponse=" + this.pickupStoreResponse + ")";
    }
}
