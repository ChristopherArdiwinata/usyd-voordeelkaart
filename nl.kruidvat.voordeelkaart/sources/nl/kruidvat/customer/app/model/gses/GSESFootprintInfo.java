package nl.kruidvat.customer.app.model.gses;

import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.product.GSESItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: GSESScore.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lnl/kruidvat/customer/app/model/gses/GSESFootprintInfo;", "", "info", "Lnl/kruidvat/customer/app/model/gses/GSESData;", "items", "", "Lcom/ovolab/asw/consumer2/network/model/product/GSESItem;", "<init>", "(Lnl/kruidvat/customer/app/model/gses/GSESData;Ljava/util/List;)V", "getInfo", "()Lnl/kruidvat/customer/app/model/gses/GSESData;", "getItems", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class GSESFootprintInfo {
    public static final int $stable = 8;
    private final GSESData info;
    private final List<GSESItem> items;

    public GSESFootprintInfo(GSESData gSESData, List<GSESItem> list) {
        this.info = gSESData;
        this.items = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GSESFootprintInfo copy$default(GSESFootprintInfo gSESFootprintInfo, GSESData gSESData, List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            gSESData = gSESFootprintInfo.info;
        }
        if ((i11 & 2) != 0) {
            list = gSESFootprintInfo.items;
        }
        return gSESFootprintInfo.copy(gSESData, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final GSESData getInfo() {
        return this.info;
    }

    public final List<GSESItem> component2() {
        return this.items;
    }

    public final GSESFootprintInfo copy(GSESData info, List<GSESItem> items) {
        return new GSESFootprintInfo(info, items);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GSESFootprintInfo)) {
            return false;
        }
        GSESFootprintInfo gSESFootprintInfo = (GSESFootprintInfo) other;
        return s.e(this.info, gSESFootprintInfo.info) && s.e(this.items, gSESFootprintInfo.items);
    }

    public final GSESData getInfo() {
        return this.info;
    }

    public final List<GSESItem> getItems() {
        return this.items;
    }

    public int hashCode() {
        GSESData gSESData = this.info;
        int iHashCode = (gSESData == null ? 0 : gSESData.hashCode()) * 31;
        List<GSESItem> list = this.items;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "GSESFootprintInfo(info=" + this.info + ", items=" + this.items + ")";
    }
}
