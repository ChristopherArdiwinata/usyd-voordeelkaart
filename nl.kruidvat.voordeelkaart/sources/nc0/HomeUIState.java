package nc0;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.user.User;
import com.ovolab.asw.consumer2.network.model.wishlist.Wishlist;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.opensdk.modelmsg.WXVideoFileObject;
import ez.GandalfDotVuCustomer;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import lc0.LocationAvailability;
import vz.GandalfUIMultipleHP;

/* JADX INFO: renamed from: nc0.t0, reason: from toString */
/* JADX INFO: compiled from: HomeUIState.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b[\b\u0087\b\u0018\u00002\u00020\u0001B·\u0003\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\f\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0007\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\u001a\b\u0002\u0010\u0013\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00040\u0011\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0007\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u0007\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e\u0012\b\b\u0002\u0010 \u001a\u00020\u0007\u0012\u000e\b\u0002\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00020!\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010$\u001a\u00020\u0007\u0012\u000e\b\u0002\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\u000e\b\u0002\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\b\b\u0002\u0010(\u001a\u00020'\u0012\u000e\b\u0002\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\u000e\b\u0002\u0010+\u001a\b\u0012\u0004\u0012\u00020*0\u0004\u0012\b\b\u0002\u0010,\u001a\u00020\u0007\u0012\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\u0002\u0012\u000e\b\u0002\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004\u0012\u0014\b\u0002\u0010/\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\r0\u0011\u0012\b\b\u0002\u00101\u001a\u000200\u0012\b\b\u0002\u00103\u001a\u000202¢\u0006\u0004\b4\u00105JÀ\u0003\u00106\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\u00072\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00022\u001a\b\u0002\u0010\u0013\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00040\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u00072\b\b\u0002\u0010\u0015\u001a\u00020\u00072\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\b\u0002\u0010\u001b\u001a\u00020\u00072\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u001d\u001a\u00020\u00072\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\b\u0002\u0010 \u001a\u00020\u00072\u000e\b\u0002\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00020!2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010$\u001a\u00020\u00072\u000e\b\u0002\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\u000e\b\u0002\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\b\b\u0002\u0010(\u001a\u00020'2\u000e\b\u0002\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\u000e\b\u0002\u0010+\u001a\b\u0012\u0004\u0012\u00020*0\u00042\b\b\u0002\u0010,\u001a\u00020\u00072\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\u00022\u000e\b\u0002\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00120\u00042\u0014\b\u0002\u0010/\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\r0\u00112\b\b\u0002\u00101\u001a\u0002002\b\b\u0002\u00103\u001a\u000202HÆ\u0001¢\u0006\u0004\b6\u00107J\u0010\u00108\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b8\u00109J\u0010\u0010:\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b:\u0010;J\u001a\u0010=\u001a\u00020\u00072\b\u0010<\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b=\u0010>R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b6\u0010?\u001a\u0004\b@\u00109R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010DR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\b\b\u0010GR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bH\u0010?\u001a\u0004\bI\u00109R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\bJ\u0010K\u001a\u0004\bE\u0010LR\u0017\u0010\f\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\bM\u0010F\u001a\u0004\bM\u0010GR\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\bN\u0010O\u001a\u0004\bJ\u0010;R\u0017\u0010\u000f\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\bP\u0010F\u001a\u0004\b\u000f\u0010GR\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bQ\u0010?\u001a\u0004\bH\u00109R)\u0010\u0013\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00040\u00118\u0006¢\u0006\f\n\u0004\bR\u0010S\u001a\u0004\bT\u0010UR\u0017\u0010\u0014\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\bV\u0010F\u001a\u0004\bW\u0010GR\u0017\u0010\u0015\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\bX\u0010F\u001a\u0004\bY\u0010GR\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bZ\u0010?\u001a\u0004\b[\u00109R\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006¢\u0006\f\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_R\u0017\u0010\u001b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b`\u0010F\u001a\u0004\b\u001b\u0010GR\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\ba\u0010?\u001a\u0004\bb\u00109R\u0017\u0010\u001d\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\bc\u0010F\u001a\u0004\bd\u0010GR\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0006¢\u0006\f\n\u0004\be\u0010f\u001a\u0004\bg\u0010hR\u0017\u0010 \u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\bi\u0010F\u001a\u0004\b \u0010GR\u001d\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00020!8\u0006¢\u0006\f\n\u0004\bj\u0010k\u001a\u0004\bN\u0010lR\u0019\u0010#\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\bm\u0010n\u001a\u0004\bo\u0010pR\u0017\u0010$\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\bq\u0010F\u001a\u0004\bP\u0010GR\u001d\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0006¢\u0006\f\n\u0004\br\u0010B\u001a\u0004\bs\u0010DR\u001d\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0006¢\u0006\f\n\u0004\bt\u0010B\u001a\u0004\bu\u0010DR\u0017\u0010(\u001a\u00020'8\u0006¢\u0006\f\n\u0004\bv\u0010w\u001a\u0004\bx\u0010yR\u001d\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0006¢\u0006\f\n\u0004\bz\u0010B\u001a\u0004\b{\u0010DR\u001d\u0010+\u001a\b\u0012\u0004\u0012\u00020*0\u00048\u0006¢\u0006\f\n\u0004\b|\u0010B\u001a\u0004\b}\u0010DR\u0017\u0010,\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b~\u0010F\u001a\u0004\b,\u0010GR\u001a\u0010-\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\r\n\u0004\b\u007f\u0010?\u001a\u0005\b\u0080\u0001\u00109R\u001f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00120\u00048\u0006¢\u0006\u000e\n\u0005\b\u0081\u0001\u0010B\u001a\u0005\b\u0082\u0001\u0010DR%\u0010/\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\r0\u00118\u0006¢\u0006\u000e\n\u0005\b\u0083\u0001\u0010S\u001a\u0005\b\u0084\u0001\u0010UR\u001b\u00101\u001a\u0002008\u0006¢\u0006\u0010\n\u0006\b\u0085\u0001\u0010\u0086\u0001\u001a\u0006\b\u0087\u0001\u0010\u0088\u0001R\u001b\u00103\u001a\u0002028\u0006¢\u0006\u0010\n\u0006\b\u0089\u0001\u0010\u008a\u0001\u001a\u0006\b\u008b\u0001\u0010\u008c\u0001¨\u0006\u008d\u0001"}, d2 = {"Lnc0/t0;", "", "", "imageBaseUrl", "La70/c;", "Lpz/a;", "gandalfComponents", "", "isLoadingGandalfComponents", "gandalfComponentsError", "Lvz/c;", "gandalfUIMultipleHP", "useMultipleHP", "", "selectedTabIndex", "isLoading", "selectedGandalfPageId", "La70/d;", "Lsz/j;", "insiderProducts", "insiderProductsLoaded", "success", "showError", "Lcom/ovolab/asw/consumer2/network/model/user/User;", "user", "Ltz/h;", "nearestStore", "isLoadingNearestStore", "nearestStoreError", "wishlistResultSuccess", "Lcom/ovolab/asw/consumer2/network/model/wishlist/Wishlist;", "wishlist", "isUserLoggedIn", "", "userSegments", "hasLoyaltyCard", "isRefreshing", "addToCartIdsInProgress", "addToWishlistIdsInProgress", "Llc0/l3;", "locationAvailability", "productIdsWishlist", "Ltz/c;", "lastOrder", "isLoadingLastOrder", "lastOrderError", "buyAgainProducts", "productCartQuantities", "Lez/a;", "dotVutCustomerData", "Lnc0/y0;", "lastOrderParams", "<init>", "(Ljava/lang/String;La70/c;ZLjava/lang/String;Lvz/c;ZIZLjava/lang/String;La70/d;ZZLjava/lang/String;Lcom/ovolab/asw/consumer2/network/model/user/User;Ltz/h;ZLjava/lang/String;ZLcom/ovolab/asw/consumer2/network/model/wishlist/Wishlist;ZLjava/util/List;Ljava/lang/Boolean;ZLa70/c;La70/c;Llc0/l3;La70/c;La70/c;ZLjava/lang/String;La70/c;La70/d;Lez/a;Lnc0/y0;)V", "a", "(Ljava/lang/String;La70/c;ZLjava/lang/String;Lvz/c;ZIZLjava/lang/String;La70/d;ZZLjava/lang/String;Lcom/ovolab/asw/consumer2/network/model/user/User;Ltz/h;ZLjava/lang/String;ZLcom/ovolab/asw/consumer2/network/model/wishlist/Wishlist;ZLjava/util/List;Ljava/lang/Boolean;ZLa70/c;La70/c;Llc0/l3;La70/c;La70/c;ZLjava/lang/String;La70/c;La70/d;Lez/a;Lnc0/y0;)Lnc0/t0;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getImageBaseUrl", "b", "La70/c;", "getGandalfComponents", "()La70/c;", "c", "Z", "()Z", "d", "getGandalfComponentsError", "e", "Lvz/c;", "()Lvz/c;", "f", "g", "I", "h", "i", "j", "La70/d;", "getInsiderProducts", "()La70/d;", "k", "getInsiderProductsLoaded", "l", "getSuccess", "m", "getShowError", "n", "Lcom/ovolab/asw/consumer2/network/model/user/User;", "getUser", "()Lcom/ovolab/asw/consumer2/network/model/user/User;", "o", "p", "getNearestStoreError", "q", "getWishlistResultSuccess", "r", "Lcom/ovolab/asw/consumer2/network/model/wishlist/Wishlist;", "getWishlist", "()Lcom/ovolab/asw/consumer2/network/model/wishlist/Wishlist;", "s", "t", "Ljava/util/List;", "()Ljava/util/List;", "u", "Ljava/lang/Boolean;", "getHasLoyaltyCard", "()Ljava/lang/Boolean;", "v", "w", "getAddToCartIdsInProgress", "x", "getAddToWishlistIdsInProgress", "y", "Llc0/l3;", "getLocationAvailability", "()Llc0/l3;", "z", "getProductIdsWishlist", "A", "getLastOrder", "B", "C", "getLastOrderError", m20.a.f49006c, "getBuyAgainProducts", "E", "getProductCartQuantities", "F", "Lez/a;", "getDotVutCustomerData", "()Lez/a;", "G", "Lnc0/y0;", "getLastOrderParams", "()Lnc0/y0;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class HomeUIState {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata and from toString */
    private final a70.c<tz.c> lastOrder;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata and from toString */
    private final boolean isLoadingLastOrder;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata and from toString */
    private final String lastOrderError;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata and from toString */
    private final a70.c<sz.j> buyAgainProducts;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata and from toString */
    private final a70.d<String, Integer> productCartQuantities;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata and from toString */
    private final GandalfDotVuCustomer dotVutCustomerData;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata and from toString */
    private final LastOrderParams lastOrderParams;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final String imageBaseUrl;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final a70.c<pz.a> gandalfComponents;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isLoadingGandalfComponents;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final String gandalfComponentsError;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final GandalfUIMultipleHP gandalfUIMultipleHP;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean useMultipleHP;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    private final int selectedTabIndex;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isLoading;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata and from toString */
    private final String selectedGandalfPageId;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata and from toString */
    private final a70.d<String, a70.c<sz.j>> insiderProducts;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean insiderProductsLoaded;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean success;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata and from toString */
    private final String showError;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata and from toString */
    private final User user;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isLoadingNearestStore;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata and from toString */
    private final String nearestStoreError;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean wishlistResultSuccess;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata and from toString */
    private final Wishlist wishlist;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isUserLoggedIn;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<String> userSegments;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata and from toString */
    private final Boolean hasLoyaltyCard;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isRefreshing;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata and from toString */
    private final a70.c<String> addToCartIdsInProgress;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata and from toString */
    private final a70.c<String> addToWishlistIdsInProgress;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata and from toString */
    private final LocationAvailability locationAvailability;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata and from toString */
    private final a70.c<String> productIdsWishlist;

    public HomeUIState() {
        this(null, null, false, null, null, false, 0, false, null, null, false, false, null, null, null, false, null, false, null, false, null, null, false, null, null, null, null, null, false, null, null, null, null, null, -1, 3, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HomeUIState b(HomeUIState homeUIState, String str, a70.c cVar, boolean z11, String str2, GandalfUIMultipleHP gandalfUIMultipleHP, boolean z12, int i11, boolean z13, String str3, a70.d dVar, boolean z14, boolean z15, String str4, User user, tz.h hVar, boolean z16, String str5, boolean z17, Wishlist wishlist, boolean z18, List list, Boolean bool, boolean z19, a70.c cVar2, a70.c cVar3, LocationAvailability locationAvailability, a70.c cVar4, a70.c cVar5, boolean z21, String str6, a70.c cVar6, a70.d dVar2, GandalfDotVuCustomer gandalfDotVuCustomer, LastOrderParams lastOrderParams, int i12, int i13, Object obj) {
        tz.h hVar2;
        LastOrderParams lastOrderParams2;
        GandalfDotVuCustomer gandalfDotVuCustomer2;
        boolean z22;
        Wishlist wishlist2;
        boolean z23;
        List list2;
        Boolean bool2;
        boolean z24;
        a70.c cVar7;
        a70.c cVar8;
        LocationAvailability locationAvailability2;
        a70.c cVar9;
        a70.c cVar10;
        boolean z25;
        String str7;
        a70.c cVar11;
        a70.d dVar3;
        tz.h hVar3;
        boolean z26;
        String str8;
        GandalfUIMultipleHP gandalfUIMultipleHP2;
        boolean z27;
        int i14;
        boolean z28;
        String str9;
        a70.d dVar4;
        boolean z29;
        boolean z31;
        String str10;
        User user2;
        boolean z32;
        String str11;
        a70.c cVar12;
        String str12 = (i12 & 1) != 0 ? homeUIState.imageBaseUrl : str;
        a70.c cVar13 = (i12 & 2) != 0 ? homeUIState.gandalfComponents : cVar;
        boolean z33 = (i12 & 4) != 0 ? homeUIState.isLoadingGandalfComponents : z11;
        String str13 = (i12 & 8) != 0 ? homeUIState.gandalfComponentsError : str2;
        GandalfUIMultipleHP gandalfUIMultipleHP3 = (i12 & 16) != 0 ? homeUIState.gandalfUIMultipleHP : gandalfUIMultipleHP;
        boolean z34 = (i12 & 32) != 0 ? homeUIState.useMultipleHP : z12;
        int i15 = (i12 & 64) != 0 ? homeUIState.selectedTabIndex : i11;
        boolean z35 = (i12 & 128) != 0 ? homeUIState.isLoading : z13;
        String str14 = (i12 & 256) != 0 ? homeUIState.selectedGandalfPageId : str3;
        a70.d dVar5 = (i12 & 512) != 0 ? homeUIState.insiderProducts : dVar;
        boolean z36 = (i12 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? homeUIState.insiderProductsLoaded : z14;
        boolean z37 = (i12 & 2048) != 0 ? homeUIState.success : z15;
        String str15 = (i12 & 4096) != 0 ? homeUIState.showError : str4;
        User user3 = (i12 & 8192) != 0 ? homeUIState.user : user;
        String str16 = str12;
        if ((i12 & 16384) != 0) {
            homeUIState.getClass();
            hVar2 = null;
        } else {
            hVar2 = hVar;
        }
        boolean z38 = (i12 & 32768) != 0 ? homeUIState.isLoadingNearestStore : z16;
        String str17 = (i12 & WXMediaMessage.THUMB_LENGTH_LIMIT) != 0 ? homeUIState.nearestStoreError : str5;
        boolean z39 = (i12 & WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT) != 0 ? homeUIState.wishlistResultSuccess : z17;
        Wishlist wishlist3 = (i12 & 262144) != 0 ? homeUIState.wishlist : wishlist;
        boolean z41 = (i12 & 524288) != 0 ? homeUIState.isUserLoggedIn : z18;
        List list3 = (i12 & 1048576) != 0 ? homeUIState.userSegments : list;
        Boolean bool3 = (i12 & 2097152) != 0 ? homeUIState.hasLoyaltyCard : bool;
        boolean z42 = (i12 & 4194304) != 0 ? homeUIState.isRefreshing : z19;
        a70.c cVar14 = (i12 & 8388608) != 0 ? homeUIState.addToCartIdsInProgress : cVar2;
        a70.c cVar15 = (i12 & 16777216) != 0 ? homeUIState.addToWishlistIdsInProgress : cVar3;
        LocationAvailability locationAvailability3 = (i12 & 33554432) != 0 ? homeUIState.locationAvailability : locationAvailability;
        a70.c cVar16 = (i12 & 67108864) != 0 ? homeUIState.productIdsWishlist : cVar4;
        a70.c cVar17 = (i12 & 134217728) != 0 ? homeUIState.lastOrder : cVar5;
        boolean z43 = (i12 & 268435456) != 0 ? homeUIState.isLoadingLastOrder : z21;
        String str18 = (i12 & 536870912) != 0 ? homeUIState.lastOrderError : str6;
        a70.c cVar18 = (i12 & WXVideoFileObject.FILE_SIZE_LIMIT) != 0 ? homeUIState.buyAgainProducts : cVar6;
        a70.d dVar6 = (i12 & Integer.MIN_VALUE) != 0 ? homeUIState.productCartQuantities : dVar2;
        GandalfDotVuCustomer gandalfDotVuCustomer3 = (i13 & 1) != 0 ? homeUIState.dotVutCustomerData : gandalfDotVuCustomer;
        if ((i13 & 2) != 0) {
            gandalfDotVuCustomer2 = gandalfDotVuCustomer3;
            lastOrderParams2 = homeUIState.lastOrderParams;
            wishlist2 = wishlist3;
            z23 = z41;
            list2 = list3;
            bool2 = bool3;
            z24 = z42;
            cVar7 = cVar14;
            cVar8 = cVar15;
            locationAvailability2 = locationAvailability3;
            cVar9 = cVar16;
            cVar10 = cVar17;
            z25 = z43;
            str7 = str18;
            cVar11 = cVar18;
            dVar3 = dVar6;
            hVar3 = hVar2;
            str8 = str13;
            gandalfUIMultipleHP2 = gandalfUIMultipleHP3;
            z27 = z34;
            i14 = i15;
            z28 = z35;
            str9 = str14;
            dVar4 = dVar5;
            z29 = z36;
            z31 = z37;
            str10 = str15;
            user2 = user3;
            z32 = z38;
            str11 = str17;
            z22 = z39;
            cVar12 = cVar13;
            z26 = z33;
        } else {
            lastOrderParams2 = lastOrderParams;
            gandalfDotVuCustomer2 = gandalfDotVuCustomer3;
            z22 = z39;
            wishlist2 = wishlist3;
            z23 = z41;
            list2 = list3;
            bool2 = bool3;
            z24 = z42;
            cVar7 = cVar14;
            cVar8 = cVar15;
            locationAvailability2 = locationAvailability3;
            cVar9 = cVar16;
            cVar10 = cVar17;
            z25 = z43;
            str7 = str18;
            cVar11 = cVar18;
            dVar3 = dVar6;
            hVar3 = hVar2;
            z26 = z33;
            str8 = str13;
            gandalfUIMultipleHP2 = gandalfUIMultipleHP3;
            z27 = z34;
            i14 = i15;
            z28 = z35;
            str9 = str14;
            dVar4 = dVar5;
            z29 = z36;
            z31 = z37;
            str10 = str15;
            user2 = user3;
            z32 = z38;
            str11 = str17;
            cVar12 = cVar13;
        }
        return homeUIState.a(str16, cVar12, z26, str8, gandalfUIMultipleHP2, z27, i14, z28, str9, dVar4, z29, z31, str10, user2, hVar3, z32, str11, z22, wishlist2, z23, list2, bool2, z24, cVar7, cVar8, locationAvailability2, cVar9, cVar10, z25, str7, cVar11, dVar3, gandalfDotVuCustomer2, lastOrderParams2);
    }

    public final HomeUIState a(String imageBaseUrl, a70.c<? extends pz.a> gandalfComponents, boolean isLoadingGandalfComponents, String gandalfComponentsError, GandalfUIMultipleHP gandalfUIMultipleHP, boolean useMultipleHP, int selectedTabIndex, boolean isLoading, String selectedGandalfPageId, a70.d<String, ? extends a70.c<sz.j>> insiderProducts, boolean insiderProductsLoaded, boolean success, String showError, User user, tz.h nearestStore, boolean isLoadingNearestStore, String nearestStoreError, boolean wishlistResultSuccess, Wishlist wishlist, boolean isUserLoggedIn, List<String> userSegments, Boolean hasLoyaltyCard, boolean isRefreshing, a70.c<String> addToCartIdsInProgress, a70.c<String> addToWishlistIdsInProgress, LocationAvailability locationAvailability, a70.c<String> productIdsWishlist, a70.c<tz.c> lastOrder, boolean isLoadingLastOrder, String lastOrderError, a70.c<sz.j> buyAgainProducts, a70.d<String, Integer> productCartQuantities, GandalfDotVuCustomer dotVutCustomerData, LastOrderParams lastOrderParams) {
        kotlin.jvm.internal.s.i(imageBaseUrl, "imageBaseUrl");
        kotlin.jvm.internal.s.i(gandalfComponents, "gandalfComponents");
        kotlin.jvm.internal.s.i(insiderProducts, "insiderProducts");
        kotlin.jvm.internal.s.i(userSegments, "userSegments");
        kotlin.jvm.internal.s.i(addToCartIdsInProgress, "addToCartIdsInProgress");
        kotlin.jvm.internal.s.i(addToWishlistIdsInProgress, "addToWishlistIdsInProgress");
        kotlin.jvm.internal.s.i(locationAvailability, "locationAvailability");
        kotlin.jvm.internal.s.i(productIdsWishlist, "productIdsWishlist");
        kotlin.jvm.internal.s.i(lastOrder, "lastOrder");
        kotlin.jvm.internal.s.i(buyAgainProducts, "buyAgainProducts");
        kotlin.jvm.internal.s.i(productCartQuantities, "productCartQuantities");
        kotlin.jvm.internal.s.i(dotVutCustomerData, "dotVutCustomerData");
        kotlin.jvm.internal.s.i(lastOrderParams, "lastOrderParams");
        return new HomeUIState(imageBaseUrl, gandalfComponents, isLoadingGandalfComponents, gandalfComponentsError, gandalfUIMultipleHP, useMultipleHP, selectedTabIndex, isLoading, selectedGandalfPageId, insiderProducts, insiderProductsLoaded, success, showError, user, nearestStore, isLoadingNearestStore, nearestStoreError, wishlistResultSuccess, wishlist, isUserLoggedIn, userSegments, hasLoyaltyCard, isRefreshing, addToCartIdsInProgress, addToWishlistIdsInProgress, locationAvailability, productIdsWishlist, lastOrder, isLoadingLastOrder, lastOrderError, buyAgainProducts, productCartQuantities, dotVutCustomerData, lastOrderParams);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final GandalfUIMultipleHP getGandalfUIMultipleHP() {
        return this.gandalfUIMultipleHP;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getSelectedGandalfPageId() {
        return this.selectedGandalfPageId;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final int getSelectedTabIndex() {
        return this.selectedTabIndex;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HomeUIState)) {
            return false;
        }
        HomeUIState homeUIState = (HomeUIState) other;
        return kotlin.jvm.internal.s.e(this.imageBaseUrl, homeUIState.imageBaseUrl) && kotlin.jvm.internal.s.e(this.gandalfComponents, homeUIState.gandalfComponents) && this.isLoadingGandalfComponents == homeUIState.isLoadingGandalfComponents && kotlin.jvm.internal.s.e(this.gandalfComponentsError, homeUIState.gandalfComponentsError) && kotlin.jvm.internal.s.e(this.gandalfUIMultipleHP, homeUIState.gandalfUIMultipleHP) && this.useMultipleHP == homeUIState.useMultipleHP && this.selectedTabIndex == homeUIState.selectedTabIndex && this.isLoading == homeUIState.isLoading && kotlin.jvm.internal.s.e(this.selectedGandalfPageId, homeUIState.selectedGandalfPageId) && kotlin.jvm.internal.s.e(this.insiderProducts, homeUIState.insiderProducts) && this.insiderProductsLoaded == homeUIState.insiderProductsLoaded && this.success == homeUIState.success && kotlin.jvm.internal.s.e(this.showError, homeUIState.showError) && kotlin.jvm.internal.s.e(this.user, homeUIState.user) && kotlin.jvm.internal.s.e(null, null) && this.isLoadingNearestStore == homeUIState.isLoadingNearestStore && kotlin.jvm.internal.s.e(this.nearestStoreError, homeUIState.nearestStoreError) && this.wishlistResultSuccess == homeUIState.wishlistResultSuccess && kotlin.jvm.internal.s.e(this.wishlist, homeUIState.wishlist) && this.isUserLoggedIn == homeUIState.isUserLoggedIn && kotlin.jvm.internal.s.e(this.userSegments, homeUIState.userSegments) && kotlin.jvm.internal.s.e(this.hasLoyaltyCard, homeUIState.hasLoyaltyCard) && this.isRefreshing == homeUIState.isRefreshing && kotlin.jvm.internal.s.e(this.addToCartIdsInProgress, homeUIState.addToCartIdsInProgress) && kotlin.jvm.internal.s.e(this.addToWishlistIdsInProgress, homeUIState.addToWishlistIdsInProgress) && kotlin.jvm.internal.s.e(this.locationAvailability, homeUIState.locationAvailability) && kotlin.jvm.internal.s.e(this.productIdsWishlist, homeUIState.productIdsWishlist) && kotlin.jvm.internal.s.e(this.lastOrder, homeUIState.lastOrder) && this.isLoadingLastOrder == homeUIState.isLoadingLastOrder && kotlin.jvm.internal.s.e(this.lastOrderError, homeUIState.lastOrderError) && kotlin.jvm.internal.s.e(this.buyAgainProducts, homeUIState.buyAgainProducts) && kotlin.jvm.internal.s.e(this.productCartQuantities, homeUIState.productCartQuantities) && kotlin.jvm.internal.s.e(this.dotVutCustomerData, homeUIState.dotVutCustomerData) && kotlin.jvm.internal.s.e(this.lastOrderParams, homeUIState.lastOrderParams);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final boolean getUseMultipleHP() {
        return this.useMultipleHP;
    }

    public final List<String> g() {
        return this.userSegments;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final boolean getIsRefreshing() {
        return this.isRefreshing;
    }

    public int hashCode() {
        int iHashCode = ((((this.imageBaseUrl.hashCode() * 31) + this.gandalfComponents.hashCode()) * 31) + Boolean.hashCode(this.isLoadingGandalfComponents)) * 31;
        String str = this.gandalfComponentsError;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        GandalfUIMultipleHP gandalfUIMultipleHP = this.gandalfUIMultipleHP;
        int iHashCode3 = (((((((iHashCode2 + (gandalfUIMultipleHP == null ? 0 : gandalfUIMultipleHP.hashCode())) * 31) + Boolean.hashCode(this.useMultipleHP)) * 31) + Integer.hashCode(this.selectedTabIndex)) * 31) + Boolean.hashCode(this.isLoading)) * 31;
        String str2 = this.selectedGandalfPageId;
        int iHashCode4 = (((((((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.insiderProducts.hashCode()) * 31) + Boolean.hashCode(this.insiderProductsLoaded)) * 31) + Boolean.hashCode(this.success)) * 31;
        String str3 = this.showError;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        User user = this.user;
        int iHashCode6 = (((iHashCode5 + (user == null ? 0 : user.hashCode())) * 961) + Boolean.hashCode(this.isLoadingNearestStore)) * 31;
        String str4 = this.nearestStoreError;
        int iHashCode7 = (((iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31) + Boolean.hashCode(this.wishlistResultSuccess)) * 31;
        Wishlist wishlist = this.wishlist;
        int iHashCode8 = (((((iHashCode7 + (wishlist == null ? 0 : wishlist.hashCode())) * 31) + Boolean.hashCode(this.isUserLoggedIn)) * 31) + this.userSegments.hashCode()) * 31;
        Boolean bool = this.hasLoyaltyCard;
        int iHashCode9 = (((((((((((((((iHashCode8 + (bool == null ? 0 : bool.hashCode())) * 31) + Boolean.hashCode(this.isRefreshing)) * 31) + this.addToCartIdsInProgress.hashCode()) * 31) + this.addToWishlistIdsInProgress.hashCode()) * 31) + this.locationAvailability.hashCode()) * 31) + this.productIdsWishlist.hashCode()) * 31) + this.lastOrder.hashCode()) * 31) + Boolean.hashCode(this.isLoadingLastOrder)) * 31;
        String str5 = this.lastOrderError;
        return ((((((((iHashCode9 + (str5 != null ? str5.hashCode() : 0)) * 31) + this.buyAgainProducts.hashCode()) * 31) + this.productCartQuantities.hashCode()) * 31) + this.dotVutCustomerData.hashCode()) * 31) + this.lastOrderParams.hashCode();
    }

    public String toString() {
        return "HomeUIState(imageBaseUrl=" + this.imageBaseUrl + ", gandalfComponents=" + this.gandalfComponents + ", isLoadingGandalfComponents=" + this.isLoadingGandalfComponents + ", gandalfComponentsError=" + this.gandalfComponentsError + ", gandalfUIMultipleHP=" + this.gandalfUIMultipleHP + ", useMultipleHP=" + this.useMultipleHP + ", selectedTabIndex=" + this.selectedTabIndex + ", isLoading=" + this.isLoading + ", selectedGandalfPageId=" + this.selectedGandalfPageId + ", insiderProducts=" + this.insiderProducts + ", insiderProductsLoaded=" + this.insiderProductsLoaded + ", success=" + this.success + ", showError=" + this.showError + ", user=" + this.user + ", nearestStore=" + ((Object) null) + ", isLoadingNearestStore=" + this.isLoadingNearestStore + ", nearestStoreError=" + this.nearestStoreError + ", wishlistResultSuccess=" + this.wishlistResultSuccess + ", wishlist=" + this.wishlist + ", isUserLoggedIn=" + this.isUserLoggedIn + ", userSegments=" + this.userSegments + ", hasLoyaltyCard=" + this.hasLoyaltyCard + ", isRefreshing=" + this.isRefreshing + ", addToCartIdsInProgress=" + this.addToCartIdsInProgress + ", addToWishlistIdsInProgress=" + this.addToWishlistIdsInProgress + ", locationAvailability=" + this.locationAvailability + ", productIdsWishlist=" + this.productIdsWishlist + ", lastOrder=" + this.lastOrder + ", isLoadingLastOrder=" + this.isLoadingLastOrder + ", lastOrderError=" + this.lastOrderError + ", buyAgainProducts=" + this.buyAgainProducts + ", productCartQuantities=" + this.productCartQuantities + ", dotVutCustomerData=" + this.dotVutCustomerData + ", lastOrderParams=" + this.lastOrderParams + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public HomeUIState(String imageBaseUrl, a70.c<? extends pz.a> gandalfComponents, boolean z11, String str, GandalfUIMultipleHP gandalfUIMultipleHP, boolean z12, int i11, boolean z13, String str2, a70.d<String, ? extends a70.c<sz.j>> insiderProducts, boolean z14, boolean z15, String str3, User user, tz.h hVar, boolean z16, String str4, boolean z17, Wishlist wishlist, boolean z18, List<String> userSegments, Boolean bool, boolean z19, a70.c<String> addToCartIdsInProgress, a70.c<String> addToWishlistIdsInProgress, LocationAvailability locationAvailability, a70.c<String> productIdsWishlist, a70.c<tz.c> lastOrder, boolean z21, String str5, a70.c<sz.j> buyAgainProducts, a70.d<String, Integer> productCartQuantities, GandalfDotVuCustomer dotVutCustomerData, LastOrderParams lastOrderParams) {
        kotlin.jvm.internal.s.i(imageBaseUrl, "imageBaseUrl");
        kotlin.jvm.internal.s.i(gandalfComponents, "gandalfComponents");
        kotlin.jvm.internal.s.i(insiderProducts, "insiderProducts");
        kotlin.jvm.internal.s.i(userSegments, "userSegments");
        kotlin.jvm.internal.s.i(addToCartIdsInProgress, "addToCartIdsInProgress");
        kotlin.jvm.internal.s.i(addToWishlistIdsInProgress, "addToWishlistIdsInProgress");
        kotlin.jvm.internal.s.i(locationAvailability, "locationAvailability");
        kotlin.jvm.internal.s.i(productIdsWishlist, "productIdsWishlist");
        kotlin.jvm.internal.s.i(lastOrder, "lastOrder");
        kotlin.jvm.internal.s.i(buyAgainProducts, "buyAgainProducts");
        kotlin.jvm.internal.s.i(productCartQuantities, "productCartQuantities");
        kotlin.jvm.internal.s.i(dotVutCustomerData, "dotVutCustomerData");
        kotlin.jvm.internal.s.i(lastOrderParams, "lastOrderParams");
        this.imageBaseUrl = imageBaseUrl;
        this.gandalfComponents = gandalfComponents;
        this.isLoadingGandalfComponents = z11;
        this.gandalfComponentsError = str;
        this.gandalfUIMultipleHP = gandalfUIMultipleHP;
        this.useMultipleHP = z12;
        this.selectedTabIndex = i11;
        this.isLoading = z13;
        this.selectedGandalfPageId = str2;
        this.insiderProducts = insiderProducts;
        this.insiderProductsLoaded = z14;
        this.success = z15;
        this.showError = str3;
        this.user = user;
        this.isLoadingNearestStore = z16;
        this.nearestStoreError = str4;
        this.wishlistResultSuccess = z17;
        this.wishlist = wishlist;
        this.isUserLoggedIn = z18;
        this.userSegments = userSegments;
        this.hasLoyaltyCard = bool;
        this.isRefreshing = z19;
        this.addToCartIdsInProgress = addToCartIdsInProgress;
        this.addToWishlistIdsInProgress = addToWishlistIdsInProgress;
        this.locationAvailability = locationAvailability;
        this.productIdsWishlist = productIdsWishlist;
        this.lastOrder = lastOrder;
        this.isLoadingLastOrder = z21;
        this.lastOrderError = str5;
        this.buyAgainProducts = buyAgainProducts;
        this.productCartQuantities = productCartQuantities;
        this.dotVutCustomerData = dotVutCustomerData;
        this.lastOrderParams = lastOrderParams;
    }

    public /* synthetic */ HomeUIState(String str, a70.c cVar, boolean z11, String str2, GandalfUIMultipleHP gandalfUIMultipleHP, boolean z12, int i11, boolean z13, String str3, a70.d dVar, boolean z14, boolean z15, String str4, User user, tz.h hVar, boolean z16, String str5, boolean z17, Wishlist wishlist, boolean z18, List list, Boolean bool, boolean z19, a70.c cVar2, a70.c cVar3, LocationAvailability locationAvailability, a70.c cVar4, a70.c cVar5, boolean z21, String str6, a70.c cVar6, a70.d dVar2, GandalfDotVuCustomer gandalfDotVuCustomer, LastOrderParams lastOrderParams, int i12, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        String str7;
        a70.c cVar7;
        boolean z22;
        String str8;
        boolean z23;
        LocationAvailability locationAvailability2;
        String str9 = (i12 & 1) != 0 ? "" : str;
        a70.c cVarA = (i12 & 2) != 0 ? a70.a.a() : cVar;
        boolean z24 = (i12 & 4) != 0 ? false : z11;
        String str10 = (i12 & 8) != 0 ? null : str2;
        GandalfUIMultipleHP gandalfUIMultipleHP2 = (i12 & 16) != 0 ? null : gandalfUIMultipleHP;
        boolean z25 = (i12 & 32) != 0 ? false : z12;
        int i14 = (i12 & 64) != 0 ? 0 : i11;
        boolean z26 = (i12 & 128) != 0 ? false : z13;
        String str11 = (i12 & 256) != 0 ? null : str3;
        a70.d dVarB = (i12 & 512) != 0 ? a70.a.b() : dVar;
        boolean z27 = (i12 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? false : z14;
        boolean z28 = (i12 & 2048) != 0 ? false : z15;
        String str12 = (i12 & 4096) != 0 ? null : str4;
        User user2 = (i12 & 8192) != 0 ? null : user;
        tz.h hVar2 = (i12 & 16384) != 0 ? null : hVar;
        boolean z29 = (i12 & 32768) != 0 ? false : z16;
        String str13 = (i12 & WXMediaMessage.THUMB_LENGTH_LIMIT) != 0 ? null : str5;
        boolean z31 = (i12 & WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT) != 0 ? false : z17;
        Wishlist wishlist2 = (i12 & 262144) != 0 ? null : wishlist;
        boolean z32 = (i12 & 524288) != 0 ? false : z18;
        List listN = (i12 & 1048576) != 0 ? kotlin.collections.u.n() : list;
        Boolean bool2 = (i12 & 2097152) != 0 ? null : bool;
        boolean z33 = (i12 & 4194304) != 0 ? false : z19;
        a70.c cVarA2 = (i12 & 8388608) != 0 ? a70.a.a() : cVar2;
        a70.c cVarA3 = (i12 & 16777216) != 0 ? a70.a.a() : cVar3;
        if ((i12 & 33554432) != 0) {
            str7 = str9;
            cVar7 = cVarA;
            z22 = z24;
            str8 = null;
            z23 = false;
            locationAvailability2 = new LocationAvailability(false, null, 3, null);
        } else {
            str7 = str9;
            cVar7 = cVarA;
            z22 = z24;
            str8 = null;
            z23 = false;
            locationAvailability2 = locationAvailability;
        }
        this(str7, cVar7, z22, str10, gandalfUIMultipleHP2, z25, i14, z26, str11, dVarB, z27, z28, str12, user2, hVar2, z29, str13, z31, wishlist2, z32, listN, bool2, z33, cVarA2, cVarA3, locationAvailability2, (i12 & 67108864) != 0 ? a70.a.a() : cVar4, (i12 & 134217728) != 0 ? a70.a.a() : cVar5, (i12 & 268435456) == 0 ? z21 : z23, (i12 & 536870912) == 0 ? str6 : str8, (i12 & WXVideoFileObject.FILE_SIZE_LIMIT) != 0 ? a70.a.a() : cVar6, (i12 & Integer.MIN_VALUE) != 0 ? a70.a.b() : dVar2, (i13 & 1) != 0 ? GandalfDotVuCustomer.INSTANCE.a() : gandalfDotVuCustomer, (i13 & 2) != 0 ? new LastOrderParams(false, 0L, null, null, null, 31, null) : lastOrderParams);
    }
}
