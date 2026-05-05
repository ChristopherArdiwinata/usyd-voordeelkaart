package he0;

import android.app.Application;
import androidx.view.e1;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.order.OrderEntries;
import com.ovolab.asw.consumer2.network.model.order.OrderEntry;
import com.ovolab.asw.consumer2.network.model.product.Product;
import com.ovolab.asw.consumer2.network.model.wishlist.WishListEntry;
import com.ovolab.asw.consumer2.network.model.wishlist.Wishlist;
import com.ovolab.asw.consumer2.network.network.ResponseApi;
import da0.CartUpdate;
import g80.c;
import i70.p0;
import i70.r0;
import ib0.KVOnlineOrderEntryUiModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import na0.f;
import v80.h;

/* JADX INFO: compiled from: WishlistViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u001d\u0010\u001f\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 J\r\u0010!\u001a\u00020\u0014¢\u0006\u0004\b!\u0010\u0016J\r\u0010\"\u001a\u00020\u0014¢\u0006\u0004\b\"\u0010\u0016J\u0015\u0010%\u001a\u00020\u00142\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b%\u0010&J\r\u0010'\u001a\u00020\u0014¢\u0006\u0004\b'\u0010\u0016J\u0015\u0010(\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b(\u0010)R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u0010;\u001a\u0002088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u001d\u0010B\u001a\b\u0012\u0004\u0012\u00020=0<8\u0006¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010AR\u001a\u0010G\u001a\b\u0012\u0004\u0012\u00020D0C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u001d\u0010M\u001a\b\u0012\u0004\u0012\u00020D0H8\u0006¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bK\u0010L¨\u0006N"}, d2 = {"Lhe0/o0;", "Lpa0/c;", "Landroid/app/Application;", "app", "Lna0/l0;", "wishlistRepo", "Lna0/f;", "cartRepo", "Lqb0/b;", "cartPres", "Lna0/u;", "notifyProductsRepository", "Lna0/r;", "marketplaceRepository", "Lna0/k;", "configurationsRepository", "Lnl/kruidvat/customer/app/core/c;", "urlManager", "<init>", "(Landroid/app/Application;Lna0/l0;Lna0/f;Lqb0/b;Lna0/u;Lna0/r;Lna0/k;Lnl/kruidvat/customer/app/core/c;)V", "Ll30/j0;", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "()V", "Lda0/f;", "cartUpdate", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21752m, "(Lda0/f;)V", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "product", "", "index", "O", "(Lcom/ovolab/asw/consumer2/network/model/product/Product;I)V", "I", "J", "Lib0/j;", "item", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21760u, "(Lib0/j;)V", "N", "G", "(Lcom/ovolab/asw/consumer2/network/model/product/Product;)V", "g", "Lna0/l0;", "h", "Lna0/f;", "i", "Lqb0/b;", "j", "Lna0/u;", "k", "Lna0/r;", "l", "Lna0/k;", "m", "Lnl/kruidvat/customer/app/core/c;", "Lhe0/n0;", "n", "Lhe0/n0;", "wishlistUseCase", "Li70/g;", "Lhe0/c;", "o", "Li70/g;", "K", "()Li70/g;", "uiState", "Li70/b0;", "", "p", "Li70/b0;", "_isWishlistInCart", "Li70/p0;", "q", "Li70/p0;", "M", "()Li70/p0;", "isWishliatInCart", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class o0 extends pa0.c {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final na0.l0 wishlistRepo;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final na0.f cartRepo;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final qb0.b cartPres;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final na0.u notifyProductsRepository;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final na0.r marketplaceRepository;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final na0.k configurationsRepository;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final nl.kruidvat.customer.app.core.c urlManager;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final n0 wishlistUseCase;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final i70.g<WishListUiState> uiState;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final i70.b0<Boolean> _isWishlistInCart;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final p0<Boolean> isWishliatInCart;

    /* JADX INFO: compiled from: WishlistViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.wishlist.WishlistViewModel$addWishlistToCart$1", f = "WishlistViewModel.kt", l = {R.styleable.AppCompatTheme_dialogCornerRadius}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f35075a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f35076b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f35077c;

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return o0.this.new a(continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Wishlist wishlist;
            ArrayList arrayList;
            Object objS;
            int i11;
            List<WishListEntry> entries;
            List<WishListEntry> entries2;
            Object objF = q30.b.f();
            int i12 = this.f35077c;
            if (i12 == 0) {
                l30.v.b(obj);
                wishlist = o0.this.wishlistRepo.l().getValue().getWishlist();
                na0.f fVar = o0.this.cartRepo;
                if (wishlist == null || (entries = wishlist.getEntries()) == null) {
                    arrayList = null;
                } else {
                    arrayList = new ArrayList(kotlin.collections.u.y(entries, 10));
                    Iterator<T> it = entries.iterator();
                    while (it.hasNext()) {
                        Product product = ((WishListEntry) it.next()).getProduct();
                        arrayList.add(new OrderEntry(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, new Product(null, null, null, null, null, null, null, null, null, null, null, null, product != null ? product.getCode() : null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -4097, -1, -1, -1, -1, 15, null), null, kotlin.coroutines.jvm.internal.b.d(1), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -5242881, 4095, null));
                    }
                }
                OrderEntries orderEntries = new OrderEntries(arrayList);
                this.f35075a = wishlist;
                this.f35076b = 1;
                this.f35077c = 1;
                objS = fVar.s(orderEntries, this);
                if (objS == objF) {
                    return objF;
                }
                i11 = 1;
            } else {
                if (i12 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i11 = this.f35076b;
                wishlist = (Wishlist) this.f35075a;
                l30.v.b(obj);
                objS = obj;
            }
            ResponseApi responseApi = (ResponseApi) objS;
            o0.this._isWishlistInCart.setValue(kotlin.coroutines.jvm.internal.b.a(responseApi != null && responseApi.isSuccessful()));
            if (responseApi.isSuccessful()) {
                na0.f.X(o0.this.cartRepo, false, 1, null);
                o0.this.wishlistRepo.t();
                if (wishlist != null && (entries2 = wishlist.getEntries()) != null) {
                    ArrayList arrayList2 = new ArrayList();
                    Iterator<T> it2 = entries2.iterator();
                    while (it2.hasNext()) {
                        Product product2 = ((WishListEntry) it2.next()).getProduct();
                        if (product2 != null) {
                            arrayList2.add(product2);
                        }
                    }
                    e90.a aVar = e90.a.f25306a;
                    ArrayList arrayList3 = new ArrayList(kotlin.collections.u.y(arrayList2, 10));
                    Iterator it3 = arrayList2.iterator();
                    while (it3.hasNext()) {
                        arrayList3.add(new h.Item((Product) it3.next(), i11));
                    }
                    aVar.a(new v80.h(arrayList3, c.l.f31506b, jd0.g.SINGLE, null, 8, null));
                    l30.j0 j0Var = l30.j0.f45804a;
                }
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: WishlistViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.wishlist.WishlistViewModel$clearWishlist$1", f = "WishlistViewModel.kt", l = {R.styleable.AppCompatTheme_tooltipFrameBackground}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class b extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f35079a;

        b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return o0.this.new b(continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f35079a;
            if (i11 == 0) {
                l30.v.b(obj);
                na0.l0 l0Var = o0.this.wishlistRepo;
                this.f35079a = 1;
                if (l0Var.p(this) == objF) {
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

    /* JADX INFO: compiled from: WishlistViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.wishlist.WishlistViewModel$handleEntryWishListSelection$1", f = "WishlistViewModel.kt", l = {152}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class c extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f35081a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ KVOnlineOrderEntryUiModel f35083c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(KVOnlineOrderEntryUiModel kVOnlineOrderEntryUiModel, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f35083c = kVOnlineOrderEntryUiModel;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return o0.this.new c(this.f35083c, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((c) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f35081a;
            if (i11 == 0) {
                l30.v.b(obj);
                na0.l0 l0Var = o0.this.wishlistRepo;
                OrderEntry entry = this.f35083c.getEntry();
                Product product = entry != null ? entry.getProduct() : null;
                this.f35081a = 1;
                if (l0Var.u(product, null, null, false, null, this) == objF) {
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

    /* JADX INFO: compiled from: WishlistViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.wishlist.WishlistViewModel$removeWishlistEntry$1", f = "WishlistViewModel.kt", l = {109}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class d extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f35084a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Product f35086c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f35087d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Product product, int i11, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f35086c = product;
            this.f35087d = i11;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return o0.this.new d(this.f35086c, this.f35087d, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((d) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f35084a;
            if (i11 == 0) {
                l30.v.b(obj);
                na0.l0 l0Var = o0.this.wishlistRepo;
                Product product = this.f35086c;
                int i12 = this.f35087d;
                c.l lVar = c.l.f31506b;
                this.f35084a = 1;
                if (l0Var.q(product, i12, lVar, this) == objF) {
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

    /* JADX INFO: compiled from: WishlistViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.wishlist.WishlistViewModel$updateCartQuantity$1", f = "WishlistViewModel.kt", l = {R.styleable.AppCompatTheme_ratingBarStyleIndicator}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class e extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f35088a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ CartUpdate f35090c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(CartUpdate cartUpdate, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f35090c = cartUpdate;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return o0.this.new e(this.f35090c, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((e) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f35088a;
            if (i11 == 0) {
                l30.v.b(obj);
                na0.f fVar = o0.this.cartRepo;
                Product product = this.f35090c.getProduct();
                int newQuantity = this.f35090c.getQuantityUpdate().getNewQuantity();
                this.f35088a = 1;
                obj = fVar.b0(product, newQuantity, this);
                if (obj == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            boolean z11 = ((f.c) obj) instanceof f.c.b;
            o0.this._isWishlistInCart.setValue(kotlin.coroutines.jvm.internal.b.a(z11));
            if (z11) {
                d80.a.f23479a.i(this.f35090c);
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(Application app2, na0.l0 wishlistRepo, na0.f cartRepo, qb0.b cartPres, na0.u notifyProductsRepository, na0.r marketplaceRepository, na0.k configurationsRepository, nl.kruidvat.customer.app.core.c urlManager) {
        super(app2);
        kotlin.jvm.internal.s.i(app2, "app");
        kotlin.jvm.internal.s.i(wishlistRepo, "wishlistRepo");
        kotlin.jvm.internal.s.i(cartRepo, "cartRepo");
        kotlin.jvm.internal.s.i(cartPres, "cartPres");
        kotlin.jvm.internal.s.i(notifyProductsRepository, "notifyProductsRepository");
        kotlin.jvm.internal.s.i(marketplaceRepository, "marketplaceRepository");
        kotlin.jvm.internal.s.i(configurationsRepository, "configurationsRepository");
        kotlin.jvm.internal.s.i(urlManager, "urlManager");
        this.wishlistRepo = wishlistRepo;
        this.cartRepo = cartRepo;
        this.cartPres = cartPres;
        this.notifyProductsRepository = notifyProductsRepository;
        this.marketplaceRepository = marketplaceRepository;
        this.configurationsRepository = configurationsRepository;
        this.urlManager = urlManager;
        n0 n0Var = new n0(t(), e1.a(this), cartRepo, wishlistRepo, marketplaceRepository, notifyProductsRepository, configurationsRepository, urlManager);
        this.wishlistUseCase = n0Var;
        this.uiState = n0Var.b();
        i70.b0<Boolean> b0VarA = r0.a(Boolean.FALSE);
        this._isWishlistInCart = b0VarA;
        this.isWishliatInCart = i70.i.b(b0VarA);
    }

    public final void G(Product product) {
        kotlin.jvm.internal.s.i(product, "product");
        this.cartPres.e(product);
    }

    public final void H() {
        f70.k.d(e1.a(this), f70.e1.b(), null, new a(null), 2, null);
    }

    public final void I() {
        f70.k.d(e1.a(this), f70.e1.b(), null, new b(null), 2, null);
    }

    public final void J() {
        this._isWishlistInCart.setValue(Boolean.FALSE);
    }

    public final i70.g<WishListUiState> K() {
        return this.uiState;
    }

    public final void L(KVOnlineOrderEntryUiModel item) {
        kotlin.jvm.internal.s.i(item, "item");
        f70.k.d(e1.a(this), f70.e1.b(), null, new c(item, null), 2, null);
    }

    public final p0<Boolean> M() {
        return this.isWishliatInCart;
    }

    public final void N() {
        na0.f.X(this.cartRepo, false, 1, null);
    }

    public final void O(Product product, int index) {
        kotlin.jvm.internal.s.i(product, "product");
        f70.k.d(e1.a(this), f70.e1.b(), null, new d(product, index, null), 2, null);
    }

    public final void P(CartUpdate cartUpdate) {
        kotlin.jvm.internal.s.i(cartUpdate, "cartUpdate");
        f70.k.d(e1.a(this), f70.e1.b(), null, new e(cartUpdate, null), 2, null);
    }
}
