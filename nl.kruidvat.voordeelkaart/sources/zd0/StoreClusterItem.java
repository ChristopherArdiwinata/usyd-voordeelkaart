package zd0;

import com.adyen.threeds2.R;
import com.google.android.gms.maps.model.LatLng;
import com.ovolab.asw.consumer2.network.model.store.StoreStock;
import kotlin.Metadata;

/* JADX INFO: renamed from: zd0.i, reason: from toString */
/* JADX INFO: compiled from: StoreFinderHostScreen.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0011\u0010\r\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0011\u0010\u000f\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u000eJ\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u001c\u001a\u0004\b\u001d\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u001e\u001a\u0004\b\u001f\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b \u0010\u001e\u001a\u0004\b!\u0010\u000eR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b \u0010$¨\u0006%"}, d2 = {"Lzd0/i;", "Lex/b;", "Lcom/google/android/gms/maps/model/LatLng;", "itemPosition", "", "itemTitle", "itemSnippet", "Lcom/ovolab/asw/consumer2/network/model/store/StoreStock;", "store", "<init>", "(Lcom/google/android/gms/maps/model/LatLng;Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/store/StoreStock;)V", "getPosition", "()Lcom/google/android/gms/maps/model/LatLng;", "getTitle", "()Ljava/lang/String;", "b", "", "a", "()Ljava/lang/Float;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/google/android/gms/maps/model/LatLng;", "getItemPosition", "Ljava/lang/String;", "getItemTitle", "c", "getItemSnippet", "d", "Lcom/ovolab/asw/consumer2/network/model/store/StoreStock;", "()Lcom/ovolab/asw/consumer2/network/model/store/StoreStock;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class StoreClusterItem implements ex.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final LatLng itemPosition;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final String itemTitle;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final String itemSnippet;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final StoreStock store;

    public StoreClusterItem(LatLng itemPosition, String itemTitle, String itemSnippet, StoreStock store) {
        kotlin.jvm.internal.s.i(itemPosition, "itemPosition");
        kotlin.jvm.internal.s.i(itemTitle, "itemTitle");
        kotlin.jvm.internal.s.i(itemSnippet, "itemSnippet");
        kotlin.jvm.internal.s.i(store, "store");
        this.itemPosition = itemPosition;
        this.itemTitle = itemTitle;
        this.itemSnippet = itemSnippet;
        this.store = store;
    }

    @Override // ex.b
    public Float a() {
        return Float.valueOf(0.0f);
    }

    @Override // ex.b
    public String b() {
        return null;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final StoreStock getStore() {
        return this.store;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StoreClusterItem)) {
            return false;
        }
        StoreClusterItem storeClusterItem = (StoreClusterItem) other;
        return kotlin.jvm.internal.s.e(this.itemPosition, storeClusterItem.itemPosition) && kotlin.jvm.internal.s.e(this.itemTitle, storeClusterItem.itemTitle) && kotlin.jvm.internal.s.e(this.itemSnippet, storeClusterItem.itemSnippet) && kotlin.jvm.internal.s.e(this.store, storeClusterItem.store);
    }

    @Override // ex.b
    /* JADX INFO: renamed from: getPosition, reason: from getter */
    public LatLng getItemPosition() {
        return this.itemPosition;
    }

    @Override // ex.b
    public String getTitle() {
        return null;
    }

    public int hashCode() {
        return (((((this.itemPosition.hashCode() * 31) + this.itemTitle.hashCode()) * 31) + this.itemSnippet.hashCode()) * 31) + this.store.hashCode();
    }

    public String toString() {
        return "StoreClusterItem(itemPosition=" + this.itemPosition + ", itemTitle=" + this.itemTitle + ", itemSnippet=" + this.itemSnippet + ", store=" + this.store + ")";
    }
}
