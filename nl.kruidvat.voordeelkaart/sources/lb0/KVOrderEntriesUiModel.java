package lb0;

import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import ib0.KVOnlineOrderEntryUiModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import sb0.n6;

/* JADX INFO: renamed from: lb0.f, reason: from toString */
/* JADX INFO: compiled from: KVOrderEntriesUiModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0018\b\u0087\b\u0018\u00002\u00020\u0001Bs\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u0019\u001a\u00020\u00052\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0014R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001c\u001a\u0004\b\u001f\u0010\u0014R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001c\u001a\u0004\b$\u0010\u0014R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b$\u0010\u001c\u001a\u0004\b%\u0010\u0014R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\"\u0010&\u001a\u0004\b'\u0010(R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b%\u0010)\u001a\u0004\b\u001e\u0010*R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001c\u001a\u0004\b\u001b\u0010\u0014R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0006¢\u0006\f\n\u0004\b'\u0010+\u001a\u0004\b \u0010,¨\u0006-"}, d2 = {"Llb0/f;", "", "", OTUXParamsKeys.OT_UX_TITLE, "seller", "", "showTooltip", "shopId", "store", "Lsb0/n6;", "type", "Led0/i;", "consignmentStatus", "consignmentId", "", "Lib0/j;", "entries", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Lsb0/n6;Led0/i;Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "h", "b", "d", "c", "Z", "f", "()Z", "e", "g", "Lsb0/n6;", "i", "()Lsb0/n6;", "Led0/i;", "()Led0/i;", "Ljava/util/List;", "()Ljava/util/List;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class KVOrderEntriesUiModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final String title;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final String seller;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean showTooltip;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final String shopId;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final String store;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private final n6 type;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    private final ed0.i consignmentStatus;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
    private final String consignmentId;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<KVOnlineOrderEntryUiModel> entries;

    public KVOrderEntriesUiModel(String str, String str2, boolean z11, String str3, String str4, n6 n6Var, ed0.i iVar, String str5, List<KVOnlineOrderEntryUiModel> entries) {
        s.i(entries, "entries");
        this.title = str;
        this.seller = str2;
        this.showTooltip = z11;
        this.shopId = str3;
        this.store = str4;
        this.type = n6Var;
        this.consignmentStatus = iVar;
        this.consignmentId = str5;
        this.entries = entries;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getConsignmentId() {
        return this.consignmentId;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final ed0.i getConsignmentStatus() {
        return this.consignmentStatus;
    }

    public final List<KVOnlineOrderEntryUiModel> c() {
        return this.entries;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getSeller() {
        return this.seller;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getShopId() {
        return this.shopId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof KVOrderEntriesUiModel)) {
            return false;
        }
        KVOrderEntriesUiModel kVOrderEntriesUiModel = (KVOrderEntriesUiModel) other;
        return s.e(this.title, kVOrderEntriesUiModel.title) && s.e(this.seller, kVOrderEntriesUiModel.seller) && this.showTooltip == kVOrderEntriesUiModel.showTooltip && s.e(this.shopId, kVOrderEntriesUiModel.shopId) && s.e(this.store, kVOrderEntriesUiModel.store) && this.type == kVOrderEntriesUiModel.type && this.consignmentStatus == kVOrderEntriesUiModel.consignmentStatus && s.e(this.consignmentId, kVOrderEntriesUiModel.consignmentId) && s.e(this.entries, kVOrderEntriesUiModel.entries);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final boolean getShowTooltip() {
        return this.showTooltip;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getStore() {
        return this.store;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.seller;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + Boolean.hashCode(this.showTooltip)) * 31;
        String str3 = this.shopId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.store;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        n6 n6Var = this.type;
        int iHashCode5 = (iHashCode4 + (n6Var == null ? 0 : n6Var.hashCode())) * 31;
        ed0.i iVar = this.consignmentStatus;
        int iHashCode6 = (iHashCode5 + (iVar == null ? 0 : iVar.hashCode())) * 31;
        String str5 = this.consignmentId;
        return ((iHashCode6 + (str5 != null ? str5.hashCode() : 0)) * 31) + this.entries.hashCode();
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final n6 getType() {
        return this.type;
    }

    public String toString() {
        return "KVOrderEntriesUiModel(title=" + this.title + ", seller=" + this.seller + ", showTooltip=" + this.showTooltip + ", shopId=" + this.shopId + ", store=" + this.store + ", type=" + this.type + ", consignmentStatus=" + this.consignmentStatus + ", consignmentId=" + this.consignmentId + ", entries=" + this.entries + ")";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ KVOrderEntriesUiModel(String str, String str2, boolean z11, String str3, String str4, n6 n6Var, ed0.i iVar, String str5, List list, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        List list2;
        String str6;
        str = (i11 & 1) != 0 ? null : str;
        str2 = (i11 & 2) != 0 ? null : str2;
        z11 = (i11 & 4) != 0 ? false : z11;
        str3 = (i11 & 8) != 0 ? null : str3;
        str4 = (i11 & 16) != 0 ? null : str4;
        n6Var = (i11 & 32) != 0 ? null : n6Var;
        iVar = (i11 & 64) != 0 ? null : iVar;
        if ((i11 & 128) != 0) {
            list2 = list;
            str6 = null;
        } else {
            list2 = list;
            str6 = str5;
        }
        this(str, str2, z11, str3, str4, n6Var, iVar, str6, list2);
    }
}
