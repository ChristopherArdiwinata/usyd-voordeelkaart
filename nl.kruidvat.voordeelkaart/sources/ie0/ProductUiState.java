package ie0;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.product.Product;
import com.ovolab.criteo.model.CriteoPlacementRendering;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import ie0.a0;
import java.util.Iterator;
import java.util.List;
import kd0.CriteoBeacon;
import kotlin.EnumC3197y;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: ie0.e0, reason: from toString */
/* JADX INFO: compiled from: ProductUseCase.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b?\b\u0087\b\u0018\u00002\u00020\u0001B\u00ad\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\n\u0012\b\b\u0002\u0010\u000e\u001a\u00020\n\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0004\u0012\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\b\b\u0002\u0010\u0013\u001a\u00020\n\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0014\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u001c\u001a\u00020\n\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u0012\b\b\u0002\u0010\u001f\u001a\u00020\n\u0012\u0006\u0010!\u001a\u00020 \u0012\u000e\b\u0002\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\u0010\u0012\u001a\b\u0002\u0010%\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00040$0\u0010\u0012\u000e\b\u0002\u0010'\u001a\b\u0012\u0004\u0012\u00020&0\u0010\u0012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010(¢\u0006\u0004\b*\u0010+J¼\u0002\u0010,\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\n2\b\b\u0002\u0010\u000e\u001a\u00020\n2\b\b\u0002\u0010\u000f\u001a\u00020\u00042\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\b\b\u0002\u0010\u0013\u001a\u00020\n2\b\b\u0002\u0010\u0015\u001a\u00020\u00142\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u001c\u001a\u00020\n2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\b\u0002\u0010\u001f\u001a\u00020\n2\b\b\u0002\u0010!\u001a\u00020 2\u000e\b\u0002\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\u00102\u001a\b\u0002\u0010%\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00040$0\u00102\u000e\b\u0002\u0010'\u001a\b\u0012\u0004\u0012\u00020&0\u00102\n\b\u0002\u0010)\u001a\u0004\u0018\u00010(HÆ\u0001¢\u0006\u0004\b,\u0010-J\u0010\u0010.\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b.\u0010/J\u0010\u00100\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b0\u00101J\u001a\u00103\u001a\u00020\n2\b\u00102\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b3\u00104R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b,\u00105\u001a\u0004\b6\u00107R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u00101R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b?\u00109\u001a\u0004\b@\u00101R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b=\u0010A\u001a\u0004\bB\u0010CR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b@\u0010D\u001a\u0004\bE\u0010FR\u0017\u0010\f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\bG\u0010D\u001a\u0004\bH\u0010FR\u0017\u0010\r\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\bI\u0010D\u001a\u0004\bJ\u0010FR\u0017\u0010\u000e\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\bK\u0010D\u001a\u0004\bL\u0010FR\u0017\u0010\u000f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bE\u00109\u001a\u0004\bM\u00101R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0006¢\u0006\f\n\u0004\bH\u0010N\u001a\u0004\bO\u0010PR\u0017\u0010\u0013\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\bM\u0010D\u001a\u0004\bQ\u0010FR\u0017\u0010\u0015\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\bR\u0010S\u001a\u0004\bT\u0010UR\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\bB\u0010V\u001a\u0004\bW\u0010XR\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006¢\u0006\f\n\u0004\bY\u0010Z\u001a\u0004\bI\u0010[R\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\bT\u0010<\u001a\u0004\b?\u0010>R\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b6\u0010<\u001a\u0004\b\\\u0010>R\u0017\u0010\u001c\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b:\u0010D\u001a\u0004\b]\u0010FR\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0006¢\u0006\f\n\u0004\bW\u0010^\u001a\u0004\bY\u0010/R\u0017\u0010\u001f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\\\u0010D\u001a\u0004\b_\u0010FR\u0017\u0010!\u001a\u00020 8\u0006¢\u0006\f\n\u0004\b`\u0010a\u001a\u0004\bG\u0010bR\u001d\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\u00108\u0006¢\u0006\f\n\u0004\bc\u0010N\u001a\u0004\b`\u0010PR)\u0010%\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00040$0\u00108\u0006¢\u0006\f\n\u0004\bJ\u0010N\u001a\u0004\bK\u0010PR\u001d\u0010'\u001a\b\u0012\u0004\u0012\u00020&0\u00108\u0006¢\u0006\f\n\u0004\bL\u0010N\u001a\u0004\b;\u0010PR\u0019\u0010)\u001a\u0004\u0018\u00010(8\u0006¢\u0006\f\n\u0004\b_\u0010d\u001a\u0004\bR\u0010eR\u0017\u0010f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b]\u0010D\u001a\u0004\bc\u0010F¨\u0006g"}, d2 = {"Lie0/e0;", "", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "product", "", "quantity", "cartMaxOrderQuantity", "cartMinOrderQuantity", "Lie0/a0;", "notifyStatus", "", "hasWishlist", "inWishlist", "isLoggedUser", "isLoyaltyUser", "loyaltyPointsBalance", "", "Lie0/b;", "approvablePromos", "isSponsored", "Lid0/q;", "plpRenderingType", "Lcom/ovolab/criteo/model/CriteoPlacementRendering;", "rendering", "Lkd0/h;", "criteoBeacon", "bannerPage", "stockLevel", "isOutOfStock", "", "outOfStockLabel", "isOfflineNoteEnabled", "Ltb0/y;", "cartProductType", "Lda0/s;", "uspItems", "Ll30/s;", "dynamicUSPItems", "Lda0/b;", "apdItems", "Lie0/d0;", "medicalInfo", "<init>", "(Lcom/ovolab/asw/consumer2/network/model/product/Product;ILjava/lang/Integer;ILie0/a0;ZZZZILjava/util/List;ZLid0/q;Lcom/ovolab/criteo/model/CriteoPlacementRendering;Lkd0/h;Ljava/lang/Integer;Ljava/lang/Integer;ZLjava/lang/String;ZLtb0/y;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lie0/d0;)V", "a", "(Lcom/ovolab/asw/consumer2/network/model/product/Product;ILjava/lang/Integer;ILie0/a0;ZZZZILjava/util/List;ZLid0/q;Lcom/ovolab/criteo/model/CriteoPlacementRendering;Lkd0/h;Ljava/lang/Integer;Ljava/lang/Integer;ZLjava/lang/String;ZLtb0/y;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lie0/d0;)Lie0/e0;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "q", "()Lcom/ovolab/asw/consumer2/network/model/product/Product;", "b", "I", "r", "c", "Ljava/lang/Integer;", "e", "()Ljava/lang/Integer;", "d", "f", "Lie0/a0;", "n", "()Lie0/a0;", "Z", "j", "()Z", "g", "k", "h", "w", "i", "x", "l", "Ljava/util/List;", "getApprovablePromos", "()Ljava/util/List;", "A", "m", "Lid0/q;", "p", "()Lid0/q;", "Lcom/ovolab/criteo/model/CriteoPlacementRendering;", "s", "()Lcom/ovolab/criteo/model/CriteoPlacementRendering;", "o", "Lkd0/h;", "()Lkd0/h;", "t", "z", "Ljava/lang/String;", "y", "u", "Ltb0/y;", "()Ltb0/y;", "v", "Lie0/d0;", "()Lie0/d0;", "isInShop4Nop", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class ProductUiState {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final Product product;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final int quantity;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final Integer cartMaxOrderQuantity;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final int cartMinOrderQuantity;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final a0 notifyStatus;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean hasWishlist;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean inWishlist;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isLoggedUser;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isLoyaltyUser;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata and from toString */
    private final int loyaltyPointsBalance;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<ApprovablePromoState> approvablePromos;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isSponsored;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata and from toString */
    private final id0.q plpRenderingType;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata and from toString */
    private final CriteoPlacementRendering rendering;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata and from toString */
    private final CriteoBeacon criteoBeacon;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata and from toString */
    private final Integer bannerPage;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata and from toString */
    private final Integer stockLevel;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isOutOfStock;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata and from toString */
    private final String outOfStockLabel;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isOfflineNoteEnabled;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata and from toString */
    private final EnumC3197y cartProductType;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<da0.s> uspItems;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<l30.s<String, Integer>> dynamicUSPItems;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<da0.b> apdItems;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata and from toString */
    private final ProductMedicalInfo medicalInfo;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private final boolean isInShop4Nop;

    /* JADX WARN: Multi-variable type inference failed */
    public ProductUiState(Product product, int i11, Integer num, int i12, a0 notifyStatus, boolean z11, boolean z12, boolean z13, boolean z14, int i13, List<ApprovablePromoState> approvablePromos, boolean z15, id0.q plpRenderingType, CriteoPlacementRendering criteoPlacementRendering, CriteoBeacon hVar, Integer num2, Integer num3, boolean z16, String str, boolean z17, EnumC3197y cartProductType, List<? extends da0.s> uspItems, List<l30.s<String, Integer>> dynamicUSPItems, List<? extends da0.b> apdItems, ProductMedicalInfo productMedicalInfo) {
        kotlin.jvm.internal.s.i(product, "product");
        kotlin.jvm.internal.s.i(notifyStatus, "notifyStatus");
        kotlin.jvm.internal.s.i(approvablePromos, "approvablePromos");
        kotlin.jvm.internal.s.i(plpRenderingType, "plpRenderingType");
        kotlin.jvm.internal.s.i(cartProductType, "cartProductType");
        kotlin.jvm.internal.s.i(uspItems, "uspItems");
        kotlin.jvm.internal.s.i(dynamicUSPItems, "dynamicUSPItems");
        kotlin.jvm.internal.s.i(apdItems, "apdItems");
        this.product = product;
        this.quantity = i11;
        this.cartMaxOrderQuantity = num;
        this.cartMinOrderQuantity = i12;
        this.notifyStatus = notifyStatus;
        this.hasWishlist = z11;
        this.inWishlist = z12;
        this.isLoggedUser = z13;
        this.isLoyaltyUser = z14;
        this.loyaltyPointsBalance = i13;
        this.approvablePromos = approvablePromos;
        this.isSponsored = z15;
        this.plpRenderingType = plpRenderingType;
        this.rendering = criteoPlacementRendering;
        this.criteoBeacon = hVar;
        this.bannerPage = num2;
        this.stockLevel = num3;
        this.isOutOfStock = z16;
        this.outOfStockLabel = str;
        this.isOfflineNoteEnabled = z17;
        this.cartProductType = cartProductType;
        this.uspItems = uspItems;
        this.dynamicUSPItems = dynamicUSPItems;
        this.apdItems = apdItems;
        this.medicalInfo = productMedicalInfo;
        boolean z18 = false;
        if (approvablePromos == null || !approvablePromos.isEmpty()) {
            Iterator<T> it = approvablePromos.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                ApprovablePromoState approvablePromoState = (ApprovablePromoState) it.next();
                if (approvablePromoState.getType() == da0.e.SHOP_4_NOP && approvablePromoState.getIsApproved()) {
                    z18 = true;
                    break;
                }
            }
        }
        this.isInShop4Nop = z18;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ProductUiState b(ProductUiState productUiState, Product product, int i11, Integer num, int i12, a0 a0Var, boolean z11, boolean z12, boolean z13, boolean z14, int i13, List list, boolean z15, id0.q qVar, CriteoPlacementRendering criteoPlacementRendering, CriteoBeacon hVar, Integer num2, Integer num3, boolean z16, String str, boolean z17, EnumC3197y enumC3197y, List list2, List list3, List list4, ProductMedicalInfo productMedicalInfo, int i14, Object obj) {
        ProductMedicalInfo productMedicalInfo2;
        List list5;
        Product product2 = (i14 & 1) != 0 ? productUiState.product : product;
        int i15 = (i14 & 2) != 0 ? productUiState.quantity : i11;
        Integer num4 = (i14 & 4) != 0 ? productUiState.cartMaxOrderQuantity : num;
        int i16 = (i14 & 8) != 0 ? productUiState.cartMinOrderQuantity : i12;
        a0 a0Var2 = (i14 & 16) != 0 ? productUiState.notifyStatus : a0Var;
        boolean z18 = (i14 & 32) != 0 ? productUiState.hasWishlist : z11;
        boolean z19 = (i14 & 64) != 0 ? productUiState.inWishlist : z12;
        boolean z21 = (i14 & 128) != 0 ? productUiState.isLoggedUser : z13;
        boolean z22 = (i14 & 256) != 0 ? productUiState.isLoyaltyUser : z14;
        int i17 = (i14 & 512) != 0 ? productUiState.loyaltyPointsBalance : i13;
        List list6 = (i14 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? productUiState.approvablePromos : list;
        boolean z23 = (i14 & 2048) != 0 ? productUiState.isSponsored : z15;
        id0.q qVar2 = (i14 & 4096) != 0 ? productUiState.plpRenderingType : qVar;
        CriteoPlacementRendering criteoPlacementRendering2 = (i14 & 8192) != 0 ? productUiState.rendering : criteoPlacementRendering;
        Product product3 = product2;
        CriteoBeacon hVar2 = (i14 & 16384) != 0 ? productUiState.criteoBeacon : hVar;
        Integer num5 = (i14 & 32768) != 0 ? productUiState.bannerPage : num2;
        Integer num6 = (i14 & WXMediaMessage.THUMB_LENGTH_LIMIT) != 0 ? productUiState.stockLevel : num3;
        boolean z24 = (i14 & WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT) != 0 ? productUiState.isOutOfStock : z16;
        String str2 = (i14 & 262144) != 0 ? productUiState.outOfStockLabel : str;
        boolean z25 = (i14 & 524288) != 0 ? productUiState.isOfflineNoteEnabled : z17;
        EnumC3197y enumC3197y2 = (i14 & 1048576) != 0 ? productUiState.cartProductType : enumC3197y;
        List list7 = (i14 & 2097152) != 0 ? productUiState.uspItems : list2;
        List list8 = (i14 & 4194304) != 0 ? productUiState.dynamicUSPItems : list3;
        List list9 = (i14 & 8388608) != 0 ? productUiState.apdItems : list4;
        if ((i14 & 16777216) != 0) {
            list5 = list9;
            productMedicalInfo2 = productUiState.medicalInfo;
        } else {
            productMedicalInfo2 = productMedicalInfo;
            list5 = list9;
        }
        return productUiState.a(product3, i15, num4, i16, a0Var2, z18, z19, z21, z22, i17, list6, z23, qVar2, criteoPlacementRendering2, hVar2, num5, num6, z24, str2, z25, enumC3197y2, list7, list8, list5, productMedicalInfo2);
    }

    /* JADX INFO: renamed from: A, reason: from getter */
    public final boolean getIsSponsored() {
        return this.isSponsored;
    }

    public final ProductUiState a(Product product, int quantity, Integer cartMaxOrderQuantity, int cartMinOrderQuantity, a0 notifyStatus, boolean hasWishlist, boolean inWishlist, boolean isLoggedUser, boolean isLoyaltyUser, int loyaltyPointsBalance, List<ApprovablePromoState> approvablePromos, boolean isSponsored, id0.q plpRenderingType, CriteoPlacementRendering rendering, CriteoBeacon criteoBeacon, Integer bannerPage, Integer stockLevel, boolean isOutOfStock, String outOfStockLabel, boolean isOfflineNoteEnabled, EnumC3197y cartProductType, List<? extends da0.s> uspItems, List<l30.s<String, Integer>> dynamicUSPItems, List<? extends da0.b> apdItems, ProductMedicalInfo medicalInfo) {
        kotlin.jvm.internal.s.i(product, "product");
        kotlin.jvm.internal.s.i(notifyStatus, "notifyStatus");
        kotlin.jvm.internal.s.i(approvablePromos, "approvablePromos");
        kotlin.jvm.internal.s.i(plpRenderingType, "plpRenderingType");
        kotlin.jvm.internal.s.i(cartProductType, "cartProductType");
        kotlin.jvm.internal.s.i(uspItems, "uspItems");
        kotlin.jvm.internal.s.i(dynamicUSPItems, "dynamicUSPItems");
        kotlin.jvm.internal.s.i(apdItems, "apdItems");
        return new ProductUiState(product, quantity, cartMaxOrderQuantity, cartMinOrderQuantity, notifyStatus, hasWishlist, inWishlist, isLoggedUser, isLoyaltyUser, loyaltyPointsBalance, approvablePromos, isSponsored, plpRenderingType, rendering, criteoBeacon, bannerPage, stockLevel, isOutOfStock, outOfStockLabel, isOfflineNoteEnabled, cartProductType, uspItems, dynamicUSPItems, apdItems, medicalInfo);
    }

    public final List<da0.b> c() {
        return this.apdItems;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Integer getBannerPage() {
        return this.bannerPage;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final Integer getCartMaxOrderQuantity() {
        return this.cartMaxOrderQuantity;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductUiState)) {
            return false;
        }
        ProductUiState productUiState = (ProductUiState) other;
        return kotlin.jvm.internal.s.e(this.product, productUiState.product) && this.quantity == productUiState.quantity && kotlin.jvm.internal.s.e(this.cartMaxOrderQuantity, productUiState.cartMaxOrderQuantity) && this.cartMinOrderQuantity == productUiState.cartMinOrderQuantity && kotlin.jvm.internal.s.e(this.notifyStatus, productUiState.notifyStatus) && this.hasWishlist == productUiState.hasWishlist && this.inWishlist == productUiState.inWishlist && this.isLoggedUser == productUiState.isLoggedUser && this.isLoyaltyUser == productUiState.isLoyaltyUser && this.loyaltyPointsBalance == productUiState.loyaltyPointsBalance && kotlin.jvm.internal.s.e(this.approvablePromos, productUiState.approvablePromos) && this.isSponsored == productUiState.isSponsored && this.plpRenderingType == productUiState.plpRenderingType && kotlin.jvm.internal.s.e(this.rendering, productUiState.rendering) && kotlin.jvm.internal.s.e(this.criteoBeacon, productUiState.criteoBeacon) && kotlin.jvm.internal.s.e(this.bannerPage, productUiState.bannerPage) && kotlin.jvm.internal.s.e(this.stockLevel, productUiState.stockLevel) && this.isOutOfStock == productUiState.isOutOfStock && kotlin.jvm.internal.s.e(this.outOfStockLabel, productUiState.outOfStockLabel) && this.isOfflineNoteEnabled == productUiState.isOfflineNoteEnabled && this.cartProductType == productUiState.cartProductType && kotlin.jvm.internal.s.e(this.uspItems, productUiState.uspItems) && kotlin.jvm.internal.s.e(this.dynamicUSPItems, productUiState.dynamicUSPItems) && kotlin.jvm.internal.s.e(this.apdItems, productUiState.apdItems) && kotlin.jvm.internal.s.e(this.medicalInfo, productUiState.medicalInfo);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final int getCartMinOrderQuantity() {
        return this.cartMinOrderQuantity;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final EnumC3197y getCartProductType() {
        return this.cartProductType;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final CriteoBeacon getCriteoBeacon() {
        return this.criteoBeacon;
    }

    public int hashCode() {
        int iHashCode = ((this.product.hashCode() * 31) + Integer.hashCode(this.quantity)) * 31;
        Integer num = this.cartMaxOrderQuantity;
        int iHashCode2 = (((((((((((((((((((((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + Integer.hashCode(this.cartMinOrderQuantity)) * 31) + this.notifyStatus.hashCode()) * 31) + Boolean.hashCode(this.hasWishlist)) * 31) + Boolean.hashCode(this.inWishlist)) * 31) + Boolean.hashCode(this.isLoggedUser)) * 31) + Boolean.hashCode(this.isLoyaltyUser)) * 31) + Integer.hashCode(this.loyaltyPointsBalance)) * 31) + this.approvablePromos.hashCode()) * 31) + Boolean.hashCode(this.isSponsored)) * 31) + this.plpRenderingType.hashCode()) * 31;
        CriteoPlacementRendering criteoPlacementRendering = this.rendering;
        int iHashCode3 = (iHashCode2 + (criteoPlacementRendering == null ? 0 : criteoPlacementRendering.hashCode())) * 31;
        CriteoBeacon hVar = this.criteoBeacon;
        int iHashCode4 = (iHashCode3 + (hVar == null ? 0 : hVar.hashCode())) * 31;
        Integer num2 = this.bannerPage;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.stockLevel;
        int iHashCode6 = (((iHashCode5 + (num3 == null ? 0 : num3.hashCode())) * 31) + Boolean.hashCode(this.isOutOfStock)) * 31;
        String str = this.outOfStockLabel;
        int iHashCode7 = (((((((((((iHashCode6 + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.isOfflineNoteEnabled)) * 31) + this.cartProductType.hashCode()) * 31) + this.uspItems.hashCode()) * 31) + this.dynamicUSPItems.hashCode()) * 31) + this.apdItems.hashCode()) * 31;
        ProductMedicalInfo productMedicalInfo = this.medicalInfo;
        return iHashCode7 + (productMedicalInfo != null ? productMedicalInfo.hashCode() : 0);
    }

    public final List<l30.s<String, Integer>> i() {
        return this.dynamicUSPItems;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final boolean getHasWishlist() {
        return this.hasWishlist;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final boolean getInWishlist() {
        return this.inWishlist;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final int getLoyaltyPointsBalance() {
        return this.loyaltyPointsBalance;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final ProductMedicalInfo getMedicalInfo() {
        return this.medicalInfo;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final a0 getNotifyStatus() {
        return this.notifyStatus;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final String getOutOfStockLabel() {
        return this.outOfStockLabel;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final id0.q getPlpRenderingType() {
        return this.plpRenderingType;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final Product getProduct() {
        return this.product;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final int getQuantity() {
        return this.quantity;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final CriteoPlacementRendering getRendering() {
        return this.rendering;
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final Integer getStockLevel() {
        return this.stockLevel;
    }

    public String toString() {
        return "ProductUiState(product=" + this.product + ", quantity=" + this.quantity + ", cartMaxOrderQuantity=" + this.cartMaxOrderQuantity + ", cartMinOrderQuantity=" + this.cartMinOrderQuantity + ", notifyStatus=" + this.notifyStatus + ", hasWishlist=" + this.hasWishlist + ", inWishlist=" + this.inWishlist + ", isLoggedUser=" + this.isLoggedUser + ", isLoyaltyUser=" + this.isLoyaltyUser + ", loyaltyPointsBalance=" + this.loyaltyPointsBalance + ", approvablePromos=" + this.approvablePromos + ", isSponsored=" + this.isSponsored + ", plpRenderingType=" + this.plpRenderingType + ", rendering=" + this.rendering + ", criteoBeacon=" + this.criteoBeacon + ", bannerPage=" + this.bannerPage + ", stockLevel=" + this.stockLevel + ", isOutOfStock=" + this.isOutOfStock + ", outOfStockLabel=" + this.outOfStockLabel + ", isOfflineNoteEnabled=" + this.isOfflineNoteEnabled + ", cartProductType=" + this.cartProductType + ", uspItems=" + this.uspItems + ", dynamicUSPItems=" + this.dynamicUSPItems + ", apdItems=" + this.apdItems + ", medicalInfo=" + this.medicalInfo + ")";
    }

    public final List<da0.s> u() {
        return this.uspItems;
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final boolean getIsInShop4Nop() {
        return this.isInShop4Nop;
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public final boolean getIsLoggedUser() {
        return this.isLoggedUser;
    }

    /* JADX INFO: renamed from: x, reason: from getter */
    public final boolean getIsLoyaltyUser() {
        return this.isLoyaltyUser;
    }

    /* JADX INFO: renamed from: y, reason: from getter */
    public final boolean getIsOfflineNoteEnabled() {
        return this.isOfflineNoteEnabled;
    }

    /* JADX INFO: renamed from: z, reason: from getter */
    public final boolean getIsOutOfStock() {
        return this.isOutOfStock;
    }

    public /* synthetic */ ProductUiState(Product product, int i11, Integer num, int i12, a0 a0Var, boolean z11, boolean z12, boolean z13, boolean z14, int i13, List list, boolean z15, id0.q qVar, CriteoPlacementRendering criteoPlacementRendering, CriteoBeacon hVar, Integer num2, Integer num3, boolean z16, String str, boolean z17, EnumC3197y enumC3197y, List list2, List list3, List list4, ProductMedicalInfo productMedicalInfo, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(product, i11, (i14 & 4) != 0 ? null : num, (i14 & 8) != 0 ? 1 : i12, (i14 & 16) != 0 ? a0.a.f37988a : a0Var, (i14 & 32) != 0 ? false : z11, (i14 & 64) != 0 ? false : z12, (i14 & 128) != 0 ? false : z13, (i14 & 256) != 0 ? false : z14, (i14 & 512) != 0 ? 0 : i13, (i14 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? kotlin.collections.u.n() : list, (i14 & 2048) != 0 ? false : z15, (i14 & 4096) != 0 ? id0.q.PRODUCT : qVar, (i14 & 8192) != 0 ? null : criteoPlacementRendering, (i14 & 16384) != 0 ? null : hVar, (32768 & i14) != 0 ? null : num2, (65536 & i14) != 0 ? null : num3, (131072 & i14) != 0 ? false : z16, (262144 & i14) != 0 ? null : str, (524288 & i14) != 0 ? false : z17, enumC3197y, (2097152 & i14) != 0 ? kotlin.collections.u.n() : list2, (4194304 & i14) != 0 ? kotlin.collections.u.n() : list3, (8388608 & i14) != 0 ? kotlin.collections.u.n() : list4, (i14 & 16777216) != 0 ? null : productMedicalInfo);
    }
}
