package ib0;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.Price;
import com.ovolab.asw.consumer2.network.model.cart.CartPromotion;
import com.ovolab.asw.consumer2.network.model.order.OrderEntry;
import com.ovolab.asw.consumer2.network.model.product.MissedPromotion;
import com.ovolab.asw.consumer2.network.model.product.Product;
import com.ovolab.asw.consumer2.network.model.product.Stock;
import com.ovolab.asw.consumer2.network.model.product.TopPromotion;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import nl.kruidvat.customer.app.core.KVApp;

/* JADX INFO: renamed from: ib0.j, reason: from toString */
/* JADX INFO: compiled from: KVOnlineOrderEntryUiModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u0000\n\u0002\b\u0014\n\u0002\u0010\u0006\n\u0002\b\r\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b*\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0004\u0012\b\b\u0002\u0010\t\u001a\u00020\u0004\u0012\b\b\u0002\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J)\u0010\u0014\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u0004¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u001d\u0010\u0012J%\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\u00062\b\b\u0002\u0010 \u001a\u00020\u0004¢\u0006\u0004\b!\u0010\"J\u0017\u0010#\u001a\u00020\u00042\b\b\u0002\u0010 \u001a\u00020\u0004¢\u0006\u0004\b#\u0010$J\u001f\u0010&\u001a\u00020\u00042\b\b\u0002\u0010 \u001a\u00020\u00042\u0006\u0010%\u001a\u00020\u0006¢\u0006\u0004\b&\u0010'J\r\u0010(\u001a\u00020\u0004¢\u0006\u0004\b(\u0010\u001aJP\u0010)\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b)\u0010*J\u0010\u0010+\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b+\u0010\u0018J\u0010\u0010,\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b,\u0010\u000eJ\u001a\u0010/\u001a\u00020\u00042\b\u0010.\u001a\u0004\u0018\u00010-HÖ\u0003¢\u0006\u0004\b/\u00100R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b&\u00101\u001a\u0004\b2\u00103R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b)\u00104\u001a\u0004\b5\u0010\u001aR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u0014\u0010\b\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u00104R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b;\u00104\u001a\u0004\b<\u0010\u001aR\u0017\u0010\n\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b=\u00104\u001a\u0004\b>\u0010\u001aR\u0017\u0010A\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b?\u00104\u001a\u0004\b@\u0010\u001aR\u0016\u0010D\u001a\u0004\u0018\u00010B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010CR\u0016\u0010E\u001a\u0004\u0018\u00010B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010CR\u0017\u0010G\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b!\u00104\u001a\u0004\bF\u0010\u001aR\u0017\u0010K\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010\u0018R\u0017\u0010M\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\bL\u0010I\u001a\u0004\b?\u0010\u0018R\u0017\u0010\u000f\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\bN\u0010\u0019\u001a\u0004\bO\u0010\u000eR\u001c\u0010T\u001a\n\u0012\u0004\u0012\u00020Q\u0018\u00010P8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u001d\u0010X\u001a\b\u0012\u0004\u0012\u00020Q0P8\u0006¢\u0006\f\n\u0004\bU\u0010S\u001a\u0004\bV\u0010WR\u0017\u0010[\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bY\u00104\u001a\u0004\bZ\u0010\u001aR\u0017\u0010]\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b\\\u0010I\u001a\u0004\b\\\u0010\u0018R\u0017\u0010_\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b^\u0010I\u001a\u0004\bY\u0010\u0018R\u0017\u0010a\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b`\u0010I\u001a\u0004\b^\u0010\u0018R\u0017\u0010d\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bb\u00104\u001a\u0004\bc\u0010\u001aR\u0017\u0010g\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\be\u00104\u001a\u0004\bf\u0010\u001aR\u0017\u0010j\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bh\u00104\u001a\u0004\bi\u0010\u001aR\u0017\u0010m\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bk\u00104\u001a\u0004\bl\u0010\u001aR\u0017\u0010o\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bO\u00104\u001a\u0004\bn\u0010\u001aR\u0017\u0010q\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u00104\u001a\u0004\bp\u0010\u001aR\u0017\u0010s\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u00104\u001a\u0004\br\u0010\u001aR\u0017\u0010t\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\bp\u0010\u0019\u001a\u0004\bL\u0010\u000eR\u0017\u0010u\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\bF\u0010\u0019\u001a\u0004\bH\u0010\u000eR\u0017\u0010v\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b@\u0010\u0019\u001a\u0004\b`\u0010\u000eR\u0017\u0010x\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\bw\u0010I\u001a\u0004\bk\u0010\u0018R\u0017\u0010y\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\bJ\u0010I\u001a\u0004\bh\u0010\u0018R\u0017\u0010z\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\bV\u0010I\u001a\u0004\bb\u0010\u0018R\u001f\u0010{\u001a\n\u0012\u0004\u0012\u00020Q\u0018\u00010P8\u0006¢\u0006\f\n\u0004\b\u001e\u0010S\u001a\u0004\bw\u0010WR\u001f\u0010~\u001a\n\u0012\u0004\u0012\u00020|\u0018\u00010P8\u0006¢\u0006\f\n\u0004\b\u0019\u0010S\u001a\u0004\b}\u0010WR\u001d\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u007f8\u0006¢\u0006\u000f\n\u0005\b(\u0010\u0080\u0001\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001R\u0018\u0010\u0084\u0001\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\bi\u0010I\u001a\u0004\b;\u0010\u0018R\u001a\u0010\u0085\u0001\u001a\u0004\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\b>\u0010I\u001a\u0004\bR\u0010\u0018R\u0018\u0010\u0086\u0001\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\bc\u0010I\u001a\u0004\bU\u0010\u0018R\u0018\u0010\u0087\u0001\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\bn\u0010I\u001a\u0004\bN\u0010\u0018R\u0018\u0010\u0088\u0001\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\br\u0010I\u001a\u0004\b=\u0010\u0018R\u0018\u0010\u0089\u0001\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\bf\u0010I\u001a\u0004\b:\u0010\u0018R\u001a\u0010\u008a\u0001\u001a\u0004\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\bZ\u0010I\u001a\u0004\be\u0010\u0018¨\u0006\u008b\u0001"}, d2 = {"Lib0/j;", "Lib0/h;", "Lcom/ovolab/asw/consumer2/network/model/order/OrderEntry;", "entry", "", "isSelected", "", "userPoints", "shouldCartShowBasePriceWithFullDiscount", "isShop4NopEntry", "isDigitalSavingsPromoEntry", "<init>", "(Lcom/ovolab/asw/consumer2/network/model/order/OrderEntry;ZLjava/lang/Integer;ZZZ)V", "A", "()I", "quantity", "Lib0/d;", "V", "(I)Lib0/d;", "entryPoints", "U", "(III)Lib0/d;", "", "i", "()Ljava/lang/String;", "I", "()Z", "R", "(I)Z", "z", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "(III)Z", "shouldCheckStockLevel", "k", "(Z)I", "a", "(Z)Z", "currentQuantity", "b", "(ZI)Z", "J", "c", "(Lcom/ovolab/asw/consumer2/network/model/order/OrderEntry;ZLjava/lang/Integer;ZZZ)Lib0/j;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/ovolab/asw/consumer2/network/model/order/OrderEntry;", "j", "()Lcom/ovolab/asw/consumer2/network/model/order/OrderEntry;", "Z", m20.a.f49005b, "d", "Ljava/lang/Integer;", "getUserPoints", "()Ljava/lang/Integer;", "e", "f", "T", "g", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21760u, "h", m20.a.f49006c, "shouldDisplayRedeemLoyaltyPoints", "", "Ljava/lang/Double;", "entryDisplayPrice", "entryBasePrice", "C", "shouldDisplayBasePrice", "l", "Ljava/lang/String;", "F", "totalFormattedValue", "m", "basePriceFormattedValue", "n", "y", "", "Lcom/ovolab/asw/consumer2/network/model/product/MissedPromotion;", "o", "Ljava/util/List;", "missedOfferMessages", "p", "G", "()Ljava/util/List;", "upsellPromotions", "q", "Q", "isMissingOfferUpsellFreeProductPromotion", "r", "missingOfferTitle", "s", "missingOfferSubTitle", "t", "missingOfferUrl", "u", "M", "isFastlaneProduct", "v", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21752m, "isMedicalProduct", "w", "K", "isDigitalProduct", "x", "getHasLoyaltyPointsForProduct", "hasLoyaltyPointsForProduct", "N", "isLoyaltyProduct", "B", "redeemLoyaltyPointsForProduct", "O", "isMarketplaceProduct", "minQuantity", "maxQuantity", "number", "E", "productName", "productCode", "offerId", "sortedMissedOffers", "Lcom/ovolab/asw/consumer2/network/model/cart/CartPromotion;", "getAppliedPromotions", "appliedPromotions", "Lcom/ovolab/asw/consumer2/network/model/product/TopPromotion;", "Lcom/ovolab/asw/consumer2/network/model/product/TopPromotion;", "getMissedPromotion", "()Lcom/ovolab/asw/consumer2/network/model/product/TopPromotion;", "missedPromotion", "appliedPromotionName", "missedPromotionName", "missedPromotionPopupTitle", "missedPromotionMessage", "appliedPromotionPopupTitle", "appliedPromotionMessage", "pickupFormattedAddress", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class KVOnlineOrderEntryUiModel extends h {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final boolean isMarketplaceProduct;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final int minQuantity;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private final int maxQuantity;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private final int number;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private final String productName;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private final String productCode;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    private final String offerId;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private final List<MissedPromotion> sortedMissedOffers;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private final List<CartPromotion> appliedPromotions;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    private final TopPromotion missedPromotion;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    private final String appliedPromotionName;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private final String missedPromotionName;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private final String missedPromotionPopupTitle;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    private final String missedPromotionMessage;

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    private final String appliedPromotionPopupTitle;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private final String appliedPromotionMessage;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private final String pickupFormattedAddress;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final OrderEntry entry;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isSelected;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final Integer userPoints;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean shouldCartShowBasePriceWithFullDiscount;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isShop4NopEntry;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isDigitalSavingsPromoEntry;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final boolean shouldDisplayRedeemLoyaltyPoints;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final Double entryDisplayPrice;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final Double entryBasePrice;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final boolean shouldDisplayBasePrice;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final String totalFormattedValue;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final String basePriceFormattedValue;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final int quantity;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final List<MissedPromotion> missedOfferMessages;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final List<MissedPromotion> upsellPromotions;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final boolean isMissingOfferUpsellFreeProductPromotion;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final String missingOfferTitle;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final String missingOfferSubTitle;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private final String missingOfferUrl;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private final boolean isFastlaneProduct;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final boolean isMedicalProduct;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final boolean isDigitalProduct;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final boolean hasLoyaltyPointsForProduct;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final boolean isLoyaltyProduct;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private final boolean redeemLoyaltyPointsForProduct;

    /* JADX INFO: renamed from: ib0.j$a */
    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t11, T t12) {
            return o30.a.e(((MissedPromotion) t12).getPriority(), ((MissedPromotion) t11).getPriority());
        }
    }

    /* JADX INFO: renamed from: ib0.j$b */
    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t11, T t12) {
            return o30.a.e(((MissedPromotion) t12).getPriority(), ((MissedPromotion) t11).getPriority());
        }
    }

    public KVOnlineOrderEntryUiModel() {
        this(null, false, null, false, false, false, 63, null);
    }

    private final int A() {
        Integer redeemLoyaltyPointsForProduct;
        OrderEntry orderEntry = this.entry;
        if (orderEntry == null || (redeemLoyaltyPointsForProduct = orderEntry.getRedeemLoyaltyPointsForProduct()) == null) {
            return 0;
        }
        return redeemLoyaltyPointsForProduct.intValue();
    }

    private final d U(int entryPoints, int userPoints, int quantity) {
        if (userPoints < entryPoints * quantity) {
            return d.POINTS;
        }
        return null;
    }

    private final d V(int quantity) {
        int i11 = this.minQuantity;
        if (quantity < i11 && i11 == 1) {
            return d.REMOVE_PRODUCT;
        }
        if (quantity < i11 && i11 > 1) {
            return d.REMOVE_MODAL;
        }
        if (quantity > this.maxQuantity) {
            return d.MAX;
        }
        return null;
    }

    public static /* synthetic */ KVOnlineOrderEntryUiModel d(KVOnlineOrderEntryUiModel kVOnlineOrderEntryUiModel, OrderEntry orderEntry, boolean z11, Integer num, boolean z12, boolean z13, boolean z14, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            orderEntry = kVOnlineOrderEntryUiModel.entry;
        }
        if ((i11 & 2) != 0) {
            z11 = kVOnlineOrderEntryUiModel.isSelected;
        }
        if ((i11 & 4) != 0) {
            num = kVOnlineOrderEntryUiModel.userPoints;
        }
        if ((i11 & 8) != 0) {
            z12 = kVOnlineOrderEntryUiModel.shouldCartShowBasePriceWithFullDiscount;
        }
        if ((i11 & 16) != 0) {
            z13 = kVOnlineOrderEntryUiModel.isShop4NopEntry;
        }
        if ((i11 & 32) != 0) {
            z14 = kVOnlineOrderEntryUiModel.isDigitalSavingsPromoEntry;
        }
        boolean z15 = z13;
        boolean z16 = z14;
        return kVOnlineOrderEntryUiModel.c(orderEntry, z11, num, z12, z15, z16);
    }

    /* JADX INFO: renamed from: B, reason: from getter */
    public final boolean getRedeemLoyaltyPointsForProduct() {
        return this.redeemLoyaltyPointsForProduct;
    }

    /* JADX INFO: renamed from: C, reason: from getter */
    public final boolean getShouldDisplayBasePrice() {
        return this.shouldDisplayBasePrice;
    }

    /* JADX INFO: renamed from: D, reason: from getter */
    public final boolean getShouldDisplayRedeemLoyaltyPoints() {
        return this.shouldDisplayRedeemLoyaltyPoints;
    }

    public final List<MissedPromotion> E() {
        return this.sortedMissedOffers;
    }

    /* JADX INFO: renamed from: F, reason: from getter */
    public final String getTotalFormattedValue() {
        return this.totalFormattedValue;
    }

    public final List<MissedPromotion> G() {
        return this.upsellPromotions;
    }

    public final boolean H(int entryPoints, int userPoints, int quantity) {
        return U(entryPoints, userPoints, quantity) == null;
    }

    public final boolean I() {
        Price basePriceWithDiscount;
        Price basePrice;
        OrderEntry orderEntry = this.entry;
        Double value = null;
        Double value2 = (orderEntry == null || (basePrice = orderEntry.getBasePrice()) == null) ? null : basePrice.getValue();
        OrderEntry orderEntry2 = this.entry;
        if (orderEntry2 != null && (basePriceWithDiscount = orderEntry2.getBasePriceWithDiscount()) != null) {
            value = basePriceWithDiscount.getValue();
        }
        return !s.c(value2, value);
    }

    public final boolean J() {
        return k.e(this.entry);
    }

    /* JADX INFO: renamed from: K, reason: from getter */
    public final boolean getIsDigitalProduct() {
        return this.isDigitalProduct;
    }

    /* JADX INFO: renamed from: L, reason: from getter */
    public final boolean getIsDigitalSavingsPromoEntry() {
        return this.isDigitalSavingsPromoEntry;
    }

    /* JADX INFO: renamed from: M, reason: from getter */
    public final boolean getIsFastlaneProduct() {
        return this.isFastlaneProduct;
    }

    /* JADX INFO: renamed from: N, reason: from getter */
    public final boolean getIsLoyaltyProduct() {
        return this.isLoyaltyProduct;
    }

    /* JADX INFO: renamed from: O, reason: from getter */
    public final boolean getIsMarketplaceProduct() {
        return this.isMarketplaceProduct;
    }

    /* JADX INFO: renamed from: P, reason: from getter */
    public final boolean getIsMedicalProduct() {
        return this.isMedicalProduct;
    }

    /* JADX INFO: renamed from: Q, reason: from getter */
    public final boolean getIsMissingOfferUpsellFreeProductPromotion() {
        return this.isMissingOfferUpsellFreeProductPromotion;
    }

    public final boolean R(int quantity) {
        return V(quantity) == null;
    }

    /* JADX INFO: renamed from: S, reason: from getter */
    public boolean getIsSelected() {
        return this.isSelected;
    }

    /* JADX INFO: renamed from: T, reason: from getter */
    public final boolean getIsShop4NopEntry() {
        return this.isShop4NopEntry;
    }

    public final boolean a(boolean shouldCheckStockLevel) {
        Integer quantity;
        if (!shouldCheckStockLevel) {
            return true;
        }
        OrderEntry orderEntry = this.entry;
        return ((orderEntry == null || (quantity = orderEntry.getQuantity()) == null) ? Integer.MAX_VALUE : quantity.intValue()) < k(true);
    }

    public final boolean b(boolean shouldCheckStockLevel, int currentQuantity) {
        return !shouldCheckStockLevel || currentQuantity < k(true);
    }

    public final KVOnlineOrderEntryUiModel c(OrderEntry entry, boolean isSelected, Integer userPoints, boolean shouldCartShowBasePriceWithFullDiscount, boolean isShop4NopEntry, boolean isDigitalSavingsPromoEntry) {
        return new KVOnlineOrderEntryUiModel(entry, isSelected, userPoints, shouldCartShowBasePriceWithFullDiscount, isShop4NopEntry, isDigitalSavingsPromoEntry);
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getAppliedPromotionMessage() {
        return this.appliedPromotionMessage;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof KVOnlineOrderEntryUiModel)) {
            return false;
        }
        KVOnlineOrderEntryUiModel kVOnlineOrderEntryUiModel = (KVOnlineOrderEntryUiModel) other;
        return s.e(this.entry, kVOnlineOrderEntryUiModel.entry) && this.isSelected == kVOnlineOrderEntryUiModel.isSelected && s.e(this.userPoints, kVOnlineOrderEntryUiModel.userPoints) && this.shouldCartShowBasePriceWithFullDiscount == kVOnlineOrderEntryUiModel.shouldCartShowBasePriceWithFullDiscount && this.isShop4NopEntry == kVOnlineOrderEntryUiModel.isShop4NopEntry && this.isDigitalSavingsPromoEntry == kVOnlineOrderEntryUiModel.isDigitalSavingsPromoEntry;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getAppliedPromotionName() {
        return this.appliedPromotionName;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getAppliedPromotionPopupTitle() {
        return this.appliedPromotionPopupTitle;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getBasePriceFormattedValue() {
        return this.basePriceFormattedValue;
    }

    public int hashCode() {
        OrderEntry orderEntry = this.entry;
        int iHashCode = (((orderEntry == null ? 0 : orderEntry.hashCode()) * 31) + Boolean.hashCode(this.isSelected)) * 31;
        Integer num = this.userPoints;
        return ((((((iHashCode + (num != null ? num.hashCode() : 0)) * 31) + Boolean.hashCode(this.shouldCartShowBasePriceWithFullDiscount)) * 31) + Boolean.hashCode(this.isShop4NopEntry)) * 31) + Boolean.hashCode(this.isDigitalSavingsPromoEntry);
    }

    public final String i() {
        Price basePrice;
        Double value;
        OrderEntry orderEntry = this.entry;
        String string = new BigDecimal((orderEntry == null || (basePrice = orderEntry.getBasePrice()) == null || (value = basePrice.getValue()) == null) ? 0.0d : value.doubleValue()).setScale(2, RoundingMode.HALF_UP).toString();
        s.h(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final OrderEntry getEntry() {
        return this.entry;
    }

    public final int k(boolean shouldCheckStockLevel) {
        Product product;
        Integer maxOrderQuantity;
        Product product2;
        Integer maxOrderQuantity2;
        Stock stockData;
        Long stockLevel;
        int iIntValue = Integer.MAX_VALUE;
        if (!shouldCheckStockLevel) {
            OrderEntry orderEntry = this.entry;
            if (orderEntry == null || (product = orderEntry.getProduct()) == null || (maxOrderQuantity = product.getMaxOrderQuantity()) == null) {
                return Integer.MAX_VALUE;
            }
            return maxOrderQuantity.intValue();
        }
        OrderEntry orderEntry2 = this.entry;
        int iLongValue = (orderEntry2 == null || (stockData = orderEntry2.getStockData()) == null || (stockLevel = stockData.getStockLevel()) == null) ? Integer.MAX_VALUE : (int) stockLevel.longValue();
        OrderEntry orderEntry3 = this.entry;
        if (orderEntry3 != null && (product2 = orderEntry3.getProduct()) != null && (maxOrderQuantity2 = product2.getMaxOrderQuantity()) != null) {
            iIntValue = maxOrderQuantity2.intValue();
        }
        return Math.min(iLongValue, iIntValue);
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final int getMaxQuantity() {
        return this.maxQuantity;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final int getMinQuantity() {
        return this.minQuantity;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final String getMissedPromotionMessage() {
        return this.missedPromotionMessage;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final String getMissedPromotionName() {
        return this.missedPromotionName;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final String getMissedPromotionPopupTitle() {
        return this.missedPromotionPopupTitle;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final String getMissingOfferSubTitle() {
        return this.missingOfferSubTitle;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final String getMissingOfferTitle() {
        return this.missingOfferTitle;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final String getMissingOfferUrl() {
        return this.missingOfferUrl;
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final int getNumber() {
        return this.number;
    }

    public String toString() {
        return "KVOnlineOrderEntryUiModel(entry=" + this.entry + ", isSelected=" + this.isSelected + ", userPoints=" + this.userPoints + ", shouldCartShowBasePriceWithFullDiscount=" + this.shouldCartShowBasePriceWithFullDiscount + ", isShop4NopEntry=" + this.isShop4NopEntry + ", isDigitalSavingsPromoEntry=" + this.isDigitalSavingsPromoEntry + ")";
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final String getOfferId() {
        return this.offerId;
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final String getPickupFormattedAddress() {
        return this.pickupFormattedAddress;
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public final String getProductCode() {
        return this.productCode;
    }

    /* JADX INFO: renamed from: x, reason: from getter */
    public final String getProductName() {
        return this.productName;
    }

    /* JADX INFO: renamed from: y, reason: from getter */
    public final int getQuantity() {
        return this.quantity;
    }

    public final d z(int quantity) {
        return V(quantity);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:114:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x043b  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x006c A[PHI: r9
      0x006c: PHI (r9v120 java.lang.Double) = (r9v10 java.lang.Double), (r9v123 java.lang.Double) binds: [B:46:0x007f, B:39:0x006a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public KVOnlineOrderEntryUiModel(com.ovolab.asw.consumer2.network.model.order.OrderEntry r8, boolean r9, java.lang.Integer r10, boolean r11, boolean r12, boolean r13) {
        /*
            Method dump skipped, instruction units count: 1295
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ib0.KVOnlineOrderEntryUiModel.<init>(com.ovolab.asw.consumer2.network.model.order.OrderEntry, boolean, java.lang.Integer, boolean, boolean, boolean):void");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ KVOnlineOrderEntryUiModel(OrderEntry orderEntry, boolean z11, Integer num, boolean z12, boolean z13, boolean z14, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        orderEntry = (i11 & 1) != 0 ? null : orderEntry;
        z11 = (i11 & 2) != 0 ? false : z11;
        num = (i11 & 4) != 0 ? null : num;
        if ((i11 & 8) != 0) {
            try {
                z12 = s.e(KVApp.INSTANCE.get().E(aa0.a.ShouldCartShowBasePriceWithFullDiscount), Boolean.TRUE);
            } catch (Exception unused) {
                z12 = false;
            }
        }
        this(orderEntry, z11, num, z12, (i11 & 16) != 0 ? false : z13, (i11 & 32) != 0 ? false : z14);
    }
}
