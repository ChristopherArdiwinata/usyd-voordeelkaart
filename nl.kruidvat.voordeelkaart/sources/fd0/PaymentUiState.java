package fd0;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.Price;
import com.ovolab.asw.consumer2.network.model.cart.Cart;
import com.ovolab.asw.consumer2.network.model.order.GiftCard;
import com.ovolab.asw.consumer2.network.model.order.Order;
import com.ovolab.asw.consumer2.network.model.user.User;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import fa0.UIError;
import hd0.PayWithPointsUiModel;
import hd0.PaymentModeUiModel;
import ib0.KVCartUiModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import lb0.KVOrderEntriesUiModel;
import sb0.DeliveryOrderEntryGroupUiModel;
import sb0.h5;

/* JADX INFO: renamed from: fd0.s2, reason: from toString */
/* JADX INFO: compiled from: PaymentViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b8\b\u0087\b\u0018\u00002\u00020\u0001BÍ\u0002\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e\u0012\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0014\u0012\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 \u0012\b\b\u0002\u0010\"\u001a\u00020\u0002\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010#\u0012\b\b\u0002\u0010%\u001a\u00020\u0002\u0012\b\b\u0002\u0010&\u001a\u00020\u0002\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010 \u0012\u0010\b\u0002\u0010+\u001a\n\u0012\u0004\u0012\u00020*\u0018\u00010\u000e¢\u0006\u0004\b,\u0010-JÖ\u0002\u0010.\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e2\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000e2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u0015\u001a\u00020\u00142\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u000e2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\b\u0002\u0010\u001a\u001a\u00020\u00022\b\b\u0002\u0010\u001b\u001a\u00020\u00022\u0010\b\u0002\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u000e2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 2\b\b\u0002\u0010\"\u001a\u00020\u00022\n\b\u0002\u0010$\u001a\u0004\u0018\u00010#2\b\b\u0002\u0010%\u001a\u00020\u00022\b\b\u0002\u0010&\u001a\u00020\u00022\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010 2\u0010\b\u0002\u0010+\u001a\n\u0012\u0004\u0012\u00020*\u0018\u00010\u000eHÆ\u0001¢\u0006\u0004\b.\u0010/J\u0010\u00100\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b0\u00101J\u0010\u00103\u001a\u000202HÖ\u0001¢\u0006\u0004\b3\u00104J\u001a\u00106\u001a\u00020\u00022\b\u00105\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b6\u00107R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b.\u00108\u001a\u0004\b9\u0010:R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b=\u0010?\u001a\u0004\b@\u0010AR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b@\u0010B\u001a\u0004\bC\u00101R\u0019\u0010\n\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\bD\u0010B\u001a\u0004\bE\u00101R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\bF\u0010B\u001a\u0004\bG\u00101R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010KR\u001f\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\bN\u0010OR\u001f\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\bE\u0010M\u001a\u0004\bF\u0010OR\u0019\u0010\u0013\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\bG\u0010B\u001a\u0004\bP\u00101R\u0017\u0010\u0015\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\bC\u0010Q\u001a\u0004\bR\u0010SR\u001f\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\bT\u0010M\u001a\u0004\bU\u0010OR\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006¢\u0006\f\n\u0004\bV\u0010W\u001a\u0004\bX\u0010YR\u0017\u0010\u001a\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bZ\u00108\u001a\u0004\b[\u0010:R\u0017\u0010\u001b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bX\u00108\u001a\u0004\b\\\u0010:R\u001f\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b]\u0010M\u001a\u0004\bD\u0010OR\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0006¢\u0006\f\n\u0004\b^\u0010_\u001a\u0004\bT\u0010`R\u0019\u0010!\u001a\u0004\u0018\u00010 8\u0006¢\u0006\f\n\u0004\bU\u0010a\u001a\u0004\bL\u0010bR\u0017\u0010\"\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bc\u00108\u001a\u0004\bd\u0010:R\u0019\u0010$\u001a\u0004\u0018\u00010#8\u0006¢\u0006\f\n\u0004\be\u0010f\u001a\u0004\bZ\u0010gR\u0017\u0010%\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bh\u00108\u001a\u0004\bV\u0010:R\u0017\u0010&\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\\\u00108\u001a\u0004\bh\u0010:R\u0019\u0010'\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b[\u0010B\u001a\u0004\b^\u00101R\u0019\u0010(\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\bd\u0010B\u001a\u0004\b]\u00101R\u0019\u0010)\u001a\u0004\u0018\u00010 8\u0006¢\u0006\f\n\u0004\bJ\u0010a\u001a\u0004\bH\u0010bR\u001f\u0010+\u001a\n\u0012\u0004\u0012\u00020*\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\bP\u0010M\u001a\u0004\bc\u0010OR\u0011\u0010i\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\be\u0010:¨\u0006j"}, d2 = {"Lfd0/s2;", "", "", "isLoading", "Lib0/f;", "cartUiModel", "Lsb0/h5;", "checkoutType", "", "firstPartyRecipient", "firstPartyAddress", "firstPartyDeliveryText", "Lcom/ovolab/asw/consumer2/network/model/user/User;", "user", "", "Lda0/s;", "uspItems", "Lsb0/o6;", "deliveryOrderGroups", "userEmail", "", "timestamp", "Lhd0/d;", "paymentModeList", "Lhd0/a;", "payWithPointsUiModel", "showNewsletter", "showMemberNewsletter", "Lfd0/g0;", "currentSelectedConsents", "Lcom/ovolab/asw/consumer2/network/model/order/GiftCard;", "giftCardInfo", "Lfa0/d;", "error", "startPayment", "Lcom/ovolab/asw/consumer2/network/model/order/Order;", "order", "goToOrderConfirmation", "showGiftCardPopup", "paymentErrorTitle", "paymentErrorSubtitle", "deliveryPromiseError", "Llb0/f;", "productsOverview", "<init>", "(ZLib0/f;Lsb0/h5;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/user/User;Ljava/util/List;Ljava/util/List;Ljava/lang/String;JLjava/util/List;Lhd0/a;ZZLjava/util/List;Lcom/ovolab/asw/consumer2/network/model/order/GiftCard;Lfa0/d;ZLcom/ovolab/asw/consumer2/network/model/order/Order;ZZLjava/lang/String;Ljava/lang/String;Lfa0/d;Ljava/util/List;)V", "a", "(ZLib0/f;Lsb0/h5;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/user/User;Ljava/util/List;Ljava/util/List;Ljava/lang/String;JLjava/util/List;Lhd0/a;ZZLjava/util/List;Lcom/ovolab/asw/consumer2/network/model/order/GiftCard;Lfa0/d;ZLcom/ovolab/asw/consumer2/network/model/order/Order;ZZLjava/lang/String;Ljava/lang/String;Lfa0/d;Ljava/util/List;)Lfd0/s2;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "B", "()Z", "b", "Lib0/f;", "c", "()Lib0/f;", "Lsb0/h5;", "d", "()Lsb0/h5;", "Ljava/lang/String;", "k", "e", "i", "f", "j", "g", "Lcom/ovolab/asw/consumer2/network/model/user/User;", "y", "()Lcom/ovolab/asw/consumer2/network/model/user/User;", "h", "Ljava/util/List;", "A", "()Ljava/util/List;", "z", "J", "getTimestamp", "()J", "l", "r", "m", "Lhd0/a;", "o", "()Lhd0/a;", "n", "w", "v", "p", "q", "Lcom/ovolab/asw/consumer2/network/model/order/GiftCard;", "()Lcom/ovolab/asw/consumer2/network/model/order/GiftCard;", "Lfa0/d;", "()Lfa0/d;", "s", "x", "t", "Lcom/ovolab/asw/consumer2/network/model/order/Order;", "()Lcom/ovolab/asw/consumer2/network/model/order/Order;", "u", "shouldShowPaymentMethods", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class PaymentUiState {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isLoading;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final KVCartUiModel cartUiModel;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final h5 checkoutType;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final String firstPartyRecipient;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final String firstPartyAddress;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private final String firstPartyDeliveryText;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    private final User user;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<da0.s> uspItems;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<DeliveryOrderEntryGroupUiModel> deliveryOrderGroups;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata and from toString */
    private final String userEmail;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata and from toString */
    private final long timestamp;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<PaymentModeUiModel> paymentModeList;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata and from toString */
    private final PayWithPointsUiModel payWithPointsUiModel;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean showNewsletter;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean showMemberNewsletter;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<g0> currentSelectedConsents;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata and from toString */
    private final GiftCard giftCardInfo;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata and from toString */
    private final UIError error;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean startPayment;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata and from toString */
    private final Order order;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean goToOrderConfirmation;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean showGiftCardPopup;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata and from toString */
    private final String paymentErrorTitle;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata and from toString */
    private final String paymentErrorSubtitle;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata and from toString */
    private final UIError deliveryPromiseError;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<KVOrderEntriesUiModel> productsOverview;

    public PaymentUiState() {
        this(false, null, null, null, null, null, null, null, null, null, 0L, null, null, false, false, null, null, null, false, null, false, false, null, null, null, null, 67108863, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PaymentUiState b(PaymentUiState paymentUiState, boolean z11, KVCartUiModel kVCartUiModel, h5 h5Var, String str, String str2, String str3, User user, List list, List list2, String str4, long j11, List list3, PayWithPointsUiModel payWithPointsUiModel, boolean z12, boolean z13, List list4, GiftCard giftCard, UIError uIError, boolean z14, Order order, boolean z15, boolean z16, String str5, String str6, UIError uIError2, List list5, int i11, Object obj) {
        List list6;
        UIError uIError3;
        boolean z17 = (i11 & 1) != 0 ? paymentUiState.isLoading : z11;
        KVCartUiModel kVCartUiModel2 = (i11 & 2) != 0 ? paymentUiState.cartUiModel : kVCartUiModel;
        h5 h5Var2 = (i11 & 4) != 0 ? paymentUiState.checkoutType : h5Var;
        String str7 = (i11 & 8) != 0 ? paymentUiState.firstPartyRecipient : str;
        String str8 = (i11 & 16) != 0 ? paymentUiState.firstPartyAddress : str2;
        String str9 = (i11 & 32) != 0 ? paymentUiState.firstPartyDeliveryText : str3;
        User user2 = (i11 & 64) != 0 ? paymentUiState.user : user;
        List list7 = (i11 & 128) != 0 ? paymentUiState.uspItems : list;
        List list8 = (i11 & 256) != 0 ? paymentUiState.deliveryOrderGroups : list2;
        String str10 = (i11 & 512) != 0 ? paymentUiState.userEmail : str4;
        long j12 = (i11 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? paymentUiState.timestamp : j11;
        List list9 = (i11 & 2048) != 0 ? paymentUiState.paymentModeList : list3;
        PayWithPointsUiModel payWithPointsUiModel2 = (i11 & 4096) != 0 ? paymentUiState.payWithPointsUiModel : payWithPointsUiModel;
        boolean z18 = z17;
        boolean z19 = (i11 & 8192) != 0 ? paymentUiState.showNewsletter : z12;
        boolean z21 = (i11 & 16384) != 0 ? paymentUiState.showMemberNewsletter : z13;
        List list10 = (i11 & 32768) != 0 ? paymentUiState.currentSelectedConsents : list4;
        GiftCard giftCard2 = (i11 & WXMediaMessage.THUMB_LENGTH_LIMIT) != 0 ? paymentUiState.giftCardInfo : giftCard;
        UIError uIError4 = (i11 & WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT) != 0 ? paymentUiState.error : uIError;
        boolean z22 = (i11 & 262144) != 0 ? paymentUiState.startPayment : z14;
        Order order2 = (i11 & 524288) != 0 ? paymentUiState.order : order;
        boolean z23 = (i11 & 1048576) != 0 ? paymentUiState.goToOrderConfirmation : z15;
        boolean z24 = (i11 & 2097152) != 0 ? paymentUiState.showGiftCardPopup : z16;
        String str11 = (i11 & 4194304) != 0 ? paymentUiState.paymentErrorTitle : str5;
        String str12 = (i11 & 8388608) != 0 ? paymentUiState.paymentErrorSubtitle : str6;
        UIError uIError5 = (i11 & 16777216) != 0 ? paymentUiState.deliveryPromiseError : uIError2;
        if ((i11 & 33554432) != 0) {
            uIError3 = uIError5;
            list6 = paymentUiState.productsOverview;
        } else {
            list6 = list5;
            uIError3 = uIError5;
        }
        return paymentUiState.a(z18, kVCartUiModel2, h5Var2, str7, str8, str9, user2, list7, list8, str10, j12, list9, payWithPointsUiModel2, z19, z21, list10, giftCard2, uIError4, z22, order2, z23, z24, str11, str12, uIError3, list6);
    }

    public final List<da0.s> A() {
        return this.uspItems;
    }

    /* JADX INFO: renamed from: B, reason: from getter */
    public final boolean getIsLoading() {
        return this.isLoading;
    }

    public final PaymentUiState a(boolean isLoading, KVCartUiModel cartUiModel, h5 checkoutType, String firstPartyRecipient, String firstPartyAddress, String firstPartyDeliveryText, User user, List<? extends da0.s> uspItems, List<DeliveryOrderEntryGroupUiModel> deliveryOrderGroups, String userEmail, long timestamp, List<PaymentModeUiModel> paymentModeList, PayWithPointsUiModel payWithPointsUiModel, boolean showNewsletter, boolean showMemberNewsletter, List<? extends g0> currentSelectedConsents, GiftCard giftCardInfo, UIError error, boolean startPayment, Order order, boolean goToOrderConfirmation, boolean showGiftCardPopup, String paymentErrorTitle, String paymentErrorSubtitle, UIError deliveryPromiseError, List<KVOrderEntriesUiModel> productsOverview) {
        kotlin.jvm.internal.s.i(checkoutType, "checkoutType");
        return new PaymentUiState(isLoading, cartUiModel, checkoutType, firstPartyRecipient, firstPartyAddress, firstPartyDeliveryText, user, uspItems, deliveryOrderGroups, userEmail, timestamp, paymentModeList, payWithPointsUiModel, showNewsletter, showMemberNewsletter, currentSelectedConsents, giftCardInfo, error, startPayment, order, goToOrderConfirmation, showGiftCardPopup, paymentErrorTitle, paymentErrorSubtitle, deliveryPromiseError, productsOverview);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final KVCartUiModel getCartUiModel() {
        return this.cartUiModel;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final h5 getCheckoutType() {
        return this.checkoutType;
    }

    public final List<g0> e() {
        return this.currentSelectedConsents;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentUiState)) {
            return false;
        }
        PaymentUiState paymentUiState = (PaymentUiState) other;
        return this.isLoading == paymentUiState.isLoading && kotlin.jvm.internal.s.e(this.cartUiModel, paymentUiState.cartUiModel) && this.checkoutType == paymentUiState.checkoutType && kotlin.jvm.internal.s.e(this.firstPartyRecipient, paymentUiState.firstPartyRecipient) && kotlin.jvm.internal.s.e(this.firstPartyAddress, paymentUiState.firstPartyAddress) && kotlin.jvm.internal.s.e(this.firstPartyDeliveryText, paymentUiState.firstPartyDeliveryText) && kotlin.jvm.internal.s.e(this.user, paymentUiState.user) && kotlin.jvm.internal.s.e(this.uspItems, paymentUiState.uspItems) && kotlin.jvm.internal.s.e(this.deliveryOrderGroups, paymentUiState.deliveryOrderGroups) && kotlin.jvm.internal.s.e(this.userEmail, paymentUiState.userEmail) && this.timestamp == paymentUiState.timestamp && kotlin.jvm.internal.s.e(this.paymentModeList, paymentUiState.paymentModeList) && kotlin.jvm.internal.s.e(this.payWithPointsUiModel, paymentUiState.payWithPointsUiModel) && this.showNewsletter == paymentUiState.showNewsletter && this.showMemberNewsletter == paymentUiState.showMemberNewsletter && kotlin.jvm.internal.s.e(this.currentSelectedConsents, paymentUiState.currentSelectedConsents) && kotlin.jvm.internal.s.e(this.giftCardInfo, paymentUiState.giftCardInfo) && kotlin.jvm.internal.s.e(this.error, paymentUiState.error) && this.startPayment == paymentUiState.startPayment && kotlin.jvm.internal.s.e(this.order, paymentUiState.order) && this.goToOrderConfirmation == paymentUiState.goToOrderConfirmation && this.showGiftCardPopup == paymentUiState.showGiftCardPopup && kotlin.jvm.internal.s.e(this.paymentErrorTitle, paymentUiState.paymentErrorTitle) && kotlin.jvm.internal.s.e(this.paymentErrorSubtitle, paymentUiState.paymentErrorSubtitle) && kotlin.jvm.internal.s.e(this.deliveryPromiseError, paymentUiState.deliveryPromiseError) && kotlin.jvm.internal.s.e(this.productsOverview, paymentUiState.productsOverview);
    }

    public final List<DeliveryOrderEntryGroupUiModel> f() {
        return this.deliveryOrderGroups;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final UIError getDeliveryPromiseError() {
        return this.deliveryPromiseError;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final UIError getError() {
        return this.error;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.isLoading) * 31;
        KVCartUiModel kVCartUiModel = this.cartUiModel;
        int iHashCode2 = (((iHashCode + (kVCartUiModel == null ? 0 : kVCartUiModel.hashCode())) * 31) + this.checkoutType.hashCode()) * 31;
        String str = this.firstPartyRecipient;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.firstPartyAddress;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.firstPartyDeliveryText;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        User user = this.user;
        int iHashCode6 = (iHashCode5 + (user == null ? 0 : user.hashCode())) * 31;
        List<da0.s> list = this.uspItems;
        int iHashCode7 = (iHashCode6 + (list == null ? 0 : list.hashCode())) * 31;
        List<DeliveryOrderEntryGroupUiModel> list2 = this.deliveryOrderGroups;
        int iHashCode8 = (iHashCode7 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str4 = this.userEmail;
        int iHashCode9 = (((iHashCode8 + (str4 == null ? 0 : str4.hashCode())) * 31) + Long.hashCode(this.timestamp)) * 31;
        List<PaymentModeUiModel> list3 = this.paymentModeList;
        int iHashCode10 = (iHashCode9 + (list3 == null ? 0 : list3.hashCode())) * 31;
        PayWithPointsUiModel payWithPointsUiModel = this.payWithPointsUiModel;
        int iHashCode11 = (((((iHashCode10 + (payWithPointsUiModel == null ? 0 : payWithPointsUiModel.hashCode())) * 31) + Boolean.hashCode(this.showNewsletter)) * 31) + Boolean.hashCode(this.showMemberNewsletter)) * 31;
        List<g0> list4 = this.currentSelectedConsents;
        int iHashCode12 = (iHashCode11 + (list4 == null ? 0 : list4.hashCode())) * 31;
        GiftCard giftCard = this.giftCardInfo;
        int iHashCode13 = (iHashCode12 + (giftCard == null ? 0 : giftCard.hashCode())) * 31;
        UIError uIError = this.error;
        int iHashCode14 = (((iHashCode13 + (uIError == null ? 0 : uIError.hashCode())) * 31) + Boolean.hashCode(this.startPayment)) * 31;
        Order order = this.order;
        int iHashCode15 = (((((iHashCode14 + (order == null ? 0 : order.hashCode())) * 31) + Boolean.hashCode(this.goToOrderConfirmation)) * 31) + Boolean.hashCode(this.showGiftCardPopup)) * 31;
        String str5 = this.paymentErrorTitle;
        int iHashCode16 = (iHashCode15 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.paymentErrorSubtitle;
        int iHashCode17 = (iHashCode16 + (str6 == null ? 0 : str6.hashCode())) * 31;
        UIError uIError2 = this.deliveryPromiseError;
        int iHashCode18 = (iHashCode17 + (uIError2 == null ? 0 : uIError2.hashCode())) * 31;
        List<KVOrderEntriesUiModel> list5 = this.productsOverview;
        return iHashCode18 + (list5 != null ? list5.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getFirstPartyAddress() {
        return this.firstPartyAddress;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getFirstPartyDeliveryText() {
        return this.firstPartyDeliveryText;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final String getFirstPartyRecipient() {
        return this.firstPartyRecipient;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final GiftCard getGiftCardInfo() {
        return this.giftCardInfo;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final boolean getGoToOrderConfirmation() {
        return this.goToOrderConfirmation;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final Order getOrder() {
        return this.order;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final PayWithPointsUiModel getPayWithPointsUiModel() {
        return this.payWithPointsUiModel;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final String getPaymentErrorSubtitle() {
        return this.paymentErrorSubtitle;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final String getPaymentErrorTitle() {
        return this.paymentErrorTitle;
    }

    public final List<PaymentModeUiModel> r() {
        return this.paymentModeList;
    }

    public final List<KVOrderEntriesUiModel> s() {
        return this.productsOverview;
    }

    public final boolean t() {
        Cart cart;
        Price amountToPay;
        Double value;
        KVCartUiModel kVCartUiModel = this.cartUiModel;
        return kVCartUiModel == null || (cart = kVCartUiModel.getCart()) == null || (amountToPay = cart.getAmountToPay()) == null || (value = amountToPay.getValue()) == null || value.doubleValue() >= 0.01d;
    }

    public String toString() {
        return "PaymentUiState(isLoading=" + this.isLoading + ", cartUiModel=" + this.cartUiModel + ", checkoutType=" + this.checkoutType + ", firstPartyRecipient=" + this.firstPartyRecipient + ", firstPartyAddress=" + this.firstPartyAddress + ", firstPartyDeliveryText=" + this.firstPartyDeliveryText + ", user=" + this.user + ", uspItems=" + this.uspItems + ", deliveryOrderGroups=" + this.deliveryOrderGroups + ", userEmail=" + this.userEmail + ", timestamp=" + this.timestamp + ", paymentModeList=" + this.paymentModeList + ", payWithPointsUiModel=" + this.payWithPointsUiModel + ", showNewsletter=" + this.showNewsletter + ", showMemberNewsletter=" + this.showMemberNewsletter + ", currentSelectedConsents=" + this.currentSelectedConsents + ", giftCardInfo=" + this.giftCardInfo + ", error=" + this.error + ", startPayment=" + this.startPayment + ", order=" + this.order + ", goToOrderConfirmation=" + this.goToOrderConfirmation + ", showGiftCardPopup=" + this.showGiftCardPopup + ", paymentErrorTitle=" + this.paymentErrorTitle + ", paymentErrorSubtitle=" + this.paymentErrorSubtitle + ", deliveryPromiseError=" + this.deliveryPromiseError + ", productsOverview=" + this.productsOverview + ")";
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final boolean getShowGiftCardPopup() {
        return this.showGiftCardPopup;
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final boolean getShowMemberNewsletter() {
        return this.showMemberNewsletter;
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public final boolean getShowNewsletter() {
        return this.showNewsletter;
    }

    /* JADX INFO: renamed from: x, reason: from getter */
    public final boolean getStartPayment() {
        return this.startPayment;
    }

    /* JADX INFO: renamed from: y, reason: from getter */
    public final User getUser() {
        return this.user;
    }

    /* JADX INFO: renamed from: z, reason: from getter */
    public final String getUserEmail() {
        return this.userEmail;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PaymentUiState(boolean z11, KVCartUiModel kVCartUiModel, h5 checkoutType, String str, String str2, String str3, User user, List<? extends da0.s> list, List<DeliveryOrderEntryGroupUiModel> list2, String str4, long j11, List<PaymentModeUiModel> list3, PayWithPointsUiModel payWithPointsUiModel, boolean z12, boolean z13, List<? extends g0> list4, GiftCard giftCard, UIError uIError, boolean z14, Order order, boolean z15, boolean z16, String str5, String str6, UIError uIError2, List<KVOrderEntriesUiModel> list5) {
        kotlin.jvm.internal.s.i(checkoutType, "checkoutType");
        this.isLoading = z11;
        this.cartUiModel = kVCartUiModel;
        this.checkoutType = checkoutType;
        this.firstPartyRecipient = str;
        this.firstPartyAddress = str2;
        this.firstPartyDeliveryText = str3;
        this.user = user;
        this.uspItems = list;
        this.deliveryOrderGroups = list2;
        this.userEmail = str4;
        this.timestamp = j11;
        this.paymentModeList = list3;
        this.payWithPointsUiModel = payWithPointsUiModel;
        this.showNewsletter = z12;
        this.showMemberNewsletter = z13;
        this.currentSelectedConsents = list4;
        this.giftCardInfo = giftCard;
        this.error = uIError;
        this.startPayment = z14;
        this.order = order;
        this.goToOrderConfirmation = z15;
        this.showGiftCardPopup = z16;
        this.paymentErrorTitle = str5;
        this.paymentErrorSubtitle = str6;
        this.deliveryPromiseError = uIError2;
        this.productsOverview = list5;
    }

    public /* synthetic */ PaymentUiState(boolean z11, KVCartUiModel kVCartUiModel, h5 h5Var, String str, String str2, String str3, User user, List list, List list2, String str4, long j11, List list3, PayWithPointsUiModel payWithPointsUiModel, boolean z12, boolean z13, List list4, GiftCard giftCard, UIError uIError, boolean z14, Order order, boolean z15, boolean z16, String str5, String str6, UIError uIError2, List list5, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? false : z11, (i11 & 2) != 0 ? null : kVCartUiModel, (i11 & 4) != 0 ? h5.NONE : h5Var, (i11 & 8) != 0 ? null : str, (i11 & 16) != 0 ? null : str2, (i11 & 32) != 0 ? null : str3, (i11 & 64) != 0 ? null : user, (i11 & 128) != 0 ? null : list, (i11 & 256) != 0 ? null : list2, (i11 & 512) != 0 ? null : str4, (i11 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? System.currentTimeMillis() : j11, (i11 & 2048) != 0 ? null : list3, (i11 & 4096) != 0 ? null : payWithPointsUiModel, (i11 & 8192) != 0 ? false : z12, (i11 & 16384) != 0 ? false : z13, (i11 & 32768) != 0 ? null : list4, (i11 & WXMediaMessage.THUMB_LENGTH_LIMIT) != 0 ? null : giftCard, (i11 & WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT) != 0 ? null : uIError, (i11 & 262144) != 0 ? false : z14, (i11 & 524288) != 0 ? null : order, (i11 & 1048576) != 0 ? false : z15, (i11 & 2097152) != 0 ? false : z16, (i11 & 4194304) != 0 ? null : str5, (i11 & 8388608) != 0 ? null : str6, (i11 & 16777216) != 0 ? null : uIError2, (i11 & 33554432) != 0 ? null : list5);
    }
}
