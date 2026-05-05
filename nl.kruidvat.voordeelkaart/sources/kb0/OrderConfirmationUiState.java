package kb0;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.consent.ConsentGrouped;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import fa0.UIError;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import lb0.KVOrderEntriesUiModel;
import lb0.KVOrderStepUiModel;
import lb0.KVOrderUiModel;

/* JADX INFO: renamed from: kb0.t0, reason: from toString */
/* JADX INFO: compiled from: OrderConfirmationViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b \b\u0087\b\u0018\u00002\u00020\u0001Bµ\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0004\u0012\b\b\u0002\u0010\f\u001a\u00020\u0007\u0012\b\b\u0002\u0010\r\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0007\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0007\u0012\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J¾\u0001\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00042\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u00072\b\b\u0002\u0010\u000e\u001a\u00020\u00072\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u00072\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00042\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00042\b\b\u0002\u0010\u0015\u001a\u00020\u00072\b\b\u0002\u0010\u0017\u001a\u00020\u0016HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010 \u001a\u00020\u001fHÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010#\u001a\u00020\u00072\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010%\u001a\u0004\b&\u0010'R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b*\u0010,\u001a\u0004\b-\u0010.R\u0017\u0010\t\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b&\u0010,\u001a\u0004\b/\u0010.R\u001f\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b0\u0010)\u001a\u0004\b0\u0010+R\u0017\u0010\f\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b1\u0010,\u001a\u0004\b2\u0010.R\u0017\u0010\r\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b3\u0010,\u001a\u0004\b4\u0010.R\u0017\u0010\u000e\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b-\u0010,\u001a\u0004\b5\u0010.R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b/\u00106\u001a\u0004\b7\u00108R\u0017\u0010\u0011\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b2\u0010,\u001a\u0004\b9\u0010.R\u001f\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b5\u0010)\u001a\u0004\b3\u0010+R\u001f\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b4\u0010)\u001a\u0004\b:\u0010+R\u0017\u0010\u0015\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b9\u0010,\u001a\u0004\b1\u0010.R\u0017\u0010\u0017\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>¨\u0006?"}, d2 = {"Lkb0/t0;", "", "Llb0/i;", "order", "", "Lcom/ovolab/asw/consumer2/network/model/consent/ConsentGrouped;", "consentsGroups", "", "isInInternalNewsletter", "isInMemberNewsletter", "Llb0/f;", "orderEntriesForRecap", "isInternalNewslettersSubscriptionSuccessful", "isMemberNewslettersSubscriptionSuccessful", "isLoading", "Lfa0/d;", "error", "isUserKvClubMember", "Llb0/h;", "steps", "orderEntries", "showKVBanner", "", "timestamp", "<init>", "(Llb0/i;Ljava/util/List;ZZLjava/util/List;ZZZLfa0/d;ZLjava/util/List;Ljava/util/List;ZJ)V", "a", "(Llb0/i;Ljava/util/List;ZZLjava/util/List;ZZZLfa0/d;ZLjava/util/List;Ljava/util/List;ZJ)Lkb0/t0;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Llb0/i;", "d", "()Llb0/i;", "b", "Ljava/util/List;", "c", "()Ljava/util/List;", "Z", "h", "()Z", "i", "e", "f", "j", "g", "l", "k", "Lfa0/d;", "getError", "()Lfa0/d;", "m", "getOrderEntries", "n", "J", "getTimestamp", "()J", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class OrderConfirmationUiState {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final KVOrderUiModel order;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<ConsentGrouped> consentsGroups;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isInInternalNewsletter;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isInMemberNewsletter;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<KVOrderEntriesUiModel> orderEntriesForRecap;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isInternalNewslettersSubscriptionSuccessful;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isMemberNewslettersSubscriptionSuccessful;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isLoading;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata and from toString */
    private final UIError error;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isUserKvClubMember;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<KVOrderStepUiModel> steps;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<KVOrderEntriesUiModel> orderEntries;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean showKVBanner;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata and from toString */
    private final long timestamp;

    public OrderConfirmationUiState() {
        this(null, null, false, false, null, false, false, false, null, false, null, null, false, 0L, 16383, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrderConfirmationUiState b(OrderConfirmationUiState orderConfirmationUiState, KVOrderUiModel kVOrderUiModel, List list, boolean z11, boolean z12, List list2, boolean z13, boolean z14, boolean z15, UIError uIError, boolean z16, List list3, List list4, boolean z17, long j11, int i11, Object obj) {
        long j12;
        KVOrderUiModel kVOrderUiModel2;
        OrderConfirmationUiState orderConfirmationUiState2;
        List list5;
        boolean z18;
        boolean z19;
        List list6;
        boolean z21;
        boolean z22;
        boolean z23;
        UIError uIError2;
        boolean z24;
        List list7;
        List list8;
        boolean z25;
        KVOrderUiModel kVOrderUiModel3 = (i11 & 1) != 0 ? orderConfirmationUiState.order : kVOrderUiModel;
        List list9 = (i11 & 2) != 0 ? orderConfirmationUiState.consentsGroups : list;
        boolean z26 = (i11 & 4) != 0 ? orderConfirmationUiState.isInInternalNewsletter : z11;
        boolean z27 = (i11 & 8) != 0 ? orderConfirmationUiState.isInMemberNewsletter : z12;
        List list10 = (i11 & 16) != 0 ? orderConfirmationUiState.orderEntriesForRecap : list2;
        boolean z28 = (i11 & 32) != 0 ? orderConfirmationUiState.isInternalNewslettersSubscriptionSuccessful : z13;
        boolean z29 = (i11 & 64) != 0 ? orderConfirmationUiState.isMemberNewslettersSubscriptionSuccessful : z14;
        boolean z31 = (i11 & 128) != 0 ? orderConfirmationUiState.isLoading : z15;
        UIError uIError3 = (i11 & 256) != 0 ? orderConfirmationUiState.error : uIError;
        boolean z32 = (i11 & 512) != 0 ? orderConfirmationUiState.isUserKvClubMember : z16;
        List list11 = (i11 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? orderConfirmationUiState.steps : list3;
        List list12 = (i11 & 2048) != 0 ? orderConfirmationUiState.orderEntries : list4;
        boolean z33 = (i11 & 4096) != 0 ? orderConfirmationUiState.showKVBanner : z17;
        if ((i11 & 8192) != 0) {
            kVOrderUiModel2 = kVOrderUiModel3;
            j12 = orderConfirmationUiState.timestamp;
            list5 = list9;
            z18 = z26;
            z19 = z27;
            list6 = list10;
            z21 = z28;
            z22 = z29;
            z23 = z31;
            uIError2 = uIError3;
            z24 = z32;
            list7 = list11;
            list8 = list12;
            z25 = z33;
            orderConfirmationUiState2 = orderConfirmationUiState;
        } else {
            j12 = j11;
            kVOrderUiModel2 = kVOrderUiModel3;
            orderConfirmationUiState2 = orderConfirmationUiState;
            list5 = list9;
            z18 = z26;
            z19 = z27;
            list6 = list10;
            z21 = z28;
            z22 = z29;
            z23 = z31;
            uIError2 = uIError3;
            z24 = z32;
            list7 = list11;
            list8 = list12;
            z25 = z33;
        }
        return orderConfirmationUiState2.a(kVOrderUiModel2, list5, z18, z19, list6, z21, z22, z23, uIError2, z24, list7, list8, z25, j12);
    }

    public final OrderConfirmationUiState a(KVOrderUiModel order, List<ConsentGrouped> consentsGroups, boolean isInInternalNewsletter, boolean isInMemberNewsletter, List<KVOrderEntriesUiModel> orderEntriesForRecap, boolean isInternalNewslettersSubscriptionSuccessful, boolean isMemberNewslettersSubscriptionSuccessful, boolean isLoading, UIError error, boolean isUserKvClubMember, List<KVOrderStepUiModel> steps, List<KVOrderEntriesUiModel> orderEntries, boolean showKVBanner, long timestamp) {
        kotlin.jvm.internal.s.i(consentsGroups, "consentsGroups");
        return new OrderConfirmationUiState(order, consentsGroups, isInInternalNewsletter, isInMemberNewsletter, orderEntriesForRecap, isInternalNewslettersSubscriptionSuccessful, isMemberNewslettersSubscriptionSuccessful, isLoading, error, isUserKvClubMember, steps, orderEntries, showKVBanner, timestamp);
    }

    public final List<ConsentGrouped> c() {
        return this.consentsGroups;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final KVOrderUiModel getOrder() {
        return this.order;
    }

    public final List<KVOrderEntriesUiModel> e() {
        return this.orderEntriesForRecap;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrderConfirmationUiState)) {
            return false;
        }
        OrderConfirmationUiState orderConfirmationUiState = (OrderConfirmationUiState) other;
        return kotlin.jvm.internal.s.e(this.order, orderConfirmationUiState.order) && kotlin.jvm.internal.s.e(this.consentsGroups, orderConfirmationUiState.consentsGroups) && this.isInInternalNewsletter == orderConfirmationUiState.isInInternalNewsletter && this.isInMemberNewsletter == orderConfirmationUiState.isInMemberNewsletter && kotlin.jvm.internal.s.e(this.orderEntriesForRecap, orderConfirmationUiState.orderEntriesForRecap) && this.isInternalNewslettersSubscriptionSuccessful == orderConfirmationUiState.isInternalNewslettersSubscriptionSuccessful && this.isMemberNewslettersSubscriptionSuccessful == orderConfirmationUiState.isMemberNewslettersSubscriptionSuccessful && this.isLoading == orderConfirmationUiState.isLoading && kotlin.jvm.internal.s.e(this.error, orderConfirmationUiState.error) && this.isUserKvClubMember == orderConfirmationUiState.isUserKvClubMember && kotlin.jvm.internal.s.e(this.steps, orderConfirmationUiState.steps) && kotlin.jvm.internal.s.e(this.orderEntries, orderConfirmationUiState.orderEntries) && this.showKVBanner == orderConfirmationUiState.showKVBanner && this.timestamp == orderConfirmationUiState.timestamp;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final boolean getShowKVBanner() {
        return this.showKVBanner;
    }

    public final List<KVOrderStepUiModel> g() {
        return this.steps;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final boolean getIsInInternalNewsletter() {
        return this.isInInternalNewsletter;
    }

    public int hashCode() {
        KVOrderUiModel kVOrderUiModel = this.order;
        int iHashCode = (((((((kVOrderUiModel == null ? 0 : kVOrderUiModel.hashCode()) * 31) + this.consentsGroups.hashCode()) * 31) + Boolean.hashCode(this.isInInternalNewsletter)) * 31) + Boolean.hashCode(this.isInMemberNewsletter)) * 31;
        List<KVOrderEntriesUiModel> list = this.orderEntriesForRecap;
        int iHashCode2 = (((((((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + Boolean.hashCode(this.isInternalNewslettersSubscriptionSuccessful)) * 31) + Boolean.hashCode(this.isMemberNewslettersSubscriptionSuccessful)) * 31) + Boolean.hashCode(this.isLoading)) * 31;
        UIError uIError = this.error;
        int iHashCode3 = (((iHashCode2 + (uIError == null ? 0 : uIError.hashCode())) * 31) + Boolean.hashCode(this.isUserKvClubMember)) * 31;
        List<KVOrderStepUiModel> list2 = this.steps;
        int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<KVOrderEntriesUiModel> list3 = this.orderEntries;
        return ((((iHashCode4 + (list3 != null ? list3.hashCode() : 0)) * 31) + Boolean.hashCode(this.showKVBanner)) * 31) + Long.hashCode(this.timestamp);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final boolean getIsInMemberNewsletter() {
        return this.isInMemberNewsletter;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final boolean getIsInternalNewslettersSubscriptionSuccessful() {
        return this.isInternalNewslettersSubscriptionSuccessful;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final boolean getIsLoading() {
        return this.isLoading;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final boolean getIsMemberNewslettersSubscriptionSuccessful() {
        return this.isMemberNewslettersSubscriptionSuccessful;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final boolean getIsUserKvClubMember() {
        return this.isUserKvClubMember;
    }

    public String toString() {
        return "OrderConfirmationUiState(order=" + this.order + ", consentsGroups=" + this.consentsGroups + ", isInInternalNewsletter=" + this.isInInternalNewsletter + ", isInMemberNewsletter=" + this.isInMemberNewsletter + ", orderEntriesForRecap=" + this.orderEntriesForRecap + ", isInternalNewslettersSubscriptionSuccessful=" + this.isInternalNewslettersSubscriptionSuccessful + ", isMemberNewslettersSubscriptionSuccessful=" + this.isMemberNewslettersSubscriptionSuccessful + ", isLoading=" + this.isLoading + ", error=" + this.error + ", isUserKvClubMember=" + this.isUserKvClubMember + ", steps=" + this.steps + ", orderEntries=" + this.orderEntries + ", showKVBanner=" + this.showKVBanner + ", timestamp=" + this.timestamp + ")";
    }

    public OrderConfirmationUiState(KVOrderUiModel kVOrderUiModel, List<ConsentGrouped> consentsGroups, boolean z11, boolean z12, List<KVOrderEntriesUiModel> list, boolean z13, boolean z14, boolean z15, UIError uIError, boolean z16, List<KVOrderStepUiModel> list2, List<KVOrderEntriesUiModel> list3, boolean z17, long j11) {
        kotlin.jvm.internal.s.i(consentsGroups, "consentsGroups");
        this.order = kVOrderUiModel;
        this.consentsGroups = consentsGroups;
        this.isInInternalNewsletter = z11;
        this.isInMemberNewsletter = z12;
        this.orderEntriesForRecap = list;
        this.isInternalNewslettersSubscriptionSuccessful = z13;
        this.isMemberNewslettersSubscriptionSuccessful = z14;
        this.isLoading = z15;
        this.error = uIError;
        this.isUserKvClubMember = z16;
        this.steps = list2;
        this.orderEntries = list3;
        this.showKVBanner = z17;
        this.timestamp = j11;
    }

    public /* synthetic */ OrderConfirmationUiState(KVOrderUiModel kVOrderUiModel, List list, boolean z11, boolean z12, List list2, boolean z13, boolean z14, boolean z15, UIError uIError, boolean z16, List list3, List list4, boolean z17, long j11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : kVOrderUiModel, (i11 & 2) != 0 ? kotlin.collections.u.n() : list, (i11 & 4) != 0 ? false : z11, (i11 & 8) != 0 ? false : z12, (i11 & 16) != 0 ? null : list2, (i11 & 32) != 0 ? false : z13, (i11 & 64) != 0 ? false : z14, (i11 & 128) != 0 ? false : z15, (i11 & 256) != 0 ? null : uIError, (i11 & 512) != 0 ? false : z16, (i11 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? null : list3, (i11 & 2048) == 0 ? list4 : null, (i11 & 4096) == 0 ? z17 : false, (i11 & 8192) != 0 ? System.currentTimeMillis() : j11);
    }
}
