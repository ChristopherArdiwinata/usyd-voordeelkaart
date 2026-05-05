package ed0;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.contact.ContactReason;
import com.ovolab.asw.consumer2.network.model.user.User;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import fa0.UIError;
import ib0.KVOnlineOrderEntryUiModel;
import ib0.MarketplaceSellerInfoUiModel;
import ie0.ProductUiState;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import lb0.KVOrderDetailUiModel;
import lb0.KVOrderEntriesUiModel;

/* JADX INFO: renamed from: ed0.p3, reason: from toString */
/* JADX INFO: compiled from: OrderDetailsViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b*\b\u0087\b\u0018\u00002\u00020\u0001B\u0085\u0002\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\n\u0012\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\n\u0012\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\n\u0012\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\n\u0012\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\n\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\u0010\b\u0002\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\n\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\n\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u0002¢\u0006\u0004\b \u0010!J\u008e\u0002\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\n2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\n2\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\n2\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\n2\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\n2\b\b\u0002\u0010\u0015\u001a\u00020\u00022\b\b\u0002\u0010\u0016\u001a\u00020\u00022\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0010\b\u0002\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\n2\b\b\u0002\u0010\u001b\u001a\u00020\u00022\u0010\b\u0002\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\n2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\b\u0002\u0010\u001f\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010%\u001a\u00020$HÖ\u0001¢\u0006\u0004\b%\u0010&J\u0010\u0010(\u001a\u00020'HÖ\u0001¢\u0006\u0004\b(\u0010)J\u001a\u0010+\u001a\u00020\u00022\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b+\u0010,R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010-\u001a\u0004\b.\u0010/R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R\u001f\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?R\u001f\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b6\u0010=\u001a\u0004\b@\u0010?R\u001f\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b>\u0010=\u001a\u0004\bA\u0010?R\u001f\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b@\u0010=\u001a\u0004\bB\u0010?R\u001f\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\bC\u0010=\u001a\u0004\bD\u0010?R\u001f\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\bD\u0010=\u001a\u0004\bE\u0010?R\u0017\u0010\u0015\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bF\u0010-\u001a\u0004\b<\u0010/R\u0017\u0010\u0016\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bG\u0010-\u001a\u0004\bH\u0010/R\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\bG\u0010JR\u001f\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b:\u0010=\u001a\u0004\b8\u0010?R\u0017\u0010\u001b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bK\u0010-\u001a\u0004\bF\u0010/R\u001f\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b.\u0010=\u001a\u0004\bC\u0010?R\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0006¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\bK\u0010NR\u0017\u0010\u001f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bO\u0010-\u001a\u0004\bL\u0010/R\u0011\u0010P\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b4\u0010/¨\u0006Q"}, d2 = {"Led0/p3;", "", "", "isLoading", "Lfa0/d;", "error", "Llb0/d;", "order", "", "timestamp", "", "Led0/l;", "orderDetailSteps", "Llb0/f;", "orderEntriesForRecap", "overviewEntries", "inStoreOrderEntriesForRecap", "Lib0/j;", "reorderEntries", "Lie0/e0;", "reorderEntriesUiState", "openReorderModal", "showReorderPopup", "Lib0/l;", "shopDetail", "Lcom/ovolab/asw/consumer2/network/model/contact/ContactReason;", "contactReasons", "sellerContacted", "productsOverview", "Lcom/ovolab/asw/consumer2/network/model/user/User;", "user", "isPromoBoxConsignmentIdEnabled", "<init>", "(ZLfa0/d;Llb0/d;Ljava/lang/Long;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;ZZLib0/l;Ljava/util/List;ZLjava/util/List;Lcom/ovolab/asw/consumer2/network/model/user/User;Z)V", "a", "(ZLfa0/d;Llb0/d;Ljava/lang/Long;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;ZZLib0/l;Ljava/util/List;ZLjava/util/List;Lcom/ovolab/asw/consumer2/network/model/user/User;Z)Led0/p3;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "p", "()Z", "b", "Lfa0/d;", "getError", "()Lfa0/d;", "c", "Llb0/d;", "f", "()Llb0/d;", "d", "Ljava/lang/Long;", "n", "()Ljava/lang/Long;", "e", "Ljava/util/List;", "g", "()Ljava/util/List;", "h", "getOverviewEntries", "getInStoreOrderEntriesForRecap", "i", "j", "getReorderEntriesUiState", "k", "l", "m", "Lib0/l;", "()Lib0/l;", "o", "q", "Lcom/ovolab/asw/consumer2/network/model/user/User;", "()Lcom/ovolab/asw/consumer2/network/model/user/User;", "r", "canReorderProducts", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class OrderDetailsUiState {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isLoading;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final UIError error;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final KVOrderDetailUiModel order;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final Long timestamp;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<KVOrderDetailStepUiModel> orderDetailSteps;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<KVOrderEntriesUiModel> orderEntriesForRecap;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<KVOrderEntriesUiModel> overviewEntries;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<KVOrderEntriesUiModel> inStoreOrderEntriesForRecap;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<KVOnlineOrderEntryUiModel> reorderEntries;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<ProductUiState> reorderEntriesUiState;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean openReorderModal;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean showReorderPopup;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata and from toString */
    private final MarketplaceSellerInfoUiModel shopDetail;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<ContactReason> contactReasons;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean sellerContacted;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<KVOrderEntriesUiModel> productsOverview;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata and from toString */
    private final User user;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isPromoBoxConsignmentIdEnabled;

    public OrderDetailsUiState() {
        this(false, null, null, null, null, null, null, null, null, null, false, false, null, null, false, null, null, false, 262143, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrderDetailsUiState b(OrderDetailsUiState orderDetailsUiState, boolean z11, UIError uIError, KVOrderDetailUiModel kVOrderDetailUiModel, Long l11, List list, List list2, List list3, List list4, List list5, List list6, boolean z12, boolean z13, MarketplaceSellerInfoUiModel marketplaceSellerInfoUiModel, List list7, boolean z14, List list8, User user, boolean z15, int i11, Object obj) {
        boolean z16;
        User user2;
        boolean z17 = (i11 & 1) != 0 ? orderDetailsUiState.isLoading : z11;
        UIError uIError2 = (i11 & 2) != 0 ? orderDetailsUiState.error : uIError;
        KVOrderDetailUiModel kVOrderDetailUiModel2 = (i11 & 4) != 0 ? orderDetailsUiState.order : kVOrderDetailUiModel;
        Long l12 = (i11 & 8) != 0 ? orderDetailsUiState.timestamp : l11;
        List list9 = (i11 & 16) != 0 ? orderDetailsUiState.orderDetailSteps : list;
        List list10 = (i11 & 32) != 0 ? orderDetailsUiState.orderEntriesForRecap : list2;
        List list11 = (i11 & 64) != 0 ? orderDetailsUiState.overviewEntries : list3;
        List list12 = (i11 & 128) != 0 ? orderDetailsUiState.inStoreOrderEntriesForRecap : list4;
        List list13 = (i11 & 256) != 0 ? orderDetailsUiState.reorderEntries : list5;
        List list14 = (i11 & 512) != 0 ? orderDetailsUiState.reorderEntriesUiState : list6;
        boolean z18 = (i11 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? orderDetailsUiState.openReorderModal : z12;
        boolean z19 = (i11 & 2048) != 0 ? orderDetailsUiState.showReorderPopup : z13;
        MarketplaceSellerInfoUiModel marketplaceSellerInfoUiModel2 = (i11 & 4096) != 0 ? orderDetailsUiState.shopDetail : marketplaceSellerInfoUiModel;
        List list15 = (i11 & 8192) != 0 ? orderDetailsUiState.contactReasons : list7;
        boolean z21 = z17;
        boolean z22 = (i11 & 16384) != 0 ? orderDetailsUiState.sellerContacted : z14;
        List list16 = (i11 & 32768) != 0 ? orderDetailsUiState.productsOverview : list8;
        User user3 = (i11 & WXMediaMessage.THUMB_LENGTH_LIMIT) != 0 ? orderDetailsUiState.user : user;
        if ((i11 & WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT) != 0) {
            user2 = user3;
            z16 = orderDetailsUiState.isPromoBoxConsignmentIdEnabled;
        } else {
            z16 = z15;
            user2 = user3;
        }
        return orderDetailsUiState.a(z21, uIError2, kVOrderDetailUiModel2, l12, list9, list10, list11, list12, list13, list14, z18, z19, marketplaceSellerInfoUiModel2, list15, z22, list16, user2, z16);
    }

    public final OrderDetailsUiState a(boolean isLoading, UIError error, KVOrderDetailUiModel order, Long timestamp, List<KVOrderDetailStepUiModel> orderDetailSteps, List<KVOrderEntriesUiModel> orderEntriesForRecap, List<KVOrderEntriesUiModel> overviewEntries, List<KVOrderEntriesUiModel> inStoreOrderEntriesForRecap, List<KVOnlineOrderEntryUiModel> reorderEntries, List<ProductUiState> reorderEntriesUiState, boolean openReorderModal, boolean showReorderPopup, MarketplaceSellerInfoUiModel shopDetail, List<ContactReason> contactReasons, boolean sellerContacted, List<KVOrderEntriesUiModel> productsOverview, User user, boolean isPromoBoxConsignmentIdEnabled) {
        return new OrderDetailsUiState(isLoading, error, order, timestamp, orderDetailSteps, orderEntriesForRecap, overviewEntries, inStoreOrderEntriesForRecap, reorderEntries, reorderEntriesUiState, openReorderModal, showReorderPopup, shopDetail, contactReasons, sellerContacted, productsOverview, user, isPromoBoxConsignmentIdEnabled);
    }

    public final boolean c() {
        List<KVOnlineOrderEntryUiModel> list = this.reorderEntries;
        return !(list == null || list.isEmpty());
    }

    public final List<ContactReason> d() {
        return this.contactReasons;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final boolean getOpenReorderModal() {
        return this.openReorderModal;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrderDetailsUiState)) {
            return false;
        }
        OrderDetailsUiState orderDetailsUiState = (OrderDetailsUiState) other;
        return this.isLoading == orderDetailsUiState.isLoading && kotlin.jvm.internal.s.e(this.error, orderDetailsUiState.error) && kotlin.jvm.internal.s.e(this.order, orderDetailsUiState.order) && kotlin.jvm.internal.s.e(this.timestamp, orderDetailsUiState.timestamp) && kotlin.jvm.internal.s.e(this.orderDetailSteps, orderDetailsUiState.orderDetailSteps) && kotlin.jvm.internal.s.e(this.orderEntriesForRecap, orderDetailsUiState.orderEntriesForRecap) && kotlin.jvm.internal.s.e(this.overviewEntries, orderDetailsUiState.overviewEntries) && kotlin.jvm.internal.s.e(this.inStoreOrderEntriesForRecap, orderDetailsUiState.inStoreOrderEntriesForRecap) && kotlin.jvm.internal.s.e(this.reorderEntries, orderDetailsUiState.reorderEntries) && kotlin.jvm.internal.s.e(this.reorderEntriesUiState, orderDetailsUiState.reorderEntriesUiState) && this.openReorderModal == orderDetailsUiState.openReorderModal && this.showReorderPopup == orderDetailsUiState.showReorderPopup && kotlin.jvm.internal.s.e(this.shopDetail, orderDetailsUiState.shopDetail) && kotlin.jvm.internal.s.e(this.contactReasons, orderDetailsUiState.contactReasons) && this.sellerContacted == orderDetailsUiState.sellerContacted && kotlin.jvm.internal.s.e(this.productsOverview, orderDetailsUiState.productsOverview) && kotlin.jvm.internal.s.e(this.user, orderDetailsUiState.user) && this.isPromoBoxConsignmentIdEnabled == orderDetailsUiState.isPromoBoxConsignmentIdEnabled;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final KVOrderDetailUiModel getOrder() {
        return this.order;
    }

    public final List<KVOrderDetailStepUiModel> g() {
        return this.orderDetailSteps;
    }

    public final List<KVOrderEntriesUiModel> h() {
        return this.orderEntriesForRecap;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.isLoading) * 31;
        UIError uIError = this.error;
        int iHashCode2 = (iHashCode + (uIError == null ? 0 : uIError.hashCode())) * 31;
        KVOrderDetailUiModel kVOrderDetailUiModel = this.order;
        int iHashCode3 = (iHashCode2 + (kVOrderDetailUiModel == null ? 0 : kVOrderDetailUiModel.hashCode())) * 31;
        Long l11 = this.timestamp;
        int iHashCode4 = (iHashCode3 + (l11 == null ? 0 : l11.hashCode())) * 31;
        List<KVOrderDetailStepUiModel> list = this.orderDetailSteps;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        List<KVOrderEntriesUiModel> list2 = this.orderEntriesForRecap;
        int iHashCode6 = (iHashCode5 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<KVOrderEntriesUiModel> list3 = this.overviewEntries;
        int iHashCode7 = (iHashCode6 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<KVOrderEntriesUiModel> list4 = this.inStoreOrderEntriesForRecap;
        int iHashCode8 = (iHashCode7 + (list4 == null ? 0 : list4.hashCode())) * 31;
        List<KVOnlineOrderEntryUiModel> list5 = this.reorderEntries;
        int iHashCode9 = (iHashCode8 + (list5 == null ? 0 : list5.hashCode())) * 31;
        List<ProductUiState> list6 = this.reorderEntriesUiState;
        int iHashCode10 = (((((iHashCode9 + (list6 == null ? 0 : list6.hashCode())) * 31) + Boolean.hashCode(this.openReorderModal)) * 31) + Boolean.hashCode(this.showReorderPopup)) * 31;
        MarketplaceSellerInfoUiModel marketplaceSellerInfoUiModel = this.shopDetail;
        int iHashCode11 = (iHashCode10 + (marketplaceSellerInfoUiModel == null ? 0 : marketplaceSellerInfoUiModel.hashCode())) * 31;
        List<ContactReason> list7 = this.contactReasons;
        int iHashCode12 = (((iHashCode11 + (list7 == null ? 0 : list7.hashCode())) * 31) + Boolean.hashCode(this.sellerContacted)) * 31;
        List<KVOrderEntriesUiModel> list8 = this.productsOverview;
        int iHashCode13 = (iHashCode12 + (list8 == null ? 0 : list8.hashCode())) * 31;
        User user = this.user;
        return ((iHashCode13 + (user != null ? user.hashCode() : 0)) * 31) + Boolean.hashCode(this.isPromoBoxConsignmentIdEnabled);
    }

    public final List<KVOrderEntriesUiModel> i() {
        return this.productsOverview;
    }

    public final List<KVOnlineOrderEntryUiModel> j() {
        return this.reorderEntries;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final boolean getSellerContacted() {
        return this.sellerContacted;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final MarketplaceSellerInfoUiModel getShopDetail() {
        return this.shopDetail;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final boolean getShowReorderPopup() {
        return this.showReorderPopup;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final Long getTimestamp() {
        return this.timestamp;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final User getUser() {
        return this.user;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final boolean getIsLoading() {
        return this.isLoading;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final boolean getIsPromoBoxConsignmentIdEnabled() {
        return this.isPromoBoxConsignmentIdEnabled;
    }

    public String toString() {
        return "OrderDetailsUiState(isLoading=" + this.isLoading + ", error=" + this.error + ", order=" + this.order + ", timestamp=" + this.timestamp + ", orderDetailSteps=" + this.orderDetailSteps + ", orderEntriesForRecap=" + this.orderEntriesForRecap + ", overviewEntries=" + this.overviewEntries + ", inStoreOrderEntriesForRecap=" + this.inStoreOrderEntriesForRecap + ", reorderEntries=" + this.reorderEntries + ", reorderEntriesUiState=" + this.reorderEntriesUiState + ", openReorderModal=" + this.openReorderModal + ", showReorderPopup=" + this.showReorderPopup + ", shopDetail=" + this.shopDetail + ", contactReasons=" + this.contactReasons + ", sellerContacted=" + this.sellerContacted + ", productsOverview=" + this.productsOverview + ", user=" + this.user + ", isPromoBoxConsignmentIdEnabled=" + this.isPromoBoxConsignmentIdEnabled + ")";
    }

    public OrderDetailsUiState(boolean z11, UIError uIError, KVOrderDetailUiModel kVOrderDetailUiModel, Long l11, List<KVOrderDetailStepUiModel> list, List<KVOrderEntriesUiModel> list2, List<KVOrderEntriesUiModel> list3, List<KVOrderEntriesUiModel> list4, List<KVOnlineOrderEntryUiModel> list5, List<ProductUiState> list6, boolean z12, boolean z13, MarketplaceSellerInfoUiModel marketplaceSellerInfoUiModel, List<ContactReason> list7, boolean z14, List<KVOrderEntriesUiModel> list8, User user, boolean z15) {
        this.isLoading = z11;
        this.error = uIError;
        this.order = kVOrderDetailUiModel;
        this.timestamp = l11;
        this.orderDetailSteps = list;
        this.orderEntriesForRecap = list2;
        this.overviewEntries = list3;
        this.inStoreOrderEntriesForRecap = list4;
        this.reorderEntries = list5;
        this.reorderEntriesUiState = list6;
        this.openReorderModal = z12;
        this.showReorderPopup = z13;
        this.shopDetail = marketplaceSellerInfoUiModel;
        this.contactReasons = list7;
        this.sellerContacted = z14;
        this.productsOverview = list8;
        this.user = user;
        this.isPromoBoxConsignmentIdEnabled = z15;
    }

    public /* synthetic */ OrderDetailsUiState(boolean z11, UIError uIError, KVOrderDetailUiModel kVOrderDetailUiModel, Long l11, List list, List list2, List list3, List list4, List list5, List list6, boolean z12, boolean z13, MarketplaceSellerInfoUiModel marketplaceSellerInfoUiModel, List list7, boolean z14, List list8, User user, boolean z15, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? false : z11, (i11 & 2) != 0 ? null : uIError, (i11 & 4) != 0 ? null : kVOrderDetailUiModel, (i11 & 8) != 0 ? null : l11, (i11 & 16) != 0 ? null : list, (i11 & 32) != 0 ? null : list2, (i11 & 64) != 0 ? null : list3, (i11 & 128) != 0 ? null : list4, (i11 & 256) != 0 ? null : list5, (i11 & 512) != 0 ? null : list6, (i11 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? false : z12, (i11 & 2048) != 0 ? false : z13, (i11 & 4096) != 0 ? null : marketplaceSellerInfoUiModel, (i11 & 8192) != 0 ? null : list7, (i11 & 16384) != 0 ? false : z14, (i11 & 32768) != 0 ? null : list8, (i11 & WXMediaMessage.THUMB_LENGTH_LIMIT) != 0 ? null : user, (i11 & WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT) != 0 ? false : z15);
    }
}
