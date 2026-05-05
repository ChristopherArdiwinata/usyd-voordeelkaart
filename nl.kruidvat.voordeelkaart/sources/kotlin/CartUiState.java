package kotlin;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.product.MissedPromotion;
import com.ovolab.asw.consumer2.network.model.product.Product;
import com.ovolab.asw.consumer2.network.model.user.User;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import da0.s;
import fa0.UIError;
import ib0.CartSuperDealProduct;
import ib0.IncentiveMessageUiModel;
import ib0.KVCartUiModel;
import ib0.MarketplaceSellerInfoUiModel;
import ib0.n;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import nl.kruidvat.customer.app.core.KVApp;

/* JADX INFO: renamed from: fb0.y5, reason: case insensitive filesystem and from toString */
/* JADX INFO: compiled from: CartViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b1\b\u0087\b\u0018\u00002\u00020\u0001B\u008b\u0002\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\u0010\b\u0002\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u0015\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010 \u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u0015\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0011\u0012\b\b\u0002\u0010\"\u001a\u00020\u0002\u0012\b\b\u0002\u0010#\u001a\u00020\u0002\u0012\b\b\u0002\u0010$\u001a\u00020\u0002\u0012\b\b\u0002\u0010%\u001a\u00020\u0002¢\u0006\u0004\b&\u0010'J\r\u0010(\u001a\u00020\u0002¢\u0006\u0004\b(\u0010)J\u0094\u0002\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\r\u001a\u00020\u00022\b\b\u0002\u0010\u000e\u001a\u00020\u00022\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00152\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0010\b\u0002\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u00152\b\b\u0002\u0010\u001e\u001a\u00020\u00022\u0010\b\u0002\u0010 \u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u00152\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\"\u001a\u00020\u00022\b\b\u0002\u0010#\u001a\u00020\u00022\b\b\u0002\u0010$\u001a\u00020\u00022\b\b\u0002\u0010%\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b*\u0010+J\u0010\u0010,\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b,\u0010-J\u0010\u0010/\u001a\u00020.HÖ\u0001¢\u0006\u0004\b/\u00100J\u001a\u00102\u001a\u00020\u00022\b\u00101\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b2\u00103R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b*\u00104\u001a\u0004\b5\u0010)R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b<\u00104\u001a\u0004\b>\u0010)R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\b?\u0010AR\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b8\u0010B\u001a\u0004\bC\u0010DR\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b>\u00104\u001a\u0004\bE\u0010)R\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bF\u00104\u001a\u0004\bG\u0010)R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010KR\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\bN\u0010-R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\bN\u0010O\u001a\u0004\bL\u0010PR\u001f\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010TR\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006¢\u0006\f\n\u0004\bG\u0010U\u001a\u0004\bV\u0010WR\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0006¢\u0006\f\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[R\u001f\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\bV\u0010R\u001a\u0004\bH\u0010TR\u0017\u0010\u001e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\\\u00104\u001a\u0004\bQ\u0010)R\u001f\u0010 \u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b]\u0010R\u001a\u0004\b]\u0010TR\u0019\u0010!\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\bC\u0010M\u001a\u0004\b\\\u0010-R\u0017\u0010\"\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bS\u00104\u001a\u0004\bX\u0010)R\u0017\u0010#\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b(\u00104\u001a\u0004\bF\u0010)R\u0017\u0010$\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b5\u00104\u001a\u0004\b:\u0010)R\u0017\u0010%\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b^\u00104\u001a\u0004\b^\u0010)¨\u0006_"}, d2 = {"Lfb0/y5;", "", "", "isLoading", "Lfa0/d;", "error", "Lib0/f;", "cartState", "forbiddenEntriesDeleted", "Lfb0/g5;", "cartType", "Lcom/ovolab/asw/consumer2/network/model/user/User;", "user", "isSigninIn", "showRestorePopup", "", "timestamp", "", "shoppingList", "Lib0/l;", "shopDetail", "", "Lda0/s;", "uspItems", "Lib0/c;", "superDealProduct", "Lib0/n;", "superDealError", "Lib0/e;", "incentiveMessages", "showOutOfStockPopup", "Lcom/ovolab/asw/consumer2/network/model/product/MissedPromotion;", "upsellPromotions", "upsellDestination", "showUpsell", "goToCheckoutAfterUpsell", "cartMerge", "isRefreshing", "<init>", "(ZLfa0/d;Lib0/f;ZLfb0/g5;Lcom/ovolab/asw/consumer2/network/model/user/User;ZZJLjava/lang/String;Lib0/l;Ljava/util/List;Lib0/c;Lib0/n;Ljava/util/List;ZLjava/util/List;Ljava/lang/String;ZZZZ)V", "t", "()Z", "a", "(ZLfa0/d;Lib0/f;ZLfb0/g5;Lcom/ovolab/asw/consumer2/network/model/user/User;ZZJLjava/lang/String;Lib0/l;Ljava/util/List;Lib0/c;Lib0/n;Ljava/util/List;ZLjava/util/List;Ljava/lang/String;ZZZZ)Lfb0/y5;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "u", "b", "Lfa0/d;", "f", "()Lfa0/d;", "c", "Lib0/f;", "d", "()Lib0/f;", "g", "e", "Lfb0/g5;", "()Lfb0/g5;", "Lcom/ovolab/asw/consumer2/network/model/user/User;", "r", "()Lcom/ovolab/asw/consumer2/network/model/user/User;", "w", "h", "m", "i", "J", "getTimestamp", "()J", "j", "Ljava/lang/String;", "k", "Lib0/l;", "()Lib0/l;", "l", "Ljava/util/List;", "s", "()Ljava/util/List;", "Lib0/c;", "o", "()Lib0/c;", "n", "Lib0/n;", "getSuperDealError", "()Lib0/n;", "p", "q", "v", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class CartUiState {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isLoading;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final UIError error;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final KVCartUiModel cartState;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean forbiddenEntriesDeleted;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final EnumC2024g5 cartType;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private final User user;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isSigninIn;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean showRestorePopup;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata and from toString */
    private final long timestamp;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata and from toString */
    private final String shoppingList;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata and from toString */
    private final MarketplaceSellerInfoUiModel shopDetail;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<s> uspItems;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata and from toString */
    private final CartSuperDealProduct superDealProduct;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata and from toString */
    private final n superDealError;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<IncentiveMessageUiModel> incentiveMessages;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean showOutOfStockPopup;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<MissedPromotion> upsellPromotions;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata and from toString */
    private final String upsellDestination;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean showUpsell;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean goToCheckoutAfterUpsell;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean cartMerge;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isRefreshing;

    public CartUiState() {
        this(false, null, null, false, null, null, false, false, 0L, null, null, null, null, null, null, false, null, null, false, false, false, false, 4194303, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CartUiState b(CartUiState cartUiState, boolean z11, UIError uIError, KVCartUiModel kVCartUiModel, boolean z12, EnumC2024g5 enumC2024g5, User user, boolean z13, boolean z14, long j11, String str, MarketplaceSellerInfoUiModel marketplaceSellerInfoUiModel, List list, CartSuperDealProduct cartSuperDealProduct, n nVar, List list2, boolean z15, List list3, String str2, boolean z16, boolean z17, boolean z18, boolean z19, int i11, Object obj) {
        boolean z21;
        boolean z22;
        boolean z23 = (i11 & 1) != 0 ? cartUiState.isLoading : z11;
        UIError uIError2 = (i11 & 2) != 0 ? cartUiState.error : uIError;
        KVCartUiModel kVCartUiModel2 = (i11 & 4) != 0 ? cartUiState.cartState : kVCartUiModel;
        boolean z24 = (i11 & 8) != 0 ? cartUiState.forbiddenEntriesDeleted : z12;
        EnumC2024g5 enumC2024g52 = (i11 & 16) != 0 ? cartUiState.cartType : enumC2024g5;
        User user2 = (i11 & 32) != 0 ? cartUiState.user : user;
        boolean z25 = (i11 & 64) != 0 ? cartUiState.isSigninIn : z13;
        boolean z26 = (i11 & 128) != 0 ? cartUiState.showRestorePopup : z14;
        long j12 = (i11 & 256) != 0 ? cartUiState.timestamp : j11;
        String str3 = (i11 & 512) != 0 ? cartUiState.shoppingList : str;
        MarketplaceSellerInfoUiModel marketplaceSellerInfoUiModel2 = (i11 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? cartUiState.shopDetail : marketplaceSellerInfoUiModel;
        List list4 = (i11 & 2048) != 0 ? cartUiState.uspItems : list;
        CartSuperDealProduct cartSuperDealProduct2 = (i11 & 4096) != 0 ? cartUiState.superDealProduct : cartSuperDealProduct;
        boolean z27 = z23;
        n nVar2 = (i11 & 8192) != 0 ? cartUiState.superDealError : nVar;
        List list5 = (i11 & 16384) != 0 ? cartUiState.incentiveMessages : list2;
        boolean z28 = (i11 & 32768) != 0 ? cartUiState.showOutOfStockPopup : z15;
        List list6 = (i11 & WXMediaMessage.THUMB_LENGTH_LIMIT) != 0 ? cartUiState.upsellPromotions : list3;
        String str4 = (i11 & WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT) != 0 ? cartUiState.upsellDestination : str2;
        boolean z29 = (i11 & 262144) != 0 ? cartUiState.showUpsell : z16;
        boolean z31 = (i11 & 524288) != 0 ? cartUiState.goToCheckoutAfterUpsell : z17;
        boolean z32 = (i11 & 1048576) != 0 ? cartUiState.cartMerge : z18;
        if ((i11 & 2097152) != 0) {
            z22 = z32;
            z21 = cartUiState.isRefreshing;
        } else {
            z21 = z19;
            z22 = z32;
        }
        return cartUiState.a(z27, uIError2, kVCartUiModel2, z24, enumC2024g52, user2, z25, z26, j12, str3, marketplaceSellerInfoUiModel2, list4, cartSuperDealProduct2, nVar2, list5, z28, list6, str4, z29, z31, z22, z21);
    }

    public final CartUiState a(boolean isLoading, UIError error, KVCartUiModel cartState, boolean forbiddenEntriesDeleted, EnumC2024g5 cartType, User user, boolean isSigninIn, boolean showRestorePopup, long timestamp, String shoppingList, MarketplaceSellerInfoUiModel shopDetail, List<? extends s> uspItems, CartSuperDealProduct superDealProduct, n superDealError, List<IncentiveMessageUiModel> incentiveMessages, boolean showOutOfStockPopup, List<MissedPromotion> upsellPromotions, String upsellDestination, boolean showUpsell, boolean goToCheckoutAfterUpsell, boolean cartMerge, boolean isRefreshing) {
        kotlin.jvm.internal.s.i(cartType, "cartType");
        return new CartUiState(isLoading, error, cartState, forbiddenEntriesDeleted, cartType, user, isSigninIn, showRestorePopup, timestamp, shoppingList, shopDetail, uspItems, superDealProduct, superDealError, incentiveMessages, showOutOfStockPopup, upsellPromotions, upsellDestination, showUpsell, goToCheckoutAfterUpsell, cartMerge, isRefreshing);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getCartMerge() {
        return this.cartMerge;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final KVCartUiModel getCartState() {
        return this.cartState;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final EnumC2024g5 getCartType() {
        return this.cartType;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CartUiState)) {
            return false;
        }
        CartUiState cartUiState = (CartUiState) other;
        return this.isLoading == cartUiState.isLoading && kotlin.jvm.internal.s.e(this.error, cartUiState.error) && kotlin.jvm.internal.s.e(this.cartState, cartUiState.cartState) && this.forbiddenEntriesDeleted == cartUiState.forbiddenEntriesDeleted && this.cartType == cartUiState.cartType && kotlin.jvm.internal.s.e(this.user, cartUiState.user) && this.isSigninIn == cartUiState.isSigninIn && this.showRestorePopup == cartUiState.showRestorePopup && this.timestamp == cartUiState.timestamp && kotlin.jvm.internal.s.e(this.shoppingList, cartUiState.shoppingList) && kotlin.jvm.internal.s.e(this.shopDetail, cartUiState.shopDetail) && kotlin.jvm.internal.s.e(this.uspItems, cartUiState.uspItems) && kotlin.jvm.internal.s.e(this.superDealProduct, cartUiState.superDealProduct) && kotlin.jvm.internal.s.e(this.superDealError, cartUiState.superDealError) && kotlin.jvm.internal.s.e(this.incentiveMessages, cartUiState.incentiveMessages) && this.showOutOfStockPopup == cartUiState.showOutOfStockPopup && kotlin.jvm.internal.s.e(this.upsellPromotions, cartUiState.upsellPromotions) && kotlin.jvm.internal.s.e(this.upsellDestination, cartUiState.upsellDestination) && this.showUpsell == cartUiState.showUpsell && this.goToCheckoutAfterUpsell == cartUiState.goToCheckoutAfterUpsell && this.cartMerge == cartUiState.cartMerge && this.isRefreshing == cartUiState.isRefreshing;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final UIError getError() {
        return this.error;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final boolean getForbiddenEntriesDeleted() {
        return this.forbiddenEntriesDeleted;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final boolean getGoToCheckoutAfterUpsell() {
        return this.goToCheckoutAfterUpsell;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.isLoading) * 31;
        UIError uIError = this.error;
        int iHashCode2 = (iHashCode + (uIError == null ? 0 : uIError.hashCode())) * 31;
        KVCartUiModel kVCartUiModel = this.cartState;
        int iHashCode3 = (((((iHashCode2 + (kVCartUiModel == null ? 0 : kVCartUiModel.hashCode())) * 31) + Boolean.hashCode(this.forbiddenEntriesDeleted)) * 31) + this.cartType.hashCode()) * 31;
        User user = this.user;
        int iHashCode4 = (((((((iHashCode3 + (user == null ? 0 : user.hashCode())) * 31) + Boolean.hashCode(this.isSigninIn)) * 31) + Boolean.hashCode(this.showRestorePopup)) * 31) + Long.hashCode(this.timestamp)) * 31;
        String str = this.shoppingList;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        MarketplaceSellerInfoUiModel marketplaceSellerInfoUiModel = this.shopDetail;
        int iHashCode6 = (iHashCode5 + (marketplaceSellerInfoUiModel == null ? 0 : marketplaceSellerInfoUiModel.hashCode())) * 31;
        List<s> list = this.uspItems;
        int iHashCode7 = (iHashCode6 + (list == null ? 0 : list.hashCode())) * 31;
        CartSuperDealProduct cartSuperDealProduct = this.superDealProduct;
        int iHashCode8 = (iHashCode7 + (cartSuperDealProduct == null ? 0 : cartSuperDealProduct.hashCode())) * 31;
        n nVar = this.superDealError;
        int iHashCode9 = (iHashCode8 + (nVar == null ? 0 : nVar.hashCode())) * 31;
        List<IncentiveMessageUiModel> list2 = this.incentiveMessages;
        int iHashCode10 = (((iHashCode9 + (list2 == null ? 0 : list2.hashCode())) * 31) + Boolean.hashCode(this.showOutOfStockPopup)) * 31;
        List<MissedPromotion> list3 = this.upsellPromotions;
        int iHashCode11 = (iHashCode10 + (list3 == null ? 0 : list3.hashCode())) * 31;
        String str2 = this.upsellDestination;
        return ((((((((iHashCode11 + (str2 != null ? str2.hashCode() : 0)) * 31) + Boolean.hashCode(this.showUpsell)) * 31) + Boolean.hashCode(this.goToCheckoutAfterUpsell)) * 31) + Boolean.hashCode(this.cartMerge)) * 31) + Boolean.hashCode(this.isRefreshing);
    }

    public final List<IncentiveMessageUiModel> i() {
        return this.incentiveMessages;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final MarketplaceSellerInfoUiModel getShopDetail() {
        return this.shopDetail;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final String getShoppingList() {
        return this.shoppingList;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final boolean getShowOutOfStockPopup() {
        return this.showOutOfStockPopup;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final boolean getShowRestorePopup() {
        return this.showRestorePopup;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final boolean getShowUpsell() {
        return this.showUpsell;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final CartSuperDealProduct getSuperDealProduct() {
        return this.superDealProduct;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final String getUpsellDestination() {
        return this.upsellDestination;
    }

    public final List<MissedPromotion> q() {
        return this.upsellPromotions;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final User getUser() {
        return this.user;
    }

    public final List<s> s() {
        return this.uspItems;
    }

    public final boolean t() {
        List<MissedPromotion> list = this.upsellPromotions;
        if (list != null) {
            if (list.isEmpty()) {
                list = null;
            }
            if (list == null || list.isEmpty()) {
                return false;
            }
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                List<Product> rewardProducts = ((MissedPromotion) it.next()).getRewardProducts();
                if ((rewardProducts != null ? rewardProducts.size() : 0) > 0) {
                    return true;
                }
            }
        }
        return false;
    }

    public String toString() {
        return "CartUiState(isLoading=" + this.isLoading + ", error=" + this.error + ", cartState=" + this.cartState + ", forbiddenEntriesDeleted=" + this.forbiddenEntriesDeleted + ", cartType=" + this.cartType + ", user=" + this.user + ", isSigninIn=" + this.isSigninIn + ", showRestorePopup=" + this.showRestorePopup + ", timestamp=" + this.timestamp + ", shoppingList=" + this.shoppingList + ", shopDetail=" + this.shopDetail + ", uspItems=" + this.uspItems + ", superDealProduct=" + this.superDealProduct + ", superDealError=" + this.superDealError + ", incentiveMessages=" + this.incentiveMessages + ", showOutOfStockPopup=" + this.showOutOfStockPopup + ", upsellPromotions=" + this.upsellPromotions + ", upsellDestination=" + this.upsellDestination + ", showUpsell=" + this.showUpsell + ", goToCheckoutAfterUpsell=" + this.goToCheckoutAfterUpsell + ", cartMerge=" + this.cartMerge + ", isRefreshing=" + this.isRefreshing + ")";
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final boolean getIsLoading() {
        return this.isLoading;
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final boolean getIsRefreshing() {
        return this.isRefreshing;
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public final boolean getIsSigninIn() {
        return this.isSigninIn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CartUiState(boolean z11, UIError uIError, KVCartUiModel kVCartUiModel, boolean z12, EnumC2024g5 cartType, User user, boolean z13, boolean z14, long j11, String str, MarketplaceSellerInfoUiModel marketplaceSellerInfoUiModel, List<? extends s> list, CartSuperDealProduct cartSuperDealProduct, n nVar, List<IncentiveMessageUiModel> list2, boolean z15, List<MissedPromotion> list3, String str2, boolean z16, boolean z17, boolean z18, boolean z19) {
        kotlin.jvm.internal.s.i(cartType, "cartType");
        this.isLoading = z11;
        this.error = uIError;
        this.cartState = kVCartUiModel;
        this.forbiddenEntriesDeleted = z12;
        this.cartType = cartType;
        this.user = user;
        this.isSigninIn = z13;
        this.showRestorePopup = z14;
        this.timestamp = j11;
        this.shoppingList = str;
        this.shopDetail = marketplaceSellerInfoUiModel;
        this.uspItems = list;
        this.superDealProduct = cartSuperDealProduct;
        this.superDealError = nVar;
        this.incentiveMessages = list2;
        this.showOutOfStockPopup = z15;
        this.upsellPromotions = list3;
        this.upsellDestination = str2;
        this.showUpsell = z16;
        this.goToCheckoutAfterUpsell = z17;
        this.cartMerge = z18;
        this.isRefreshing = z19;
    }

    public /* synthetic */ CartUiState(boolean z11, UIError uIError, KVCartUiModel kVCartUiModel, boolean z12, EnumC2024g5 enumC2024g5, User user, boolean z13, boolean z14, long j11, String str, MarketplaceSellerInfoUiModel marketplaceSellerInfoUiModel, List list, CartSuperDealProduct cartSuperDealProduct, n nVar, List list2, boolean z15, List list3, String str2, boolean z16, boolean z17, boolean z18, boolean z19, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? false : z11, (i11 & 2) != 0 ? null : uIError, (i11 & 4) != 0 ? null : kVCartUiModel, (i11 & 8) != 0 ? false : z12, (i11 & 16) != 0 ? EnumC2024g5.ONLINE : enumC2024g5, (i11 & 32) != 0 ? KVApp.INSTANCE.getUser() : user, (i11 & 64) != 0 ? false : z13, (i11 & 128) != 0 ? false : z14, (i11 & 256) != 0 ? System.currentTimeMillis() : j11, (i11 & 512) != 0 ? null : str, (i11 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? null : marketplaceSellerInfoUiModel, (i11 & 2048) != 0 ? null : list, (i11 & 4096) != 0 ? null : cartSuperDealProduct, (i11 & 8192) != 0 ? null : nVar, (i11 & 16384) != 0 ? null : list2, (i11 & 32768) != 0 ? false : z15, (i11 & WXMediaMessage.THUMB_LENGTH_LIMIT) != 0 ? null : list3, (i11 & WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT) != 0 ? null : str2, (i11 & 262144) != 0 ? false : z16, (i11 & 524288) != 0 ? false : z17, (i11 & 1048576) != 0 ? false : z18, (i11 & 2097152) != 0 ? false : z19);
    }
}
