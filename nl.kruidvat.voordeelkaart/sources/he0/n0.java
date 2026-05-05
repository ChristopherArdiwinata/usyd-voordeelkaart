package he0;

import android.content.Context;
import androidx.view.C1408o;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.product.Product;
import com.ovolab.asw.consumer2.network.model.user.User;
import com.ovolab.asw.consumer2.network.model.wishlist.WishListEntry;
import com.ovolab.asw.consumer2.network.model.wishlist.Wishlist;
import fa0.UIError;
import ie0.ProductUiState;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import na0.WishlistState;
import na0.h;
import nl.kruidvat.customer.app.core.KVApp;

/* JADX INFO: compiled from: WishlistUseCase.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010%\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R \u0010+\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0'0&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u001d\u0010/\u001a\b\u0012\u0004\u0012\u00020,0&8\u0006¢\u0006\f\n\u0004\b-\u0010*\u001a\u0004\b\u0016\u0010.¨\u00060"}, d2 = {"Lhe0/n0;", "", "Landroid/content/Context;", "context", "Lf70/o0;", "coroutineScope", "Lna0/f;", "cartRepository", "Lna0/l0;", "wishlistRepository", "Lna0/r;", "marketplaceRepository", "Lna0/u;", "notifyProductsRepository", "Lna0/k;", "configurationsRepository", "Lnl/kruidvat/customer/app/core/c;", "urlManager", "<init>", "(Landroid/content/Context;Lf70/o0;Lna0/f;Lna0/l0;Lna0/r;Lna0/u;Lna0/k;Lnl/kruidvat/customer/app/core/c;)V", "a", "Lf70/o0;", "b", "Lna0/f;", "c", "Lna0/l0;", "d", "Lna0/r;", "e", "Lna0/u;", "f", "Lna0/k;", "g", "Lnl/kruidvat/customer/app/core/c;", "Lie0/i0;", "h", "Lie0/i0;", "productUseCase", "Li70/g;", "", "Lie0/e0;", "i", "Li70/g;", "productsUiState", "Lhe0/c;", "j", "()Li70/g;", "wishlistUiState", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final f70.o0 coroutineScope;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final na0.f cartRepository;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final na0.l0 wishlistRepository;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final na0.r marketplaceRepository;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final na0.u notifyProductsRepository;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final na0.k configurationsRepository;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final nl.kruidvat.customer.app.core.c urlManager;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final ie0.i0 productUseCase;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final i70.g<List<ProductUiState>> productsUiState;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final i70.g<WishListUiState> wishlistUiState;

    /* JADX INFO: compiled from: Merge.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.wishlist.WishlistUseCase$special$$inlined$flatMapLatest$1", f = "WishlistUseCase.kt", l = {189}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0003\u001a\u00028\u0001H\n"}, d2 = {"R", "T", "Li70/h;", "it", "Ll30/j0;", "<anonymous>"}, k = 3, mv = {2, 2, 0})
    public static final class a extends kotlin.coroutines.jvm.internal.m implements z30.q<i70.h<? super List<? extends ProductUiState>>, WishlistState, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f35053a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f35054b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f35055c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ n0 f35056d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Continuation continuation, n0 n0Var) {
            super(3, continuation);
            this.f35056d = n0Var;
        }

        @Override // z30.q
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(i70.h<? super List<? extends ProductUiState>> hVar, WishlistState wishlistState, Continuation<? super l30.j0> continuation) {
            a aVar = new a(continuation, this.f35056d);
            aVar.f35054b = hVar;
            aVar.f35055c = wishlistState;
            return aVar.invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            List<Product> listN;
            List<WishListEntry> entries;
            Object objF = q30.b.f();
            int i11 = this.f35053a;
            if (i11 == 0) {
                l30.v.b(obj);
                i70.h hVar = (i70.h) this.f35054b;
                Object obj2 = this.f35055c;
                ie0.i0 i0Var = this.f35056d.productUseCase;
                Wishlist wishlist = ((WishlistState) obj2).getWishlist();
                if (wishlist == null || (entries = wishlist.getEntries()) == null) {
                    listN = null;
                } else {
                    listN = new ArrayList<>();
                    Iterator<T> it = entries.iterator();
                    while (it.hasNext()) {
                        Product product = ((WishListEntry) it.next()).getProduct();
                        if (product != null) {
                            listN.add(product);
                        }
                    }
                }
                if (listN == null) {
                    listN = kotlin.collections.u.n();
                }
                i70.g<List<ProductUiState>> gVarE = i0Var.e(listN, false, true);
                this.f35054b = kotlin.coroutines.jvm.internal.l.a(hVar);
                this.f35055c = kotlin.coroutines.jvm.internal.l.a(obj2);
                this.f35053a = 1;
                if (i70.i.w(hVar, gVarE, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: WishlistUseCase.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.wishlist.WishlistUseCase$wishlistUiState$1", f = "WishlistUseCase.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\n\u001a\u00020\t2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\n¢\u0006\u0004\b\n\u0010\u000b"}, d2 = {"", "Lie0/e0;", "productsUiState", "Lna0/n0;", "wishlistState", "Lna0/h;", "cartState", "Lcom/ovolab/asw/consumer2/network/model/user/User;", "userState", "Lhe0/c;", "<anonymous>", "(Ljava/util/List;Lna0/n0;Lna0/h;Lcom/ovolab/asw/consumer2/network/model/user/User;)Lhe0/c;"}, k = 3, mv = {2, 2, 0})
    static final class b extends kotlin.coroutines.jvm.internal.m implements z30.s<List<? extends ProductUiState>, WishlistState, na0.h, User, Continuation<? super WishListUiState>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f35057a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f35058b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f35059c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f35060d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        /* synthetic */ Object f35061e;

        b(Continuation<? super b> continuation) {
            super(5, continuation);
        }

        @Override // z30.s
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object y(List<ProductUiState> list, WishlistState wishlistState, na0.h hVar, User user, Continuation<? super WishListUiState> continuation) {
            b bVar = new b(continuation);
            bVar.f35058b = list;
            bVar.f35059c = wishlistState;
            bVar.f35060d = hVar;
            bVar.f35061e = user;
            return bVar.invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            List listN;
            String str;
            UIError error;
            fa0.a cause;
            List<WishListEntry> entries;
            Object next;
            String code;
            List list = (List) this.f35058b;
            WishlistState wishlistState = (WishlistState) this.f35059c;
            na0.h hVar = (na0.h) this.f35060d;
            User user = (User) this.f35061e;
            q30.b.f();
            if (this.f35057a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            boolean z11 = user != null;
            boolean z12 = wishlistState.getIsInProgress() || (hVar instanceof h.InProgress);
            Wishlist wishlist = wishlistState.getWishlist();
            String localizedMessage = null;
            if (wishlist == null || (entries = wishlist.getEntries()) == null) {
                listN = null;
            } else {
                listN = new ArrayList();
                for (WishListEntry wishListEntry : entries) {
                    Iterator it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                        ProductUiState productUiState = (ProductUiState) next;
                        Product product = wishListEntry.getProduct();
                        if ((product == null || (code = product.getCode()) == null) ? false : kotlin.jvm.internal.s.e(productUiState.getProduct().getCode(), code)) {
                            break;
                        }
                    }
                    ProductUiState productUiState2 = (ProductUiState) next;
                    WishlistUiItem wishlistUiItem = productUiState2 == null ? null : new WishlistUiItem(wishListEntry, productUiState2);
                    if (wishlistUiItem != null) {
                        listN.add(wishlistUiItem);
                    }
                }
            }
            if (listN == null) {
                listN = kotlin.collections.u.n();
            }
            List list2 = listN;
            String errorMessage = wishlistState.getErrorMessage();
            if (errorMessage == null) {
                h.Error error2 = hVar instanceof h.Error ? (h.Error) hVar : null;
                if (error2 != null && (error = error2.getError()) != null && (cause = error.getCause()) != null) {
                    localizedMessage = cause.getLocalizedMessage();
                }
                str = localizedMessage;
            } else {
                str = errorMessage;
            }
            return new WishListUiState(list2, z11, z12, str, 0, 0, 48, null);
        }
    }

    public n0(Context context, f70.o0 coroutineScope, na0.f cartRepository, na0.l0 wishlistRepository, na0.r marketplaceRepository, na0.u notifyProductsRepository, na0.k configurationsRepository, nl.kruidvat.customer.app.core.c urlManager) {
        kotlin.jvm.internal.s.i(context, "context");
        kotlin.jvm.internal.s.i(coroutineScope, "coroutineScope");
        kotlin.jvm.internal.s.i(cartRepository, "cartRepository");
        kotlin.jvm.internal.s.i(wishlistRepository, "wishlistRepository");
        kotlin.jvm.internal.s.i(marketplaceRepository, "marketplaceRepository");
        kotlin.jvm.internal.s.i(notifyProductsRepository, "notifyProductsRepository");
        kotlin.jvm.internal.s.i(configurationsRepository, "configurationsRepository");
        kotlin.jvm.internal.s.i(urlManager, "urlManager");
        this.coroutineScope = coroutineScope;
        this.cartRepository = cartRepository;
        this.wishlistRepository = wishlistRepository;
        this.marketplaceRepository = marketplaceRepository;
        this.notifyProductsRepository = notifyProductsRepository;
        this.configurationsRepository = configurationsRepository;
        this.urlManager = urlManager;
        this.productUseCase = new ie0.i0(context, coroutineScope, cartRepository, wishlistRepository, marketplaceRepository, notifyProductsRepository, configurationsRepository, urlManager, null, 256, null);
        i70.g<List<ProductUiState>> gVarY = i70.i.Y(wishlistRepository.l(), new a(null, this));
        this.productsUiState = gVarY;
        this.wishlistUiState = i70.i.l(gVarY, wishlistRepository.l(), cartRepository.M(), C1408o.a(KVApp.INSTANCE.get().getUser()), new b(null));
    }

    public final i70.g<WishListUiState> b() {
        return this.wishlistUiState;
    }
}
