package he0;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import b6.FontWeight;
import com.adjust.sdk.Constants;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.product.Product;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import d90.b;
import da0.CartUpdate;
import da0.OrderWarning;
import da0.QuantityUpdate;
import g80.c;
import ie0.ProductUiState;
import java.util.List;
import java.util.Map;
import kotlin.C3027g2;
import kotlin.C3042h7;
import kotlin.C3047i2;
import kotlin.C3185w5;
import kotlin.C3353j2;
import kotlin.C3423nc;
import kotlin.C3804c0;
import kotlin.C3833g1;
import kotlin.C3873m;
import kotlin.C3886n5;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.ToolbarItem;
import kotlin.Tooltip;
import kotlin.collections.r0;
import kotlin.coroutines.Continuation;
import kotlin.eg;
import kotlin.pd;
import kotlin.ug;
import kotlin.y2;
import kotlin.z2;
import n2.k1;
import n5.g;
import o4.e;
import o4.m;
import t2.e3;
import t2.j;
import t2.x3;
import v2.c1;
import v2.z0;
import v4.r1;
import x5.Placeholder;
import x5.TextStyle;
import x5.e;

/* JADX INFO: compiled from: WishlistScreen.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u001aß\u0001\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0018\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00060\b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00060\u00042\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\r2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\r2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\r2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\r2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\r2\u0014\u0010\u0015\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0012\u0004\u0012\u00020\u00060\u00042\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\rH\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001a»\u0001\u0010!\u001a\u00020\u00062\b\b\u0002\u0010\u001a\u001a\u00020\u00192\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0018\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00060\b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00060\u00042\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u00060\u00042\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00060\b2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00060\r2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0014\u0010\u0015\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0012\u0004\u0012\u00020\u00060\u0004H\u0003¢\u0006\u0004\b!\u0010\"\u001a\u001d\u0010#\u001a\u00020\u00062\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\rH\u0003¢\u0006\u0004\b#\u0010$¨\u0006*²\u0006\u000e\u0010%\u001a\u00020\u00028\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010&\u001a\u00020\u00028\n@\nX\u008a\u008e\u0002²\u0006\u0010\u0010'\u001a\u0004\u0018\u00010\u001e8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010(\u001a\u00020\u00028\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010)\u001a\u00020\u00028\n@\nX\u008a\u008e\u0002"}, d2 = {"Lhe0/c;", "state", "", "showWishlistInCartToast", "Lkotlin/Function1;", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "Ll30/j0;", "onOpenProduct", "Lkotlin/Function2;", "", "onRemoveFavoriteProduct", "Lda0/f;", "onUpdateCartProduct", "Lkotlin/Function0;", "onAddWishlistToCart", "onClearWishlist", "onOpenProducts", "onBack", "onAddNote", "onDismissConfirmationToast", "", "onClickUrl", "onRefresh", "M", "(Lhe0/c;ZLz30/l;Lz30/p;Lz30/l;Lz30/a;Lz30/a;Lz30/a;Lz30/a;Lz30/l;Lz30/a;Lz30/l;Lz30/a;Lz3/q;II)V", "Lo4/m;", "modifier", "", "Lhe0/m0;", "wishlist", "Lda0/k;", "onQuantityWarning", "onFastlaneInfoClick", "y", "(Lo4/m;Ljava/util/List;Lz30/p;Lz30/l;Lz30/l;Lz30/p;Lz30/a;Lz30/l;Lz30/l;Lz3/q;II)V", "K", "(Lz30/a;Lz3/q;I)V", "showClearAllDialog", "showQuantityWarning", "quantityWarning", "showNoteConfirmationToast", "isVisible", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class l0 {

    /* JADX INFO: compiled from: WishlistScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.wishlist.WishlistScreenKt$WishList$1$1$2$1$1$1", f = "WishlistScreen.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f35020a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Product f35021b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f35022c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<Boolean> f35023d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Product product, int i11, InterfaceC3848i2<Boolean> interfaceC3848i2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f35021b = product;
            this.f35022c = i11;
            this.f35023d = interfaceC3848i2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f35021b, this.f35022c, this.f35023d, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f35020a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            if (l0.C(this.f35023d)) {
                e90.a.f25306a.a(new v80.d(this.f35021b, kotlin.coroutines.jvm.internal.b.d(this.f35022c), c.l.f31506b, null, null, 24, null));
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: WishlistScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.wishlist.WishlistScreenKt$WishlistScreen$2$1", f = "WishlistScreen.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class b extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f35024a;

        b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new b(continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f35024a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            d80.a.f23479a.e(new b.WishListPage(null, null, null, null, 15, null));
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 A(List list, v2.f item, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(item, "$this$item");
        if (interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-477836516, i11, -1, "nl.kruidvat.customer.app.ui.wishlist.WishList.<anonymous>.<anonymous>.<anonymous> (WishlistScreen.kt:254)");
            }
            C3423nc.o(s5.f.c(nl.kruidvat.voordeelkaart.R.string.wishlist_products_counter_header, new Object[]{Integer.valueOf(list.size())}, interfaceC3901q, 6), e3.n(o4.m.INSTANCE, l6.i.j(16)), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), l6.x.g(16), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(20), null, null, null, 0, 0, null, 16646104, null), interfaceC3901q, 48, 0, 131068);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 B(List list, z0 z0Var, final z30.p pVar, final z30.l lVar, final z30.p pVar2, z30.l lVar2, z30.a aVar, final z30.l lVar3, z30.l lVar4, v2.f items, final int i11, InterfaceC3901q interfaceC3901q, int i12) {
        int i13;
        kotlin.jvm.internal.s.i(items, "$this$items");
        if ((i12 & 48) == 0) {
            i13 = i12 | (interfaceC3901q.d(i11) ? 32 : 16);
        } else {
            i13 = i12;
        }
        if (interfaceC3901q.q((i13 & 145) != 144, i13 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-2002988187, i13, -1, "nl.kruidvat.customer.app.ui.wishlist.WishList.<anonymous>.<anonymous>.<anonymous> (WishlistScreen.kt:271)");
            }
            WishlistUiItem wishlistUiItem = (WishlistUiItem) kotlin.collections.u.v0(list, i11);
            if (wishlistUiItem == null) {
                interfaceC3901q.Y(-1040332017);
                interfaceC3901q.R();
            } else {
                interfaceC3901q.Y(-1040332016);
                final Product product = wishlistUiItem.getProductUiState().getProduct();
                Object objE = interfaceC3901q.E();
                InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
                if (objE == companion.a()) {
                    objE = C3886n5.e(Boolean.FALSE, null, 2, null);
                    interfaceC3901q.w(objE);
                }
                final InterfaceC3848i2 interfaceC3848i2 = (InterfaceC3848i2) objE;
                Boolean boolValueOf = Boolean.valueOf(C(interfaceC3848i2));
                boolean zG = interfaceC3901q.G(product);
                int i14 = i13 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle;
                boolean z11 = zG | (i14 == 32);
                Object objE2 = interfaceC3901q.E();
                if (z11 || objE2 == companion.a()) {
                    objE2 = new a(product, i11, interfaceC3848i2, null);
                    interfaceC3901q.w(objE2);
                }
                C3833g1.f(boolValueOf, (z30.p) objE2, interfaceC3901q, 0);
                ProductUiState productUiState = wishlistUiItem.getProductUiState();
                boolean zB = z0Var.b();
                m.Companion companion2 = o4.m.INSTANCE;
                Object objE3 = interfaceC3901q.E();
                if (objE3 == companion.a()) {
                    objE3 = new z30.l() { // from class: he0.x
                        @Override // z30.l
                        public final Object invoke(Object obj) {
                            return l0.E(interfaceC3848i2, ((Boolean) obj).booleanValue());
                        }
                    };
                    interfaceC3901q.w(objE3);
                }
                o4.m mVarV = ee0.l0.v(companion2, 50, null, (z30.l) objE3, 2, null);
                boolean zX = interfaceC3901q.X(pVar) | interfaceC3901q.G(product) | (i14 == 32);
                Object objE4 = interfaceC3901q.E();
                if (zX || objE4 == companion.a()) {
                    objE4 = new z30.a() { // from class: he0.z
                        @Override // z30.a
                        public final Object invoke() {
                            return l0.F(pVar, product, i11);
                        }
                    };
                    interfaceC3901q.w(objE4);
                }
                z30.a aVar2 = (z30.a) objE4;
                boolean zX2 = interfaceC3901q.X(lVar) | interfaceC3901q.G(product) | (i14 == 32);
                Object objE5 = interfaceC3901q.E();
                if (zX2 || objE5 == companion.a()) {
                    objE5 = new z30.l() { // from class: he0.a0
                        @Override // z30.l
                        public final Object invoke(Object obj) {
                            return l0.G(lVar, product, i11, (QuantityUpdate) obj);
                        }
                    };
                    interfaceC3901q.w(objE5);
                }
                z30.l lVar5 = (z30.l) objE5;
                boolean zX3 = interfaceC3901q.X(pVar2) | interfaceC3901q.G(product) | (i14 == 32);
                Object objE6 = interfaceC3901q.E();
                if (zX3 || objE6 == companion.a()) {
                    objE6 = new z30.a() { // from class: he0.b0
                        @Override // z30.a
                        public final Object invoke() {
                            return l0.H(pVar2, product, i11);
                        }
                    };
                    interfaceC3901q.w(objE6);
                }
                z30.a aVar3 = (z30.a) objE6;
                boolean zX4 = interfaceC3901q.X(lVar3) | interfaceC3901q.G(product);
                Object objE7 = interfaceC3901q.E();
                if (zX4 || objE7 == companion.a()) {
                    objE7 = new z30.a() { // from class: he0.c0
                        @Override // z30.a
                        public final Object invoke() {
                            return l0.I(lVar3, product);
                        }
                    };
                    interfaceC3901q.w(objE7);
                }
                f.c(mVarV, productUiState, zB, 0L, aVar2, lVar5, aVar3, lVar2, aVar, (z30.a) objE7, lVar4, interfaceC3901q, 0, 0, 8);
                interfaceC3901q.R();
            }
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean C(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    private static final void D(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 E(InterfaceC3848i2 interfaceC3848i2, boolean z11) {
        D(interfaceC3848i2, z11);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 F(z30.p pVar, Product product, int i11) {
        pVar.invoke(product, Integer.valueOf(i11));
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 G(z30.l lVar, Product product, int i11, QuantityUpdate quantity) {
        kotlin.jvm.internal.s.i(quantity, "quantity");
        lVar.invoke(new CartUpdate(product, Integer.valueOf(i11), c.l.f31506b, quantity));
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 H(z30.p pVar, Product product, int i11) {
        pVar.invoke(product, Integer.valueOf(i11));
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 I(z30.l lVar, Product product) {
        lVar.invoke(product);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 J(o4.m mVar, List list, z30.p pVar, z30.l lVar, z30.l lVar2, z30.p pVar2, z30.a aVar, z30.l lVar3, z30.l lVar4, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        y(mVar, list, pVar, lVar, lVar2, pVar2, aVar, lVar3, lVar4, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    private static final void K(final z30.a<l30.j0> aVar, InterfaceC3901q interfaceC3901q, final int i11) {
        int i12;
        String str;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-1279293333);
        if ((i11 & 6) == 0) {
            i12 = (interfaceC3901qJ.G(aVar) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if (interfaceC3901qJ.q((i12 & 3) != 2, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1279293333, i12, -1, "nl.kruidvat.customer.app.ui.wishlist.WishlistEmptyScreen (WishlistScreen.kt:321)");
            }
            e.b bVarG = o4.e.INSTANCE.g();
            m.Companion companion = o4.m.INSTANCE;
            o4.m mVarN = e3.n(x3.f(companion, 0.0f, 1, null), l6.i.j(32));
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(t2.j.f70622a.k(), bVarG, interfaceC3901qJ, 48);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = o4.k.e(interfaceC3901qJ, mVarN);
            g.Companion companion2 = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion2.b();
            if (interfaceC3901qJ.l() == null) {
                C3873m.d();
            }
            interfaceC3901qJ.J();
            if (interfaceC3901qJ.getInserting()) {
                interfaceC3901qJ.M(aVarB);
            } else {
                interfaceC3901qJ.u();
            }
            InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901qJ);
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion2.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion2.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion2.c());
            C3970z5.g(interfaceC3901qC, companion2.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion2.e());
            t2.j0 j0Var = t2.j0.f70646a;
            k1.c(s5.d.c(2131165534, interfaceC3901qJ, 6), null, null, null, null, 0.0f, null, interfaceC3901qJ, z4.c.f91912g | 48, R.styleable.AppCompatTheme_windowMinWidthMajor);
            float f11 = 16;
            C3423nc.o(s5.f.b(nl.kruidvat.voordeelkaart.R.string.wishlist_empty_header, interfaceC3901qJ, 6), e3.r(companion, 0.0f, l6.i.j(f11), 0.0f, 0.0f, 13, null), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), l6.x.g(21), new FontWeight(700), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, i6.j.INSTANCE.a(), 0, l6.x.g(24), null, null, null, 0, 0, null, 16613336, null), interfaceC3901qJ, 48, 0, 131068);
            interfaceC3901qJ.Y(745212047);
            String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.wishlist_empty_message, interfaceC3901qJ, 6);
            e.b bVar = new e.b(0, 1, null);
            try {
                List listP0 = x60.r.P0(strB, new String[]{"{heart_icon}"}, false, 0, 6, null);
                str = strB;
                try {
                    String str2 = (String) listP0.get(0);
                    String str3 = (String) listP0.get(1);
                    bVar.h(str2);
                    z2.a(bVar, "wishIconId", "[heart]");
                    bVar.h(str3);
                } catch (Exception unused) {
                    bVar.h(str);
                }
            } catch (Exception unused2) {
                str = strB;
            }
            x5.e eVarR = bVar.r();
            Map mapF = r0.f(new l30.s("wishIconId", new y2(new Placeholder(l6.x.g(16), l6.x.g(16), x5.g0.INSTANCE.d(), null), he0.b.f34942a.b())));
            TextStyle textStyle = new TextStyle(ce0.a.u0(), l6.x.g(16), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, i6.j.INSTANCE.a(), 0, l6.x.g(20), null, null, null, 0, 0, null, 16613336, null);
            m.Companion companion3 = o4.m.INSTANCE;
            C3423nc.p(eVarR, e3.r(companion3, 0.0f, l6.i.j(8), 0.0f, 0.0f, 13, null), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, mapF, null, textStyle, interfaceC3901qJ, 48, 0, 196604);
            interfaceC3901qJ.R();
            C3047i2.b(s5.f.b(nl.kruidvat.voordeelkaart.R.string.wishlist_empty_action, interfaceC3901qJ, 6), e3.r(companion3, 0.0f, l6.i.j(f11), 0.0f, 0.0f, 13, null), null, false, null, false, 0.0f, 0.0f, 0.0f, 0.0f, aVar, interfaceC3901qJ, 48, i12 & 14, 1020);
            interfaceC3901qJ.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: he0.s
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return l0.L(aVar, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 L(z30.a aVar, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        K(aVar, interfaceC3901q, C3905q3.a(i11 | 1));
        return l30.j0.f45804a;
    }

    public static final void M(final WishListUiState state, final boolean z11, final z30.l<? super Product, l30.j0> onOpenProduct, final z30.p<? super Product, ? super Integer, l30.j0> onRemoveFavoriteProduct, final z30.l<? super CartUpdate, l30.j0> onUpdateCartProduct, final z30.a<l30.j0> onAddWishlistToCart, final z30.a<l30.j0> onClearWishlist, final z30.a<l30.j0> onOpenProducts, final z30.a<l30.j0> onBack, final z30.l<? super Product, l30.j0> onAddNote, final z30.a<l30.j0> onDismissConfirmationToast, final z30.l<? super String, l30.j0> onClickUrl, final z30.a<l30.j0> onRefresh, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        int i13;
        int i14;
        InterfaceC3901q interfaceC3901q2;
        z30.p<? super InterfaceC3901q, ? super Integer, l30.j0> pVar;
        InterfaceC3878m4 interfaceC3878m4;
        int i15;
        int i16;
        InterfaceC3848i2 interfaceC3848i2;
        Object obj;
        final InterfaceC3848i2 interfaceC3848i22;
        kotlin.jvm.internal.s.i(state, "state");
        kotlin.jvm.internal.s.i(onOpenProduct, "onOpenProduct");
        kotlin.jvm.internal.s.i(onRemoveFavoriteProduct, "onRemoveFavoriteProduct");
        kotlin.jvm.internal.s.i(onUpdateCartProduct, "onUpdateCartProduct");
        kotlin.jvm.internal.s.i(onAddWishlistToCart, "onAddWishlistToCart");
        kotlin.jvm.internal.s.i(onClearWishlist, "onClearWishlist");
        kotlin.jvm.internal.s.i(onOpenProducts, "onOpenProducts");
        kotlin.jvm.internal.s.i(onBack, "onBack");
        kotlin.jvm.internal.s.i(onAddNote, "onAddNote");
        kotlin.jvm.internal.s.i(onDismissConfirmationToast, "onDismissConfirmationToast");
        kotlin.jvm.internal.s.i(onClickUrl, "onClickUrl");
        kotlin.jvm.internal.s.i(onRefresh, "onRefresh");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-1749978452);
        if ((i11 & 6) == 0) {
            i13 = i11 | (interfaceC3901qJ.G(state) ? 4 : 2);
        } else {
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= interfaceC3901qJ.b(z11) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.G(onOpenProduct) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i13 |= interfaceC3901qJ.G(onRemoveFavoriteProduct) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if ((i11 & 24576) == 0) {
            i13 |= interfaceC3901qJ.G(onUpdateCartProduct) ? 16384 : 8192;
        }
        if ((196608 & i11) == 0) {
            i13 |= interfaceC3901qJ.G(onAddWishlistToCart) ? WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT : WXMediaMessage.THUMB_LENGTH_LIMIT;
        }
        if ((1572864 & i11) == 0) {
            i13 |= interfaceC3901qJ.G(onClearWishlist) ? 1048576 : 524288;
        }
        if ((i11 & 12582912) == 0) {
            i13 |= interfaceC3901qJ.G(onOpenProducts) ? 8388608 : 4194304;
        }
        if ((i11 & 100663296) == 0) {
            i13 |= interfaceC3901qJ.G(onBack) ? 67108864 : 33554432;
        }
        if ((i11 & 805306368) == 0) {
            i13 |= interfaceC3901qJ.G(onAddNote) ? 536870912 : 268435456;
        }
        int i17 = i13;
        if ((i12 & 6) == 0) {
            i14 = i12 | (interfaceC3901qJ.G(onDismissConfirmationToast) ? 4 : 2);
        } else {
            i14 = i12;
        }
        if ((i12 & 48) == 0) {
            i14 |= interfaceC3901qJ.G(onClickUrl) ? 32 : 16;
        }
        if ((i12 & 384) == 0) {
            i14 |= interfaceC3901qJ.G(onRefresh) ? 256 : 128;
        }
        int i18 = i14;
        if (interfaceC3901qJ.q(((i17 & 306783379) == 306783378 && (i18 & 147) == 146) ? false : true, i17 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1749978452, i17, i18, "nl.kruidvat.customer.app.ui.wishlist.WishlistScreen (WishlistScreen.kt:85)");
            }
            Object objE = interfaceC3901qJ.E();
            InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
            if (objE == companion.a()) {
                objE = C3886n5.e(Boolean.FALSE, null, 2, null);
                interfaceC3901qJ.w(objE);
            }
            final InterfaceC3848i2 interfaceC3848i23 = (InterfaceC3848i2) objE;
            Object objE2 = interfaceC3901qJ.E();
            if (objE2 == companion.a()) {
                i15 = i17;
                i16 = 2;
                objE2 = C3886n5.e(Boolean.FALSE, null, 2, null);
                interfaceC3901qJ.w(objE2);
            } else {
                i15 = i17;
                i16 = 2;
            }
            final InterfaceC3848i2 interfaceC3848i24 = (InterfaceC3848i2) objE2;
            Object objE3 = interfaceC3901qJ.E();
            if (objE3 == companion.a()) {
                objE3 = C3886n5.e(null, null, i16, null);
                interfaceC3901qJ.w(objE3);
            }
            InterfaceC3848i2 interfaceC3848i25 = (InterfaceC3848i2) objE3;
            Object objE4 = interfaceC3901qJ.E();
            if (objE4 == companion.a()) {
                interfaceC3848i2 = interfaceC3848i25;
                objE4 = C3886n5.e(Boolean.FALSE, null, 2, null);
                interfaceC3901qJ.w(objE4);
            } else {
                interfaceC3848i2 = interfaceC3848i25;
            }
            final InterfaceC3848i2 interfaceC3848i26 = (InterfaceC3848i2) objE4;
            final Context context = (Context) interfaceC3901qJ.Q(AndroidCompositionLocals_androidKt.d());
            if (!state.getIsAvailable()) {
                if (C3804c0.m()) {
                    C3804c0.p();
                }
                InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
                if (interfaceC3878m4M != null) {
                    pVar = new z30.p() { // from class: he0.n
                        @Override // z30.p
                        public final Object invoke(Object obj2, Object obj3) {
                            return l0.Q(state, z11, onOpenProduct, onRemoveFavoriteProduct, onUpdateCartProduct, onAddWishlistToCart, onClearWishlist, onOpenProducts, onBack, onAddNote, onDismissConfirmationToast, onClickUrl, onRefresh, i11, i12, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                        }
                    };
                    interfaceC3878m4 = interfaceC3878m4M;
                    interfaceC3878m4.a(pVar);
                }
                return;
            }
            l30.j0 j0Var = l30.j0.f45804a;
            Object objE5 = interfaceC3901qJ.E();
            if (objE5 == companion.a()) {
                obj = null;
                objE5 = new b(null);
                interfaceC3901qJ.w(objE5);
            } else {
                obj = null;
            }
            C3833g1.f(j0Var, (z30.p) objE5, interfaceC3901qJ, 6);
            int i19 = i15;
            final InterfaceC3848i2 interfaceC3848i27 = interfaceC3848i2;
            pd.k(n2.j.d(x3.f(o4.m.INSTANCE, 0.0f, 1, obj), ce0.a.c(), null, 2, null), h4.m.e(-1777866917, true, new z30.p() { // from class: he0.y
                @Override // z30.p
                public final Object invoke(Object obj2, Object obj3) {
                    return l0.R(onBack, interfaceC3848i23, state, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                }
            }, interfaceC3901qJ, 54), null, null, null, 0, 0L, 0L, null, state.getIsLoading(), false, false, onRefresh, null, null, null, null, null, h4.m.e(-1766734590, true, new z30.q() { // from class: he0.d0
                @Override // z30.q
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    return l0.T(z11, onDismissConfirmationToast, interfaceC3848i24, interfaceC3848i27, interfaceC3848i26, (t2.x) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
                }
            }, interfaceC3901qJ, 54), h4.m.e(-217322380, true, new z30.r() { // from class: he0.e0
                @Override // z30.r
                public final Object f(Object obj2, Object obj3, Object obj4, Object obj5) {
                    return l0.W(state, onRemoveFavoriteProduct, onUpdateCartProduct, onOpenProduct, context, onAddNote, onClickUrl, onAddWishlistToCart, interfaceC3848i27, interfaceC3848i24, interfaceC3848i26, onOpenProducts, (t2.x) obj2, (z30.l) obj3, (InterfaceC3901q) obj4, ((Integer) obj5).intValue());
                }
            }, interfaceC3901qJ, 54), interfaceC3901qJ, 54, (i18 & 896) | 905969664, 257532);
            interfaceC3901q2 = interfaceC3901qJ;
            if (N(interfaceC3848i23)) {
                interfaceC3901q2.Y(-1289640137);
                String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.wishlist_delete_title, interfaceC3901q2, 6);
                String strB2 = s5.f.b(nl.kruidvat.voordeelkaart.R.string.wishlist_delete_message, interfaceC3901q2, 6);
                String strB3 = s5.f.b(nl.kruidvat.voordeelkaart.R.string.wishlist_delete_action_confirm, interfaceC3901q2, 6);
                String strB4 = s5.f.b(nl.kruidvat.voordeelkaart.R.string.wishlist_delete_action_cancel, interfaceC3901q2, 6);
                long jS0 = ce0.a.s0();
                Object objE6 = interfaceC3901q2.E();
                if (objE6 == companion.a()) {
                    interfaceC3848i22 = interfaceC3848i23;
                    objE6 = new z30.a() { // from class: he0.f0
                        @Override // z30.a
                        public final Object invoke() {
                            return l0.b0(interfaceC3848i22);
                        }
                    };
                    interfaceC3901q2.w(objE6);
                } else {
                    interfaceC3848i22 = interfaceC3848i23;
                }
                z30.a aVar = (z30.a) objE6;
                boolean z12 = (i19 & 3670016) == 1048576;
                Object objE7 = interfaceC3901q2.E();
                if (z12 || objE7 == companion.a()) {
                    objE7 = new z30.a() { // from class: he0.g0
                        @Override // z30.a
                        public final Object invoke() {
                            return l0.c0(onClearWishlist, interfaceC3848i22);
                        }
                    };
                    interfaceC3901q2.w(objE7);
                }
                C3185w5.h(null, strB, strB2, strB3, strB4, 0L, 0L, jS0, 0L, 0L, aVar, (z30.a) objE7, interfaceC3901q2, 12582912, 6, 865);
                interfaceC3901q2 = interfaceC3901q2;
            } else {
                interfaceC3901q2.Y(-1298577034);
            }
            interfaceC3901q2.R();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
        }
        InterfaceC3878m4 interfaceC3878m4M2 = interfaceC3901q2.m();
        if (interfaceC3878m4M2 != null) {
            pVar = new z30.p() { // from class: he0.h0
                @Override // z30.p
                public final Object invoke(Object obj2, Object obj3) {
                    return l0.d0(state, z11, onOpenProduct, onRemoveFavoriteProduct, onUpdateCartProduct, onAddWishlistToCart, onClearWishlist, onOpenProducts, onBack, onAddNote, onDismissConfirmationToast, onClickUrl, onRefresh, i11, i12, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                }
            };
            interfaceC3878m4 = interfaceC3878m4M2;
            interfaceC3878m4.a(pVar);
        }
    }

    private static final boolean N(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    private static final boolean O(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    private static final void P(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 Q(WishListUiState wishListUiState, boolean z11, z30.l lVar, z30.p pVar, z30.l lVar2, z30.a aVar, z30.a aVar2, z30.a aVar3, z30.a aVar4, z30.l lVar3, z30.a aVar5, z30.l lVar4, z30.a aVar6, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        M(wishListUiState, z11, lVar, pVar, lVar2, aVar, aVar2, aVar3, aVar4, lVar3, aVar5, lVar4, aVar6, interfaceC3901q, C3905q3.a(i11 | 1), C3905q3.a(i12));
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 R(z30.a aVar, final InterfaceC3848i2 interfaceC3848i2, WishListUiState wishListUiState, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1777866917, i11, -1, "nl.kruidvat.customer.app.ui.wishlist.WishlistScreen.<anonymous> (WishlistScreen.kt:103)");
            }
            String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.wishlist_header, interfaceC3901q, 6);
            String strB2 = s5.f.b(nl.kruidvat.voordeelkaart.R.string.wishlist_subtitle, interfaceC3901q, 6);
            z4.c cVarC = s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.icon_wishlist_delete, interfaceC3901q, 6);
            String strB3 = s5.f.b(nl.kruidvat.voordeelkaart.R.string.accessibility_navbar_icon_delete_wishlist, interfaceC3901q, 6);
            long jH = r1.INSTANCE.h();
            Object objE = interfaceC3901q.E();
            if (objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: he0.k0
                    @Override // z30.a
                    public final Object invoke() {
                        return l0.S(interfaceC3848i2);
                    }
                };
                interfaceC3901q.w(objE);
            }
            List listE = kotlin.collections.u.e(new ToolbarItem(cVarC, jH, strB3, (z30.a) objE, false, null, 48, null));
            if (wishListUiState.a().isEmpty()) {
                listE = null;
            }
            if (listE == null) {
                listE = kotlin.collections.u.n();
            }
            ug.c(null, strB, strB2, null, null, null, false, 0L, 0L, 0.0f, 0.0f, null, true, null, 0L, listE, false, aVar, null, interfaceC3901q, 0, 384, 356345);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 S(InterfaceC3848i2 interfaceC3848i2) {
        e0(interfaceC3848i2, true);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 T(boolean z11, z30.a aVar, final InterfaceC3848i2 interfaceC3848i2, InterfaceC3848i2 interfaceC3848i22, final InterfaceC3848i2 interfaceC3848i23, t2.x KVScaffold, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        String str;
        kotlin.jvm.internal.s.i(KVScaffold, "$this$KVScaffold");
        if ((i11 & 6) == 0) {
            i12 = i11 | (interfaceC3901q.X(KVScaffold) ? 4 : 2);
        } else {
            i12 = i11;
        }
        if (interfaceC3901q.q((i12 & 19) != 18, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1766734590, i12, -1, "nl.kruidvat.customer.app.ui.wishlist.WishlistScreen.<anonymous> (WishlistScreen.kt:123)");
            }
            m.Companion companion = o4.m.INSTANCE;
            eg.o(x3.h(companion, 0.0f, 1, null), z11, 0L, nl.kruidvat.voordeelkaart.R.string.wishlist_added_to_cart, null, false, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, aVar, interfaceC3901q, 3078, 0, 2036);
            boolean zF0 = f0(interfaceC3848i2);
            OrderWarning orderWarningH0 = h0(interfaceC3848i22);
            if (orderWarningH0 == null) {
                interfaceC3901q.Y(2034492438);
                interfaceC3901q.R();
                str = null;
            } else {
                interfaceC3901q.Y(-1319844533);
                String strA = da0.l.a(orderWarningH0, interfaceC3901q, 0);
                interfaceC3901q.R();
                str = strA;
            }
            Object objE = interfaceC3901q.E();
            InterfaceC3901q.Companion companion2 = InterfaceC3901q.INSTANCE;
            if (objE == companion2.a()) {
                objE = new z30.a() { // from class: he0.i0
                    @Override // z30.a
                    public final Object invoke() {
                        return l0.U(interfaceC3848i2);
                    }
                };
                interfaceC3901q.w(objE);
            }
            eg.u(null, str, zF0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, (z30.a) objE, interfaceC3901q, 805306368, 505);
            boolean zO = O(interfaceC3848i23);
            o4.m mVarH = x3.h(KVScaffold.j(companion, o4.e.INSTANCE.o()), 0.0f, 1, null);
            Object objE2 = interfaceC3901q.E();
            if (objE2 == companion2.a()) {
                objE2 = new z30.a() { // from class: he0.j0
                    @Override // z30.a
                    public final Object invoke() {
                        return l0.V(interfaceC3848i23);
                    }
                };
                interfaceC3901q.w(objE2);
            }
            eg.o(mVarH, zO, 0L, nl.kruidvat.voordeelkaart.R.string.product_note_add_confirmation_title, null, false, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, (z30.a) objE2, interfaceC3901q, 3072, 48, 2036);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 U(InterfaceC3848i2 interfaceC3848i2) {
        g0(interfaceC3848i2, false);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 V(InterfaceC3848i2 interfaceC3848i2) {
        P(interfaceC3848i2, false);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 W(final WishListUiState wishListUiState, z30.p pVar, z30.l lVar, final z30.l lVar2, final Context context, final z30.l lVar3, z30.l lVar4, z30.a aVar, final InterfaceC3848i2 interfaceC3848i2, final InterfaceC3848i2 interfaceC3848i22, final InterfaceC3848i2 interfaceC3848i23, z30.a aVar2, t2.x KVScaffold, final z30.l onTooltip, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        m.Companion companion;
        l30.j0 j0Var;
        InterfaceC3901q interfaceC3901q2 = interfaceC3901q;
        kotlin.jvm.internal.s.i(KVScaffold, "$this$KVScaffold");
        kotlin.jvm.internal.s.i(onTooltip, "onTooltip");
        if ((i11 & 6) == 0) {
            i12 = i11 | (interfaceC3901q2.X(KVScaffold) ? 4 : 2);
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901q2.G(onTooltip) ? 32 : 16;
        }
        if (interfaceC3901q2.q((i12 & 147) != 146, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-217322380, i12, -1, "nl.kruidvat.customer.app.ui.wishlist.WishlistScreen.<anonymous> (WishlistScreen.kt:151)");
            }
            m.Companion companion2 = o4.m.INSTANCE;
            o4.m mVarH = x3.h(n2.j.d(companion2, ce0.a.c(), null, 2, null), 0.0f, 1, null);
            j.m mVarK = t2.j.f70622a.k();
            e.Companion companion3 = o4.e.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(mVarK, companion3.k(), interfaceC3901q2, 0);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q2, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q2.t();
            o4.m mVarE = o4.k.e(interfaceC3901q2, mVarH);
            g.Companion companion4 = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion4.b();
            if (interfaceC3901q2.l() == null) {
                C3873m.d();
            }
            interfaceC3901q2.J();
            if (interfaceC3901q2.getInserting()) {
                interfaceC3901q2.M(aVarB);
            } else {
                interfaceC3901q2.u();
            }
            InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901q2);
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion4.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion4.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion4.c());
            C3970z5.g(interfaceC3901qC, companion4.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion4.e());
            t2.j0 j0Var2 = t2.j0.f70646a;
            List<WishlistUiItem> listA = wishListUiState.a();
            if (listA.isEmpty()) {
                listA = null;
            }
            if (listA == null) {
                interfaceC3901q2.Y(-439543204);
                interfaceC3901q2.R();
                companion = companion2;
                j0Var = null;
            } else {
                interfaceC3901q2.Y(-439543203);
                o4.m mVarE2 = t2.i0.e(j0Var2, companion2, 1.0f, false, 2, null);
                Object objE = interfaceC3901q2.E();
                InterfaceC3901q.Companion companion5 = InterfaceC3901q.INSTANCE;
                if (objE == companion5.a()) {
                    objE = new z30.l() { // from class: he0.o
                        @Override // z30.l
                        public final Object invoke(Object obj) {
                            return l0.X(interfaceC3848i2, interfaceC3848i22, (OrderWarning) obj);
                        }
                    };
                    interfaceC3901q2.w(objE);
                }
                z30.l lVar5 = (z30.l) objE;
                boolean zG = interfaceC3901q2.G(wishListUiState) | interfaceC3901q2.X(lVar2);
                Object objE2 = interfaceC3901q2.E();
                if (zG || objE2 == companion5.a()) {
                    objE2 = new z30.p() { // from class: he0.p
                        @Override // z30.p
                        public final Object invoke(Object obj, Object obj2) {
                            return l0.Y(wishListUiState, lVar2, (Product) obj, ((Integer) obj2).intValue());
                        }
                    };
                    interfaceC3901q2.w(objE2);
                }
                z30.p pVar2 = (z30.p) objE2;
                boolean zG2 = ((i12 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) == 32) | interfaceC3901q2.G(context);
                Object objE3 = interfaceC3901q2.E();
                if (zG2 || objE3 == companion5.a()) {
                    objE3 = new z30.a() { // from class: he0.q
                        @Override // z30.a
                        public final Object invoke() {
                            return l0.Z(onTooltip, context);
                        }
                    };
                    interfaceC3901q2.w(objE3);
                }
                z30.a aVar3 = (z30.a) objE3;
                boolean zX = interfaceC3901q2.X(lVar3);
                Object objE4 = interfaceC3901q2.E();
                if (zX || objE4 == companion5.a()) {
                    objE4 = new z30.l() { // from class: he0.r
                        @Override // z30.l
                        public final Object invoke(Object obj) {
                            return l0.a0(lVar3, interfaceC3848i23, (Product) obj);
                        }
                    };
                    interfaceC3901q2.w(objE4);
                }
                companion = companion2;
                y(mVarE2, listA, pVar, lVar, lVar5, pVar2, aVar3, (z30.l) objE4, lVar4, interfaceC3901q2, 24576, 0);
                C3353j2.h(x3.h(companion, 0.0f, 1, null), l6.i.j(1), ce0.a.x(), interfaceC3901q, 438, 0);
                C3027g2.b(s5.f.b(nl.kruidvat.voordeelkaart.R.string.wishlist_action_add_all, interfaceC3901q, 6), e3.n(x3.h(companion, 0.0f, 1, null), l6.i.j(16)), null, false, null, false, 0.0f, 0.0f, 0.0f, aVar, interfaceC3901q, 48, 508);
                interfaceC3901q2 = interfaceC3901q;
                interfaceC3901q2.R();
                j0Var = l30.j0.f45804a;
            }
            if (j0Var == null) {
                interfaceC3901q2.Y(-437621978);
                K(aVar2, interfaceC3901q2, 0);
                interfaceC3901q2.R();
            } else {
                interfaceC3901q2.Y(-2092389905);
                interfaceC3901q2.R();
            }
            interfaceC3901q2.y();
            if (wishListUiState.getIsLoading()) {
                interfaceC3901q2.Y(-1732954420);
                C3042h7.b(x3.r(KVScaffold.j(companion, companion3.e()), l6.i.j(80)), 0L, 0.0f, 0.0f, interfaceC3901q2, 0, 14);
            } else {
                interfaceC3901q2.Y(-1741672178);
            }
            interfaceC3901q2.R();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q2.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 X(InterfaceC3848i2 interfaceC3848i2, InterfaceC3848i2 interfaceC3848i22, OrderWarning it) {
        kotlin.jvm.internal.s.i(it, "it");
        i0(interfaceC3848i2, it);
        g0(interfaceC3848i22, true);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 Y(WishListUiState wishListUiState, z30.l lVar, Product product, int i11) {
        kotlin.jvm.internal.s.i(product, "product");
        if (!wishListUiState.getIsLoading()) {
            d80.a.f23479a.d(new v80.c(product, Integer.valueOf(i11), c.l.f31506b, null, null, null, 56, null));
            lVar.invoke(product);
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 Z(z30.l lVar, Context context) {
        lVar.invoke(new Tooltip(context.getString(nl.kruidvat.voordeelkaart.R.string.fastlane_tooltip_title), context.getString(nl.kruidvat.voordeelkaart.R.string.fastlane_tooltip_subtitle), null, Integer.valueOf(nl.kruidvat.voordeelkaart.R.drawable.ic_kruidvat_truck), null, null, null, R.styleable.AppCompatTheme_viewInflaterClass, null));
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 a0(z30.l lVar, InterfaceC3848i2 interfaceC3848i2, Product it) {
        kotlin.jvm.internal.s.i(it, "it");
        lVar.invoke(it);
        P(interfaceC3848i2, true);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 b0(InterfaceC3848i2 interfaceC3848i2) {
        e0(interfaceC3848i2, false);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 c0(z30.a aVar, InterfaceC3848i2 interfaceC3848i2) {
        e0(interfaceC3848i2, false);
        aVar.invoke();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 d0(WishListUiState wishListUiState, boolean z11, z30.l lVar, z30.p pVar, z30.l lVar2, z30.a aVar, z30.a aVar2, z30.a aVar3, z30.a aVar4, z30.l lVar3, z30.a aVar5, z30.l lVar4, z30.a aVar6, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        M(wishListUiState, z11, lVar, pVar, lVar2, aVar, aVar2, aVar3, aVar4, lVar3, aVar5, lVar4, aVar6, interfaceC3901q, C3905q3.a(i11 | 1), C3905q3.a(i12));
        return l30.j0.f45804a;
    }

    private static final void e0(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    private static final boolean f0(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    private static final void g0(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    private static final OrderWarning h0(InterfaceC3848i2<OrderWarning> interfaceC3848i2) {
        return interfaceC3848i2.getValue();
    }

    private static final void i0(InterfaceC3848i2<OrderWarning> interfaceC3848i2, OrderWarning orderWarning) {
        interfaceC3848i2.setValue(orderWarning);
    }

    private static final void y(o4.m mVar, final List<WishlistUiItem> list, final z30.p<? super Product, ? super Integer, l30.j0> pVar, final z30.l<? super CartUpdate, l30.j0> lVar, final z30.l<? super OrderWarning, l30.j0> lVar2, final z30.p<? super Product, ? super Integer, l30.j0> pVar2, final z30.a<l30.j0> aVar, final z30.l<? super Product, l30.j0> lVar3, final z30.l<? super String, l30.j0> lVar4, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        o4.m mVar2;
        int i13;
        final z30.p<? super Product, ? super Integer, l30.j0> pVar3;
        z30.l<? super CartUpdate, l30.j0> lVar5;
        z30.l<? super OrderWarning, l30.j0> lVar6;
        z30.p<? super Product, ? super Integer, l30.j0> pVar4;
        z30.a<l30.j0> aVar2;
        InterfaceC3901q interfaceC3901q2;
        final o4.m mVar3;
        int i14;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-770778297);
        int i15 = i12 & 1;
        if (i15 != 0) {
            i13 = i11 | 6;
            mVar2 = mVar;
        } else if ((i11 & 6) == 0) {
            mVar2 = mVar;
            i13 = (interfaceC3901qJ.X(mVar2) ? 4 : 2) | i11;
        } else {
            mVar2 = mVar;
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= interfaceC3901qJ.G(list) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            pVar3 = pVar;
            i13 |= interfaceC3901qJ.G(pVar3) ? 256 : 128;
        } else {
            pVar3 = pVar;
        }
        if ((i11 & 3072) == 0) {
            lVar5 = lVar;
            i13 |= interfaceC3901qJ.G(lVar5) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        } else {
            lVar5 = lVar;
        }
        if ((i11 & 24576) == 0) {
            lVar6 = lVar2;
            i13 |= interfaceC3901qJ.G(lVar6) ? 16384 : 8192;
        } else {
            lVar6 = lVar2;
        }
        if ((196608 & i11) == 0) {
            pVar4 = pVar2;
            i13 |= interfaceC3901qJ.G(pVar4) ? WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT : WXMediaMessage.THUMB_LENGTH_LIMIT;
        } else {
            pVar4 = pVar2;
        }
        if ((1572864 & i11) == 0) {
            aVar2 = aVar;
            i13 |= interfaceC3901qJ.G(aVar2) ? 1048576 : 524288;
        } else {
            aVar2 = aVar;
        }
        if ((i11 & 12582912) == 0) {
            i13 |= interfaceC3901qJ.G(lVar3) ? 8388608 : 4194304;
        }
        if ((i11 & 100663296) == 0) {
            i13 |= interfaceC3901qJ.G(lVar4) ? 67108864 : 33554432;
        }
        if (interfaceC3901qJ.q((i13 & 38347923) != 38347922, i13 & 1)) {
            o4.m mVar4 = i15 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(-770778297, i13, -1, "nl.kruidvat.customer.app.ui.wishlist.WishList (WishlistScreen.kt:246)");
            }
            final z0 z0VarC = c1.c(0, 0, interfaceC3901qJ, 0, 3);
            boolean zG = ((458752 & i13) == 131072) | interfaceC3901qJ.G(list) | interfaceC3901qJ.X(z0VarC) | ((i13 & 7168) == 2048) | ((i13 & 896) == 256) | ((57344 & i13) == 16384) | ((3670016 & i13) == 1048576) | ((29360128 & i13) == 8388608) | ((234881024 & i13) == 67108864);
            Object objE = interfaceC3901qJ.E();
            if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                final z30.l<? super OrderWarning, l30.j0> lVar7 = lVar6;
                final z30.p<? super Product, ? super Integer, l30.j0> pVar5 = pVar4;
                i14 = i13;
                final z30.l<? super CartUpdate, l30.j0> lVar8 = lVar5;
                final z30.a<l30.j0> aVar3 = aVar2;
                z30.l lVar9 = new z30.l() { // from class: he0.t
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return l0.z(list, z0VarC, pVar5, lVar8, pVar3, lVar7, aVar3, lVar3, lVar4, (v2.r0) obj);
                    }
                };
                interfaceC3901qJ.w(lVar9);
                objE = lVar9;
            } else {
                i14 = i13;
            }
            interfaceC3901q2 = interfaceC3901qJ;
            o4.m mVar5 = mVar4;
            v2.e.d(mVar5, z0VarC, null, false, null, null, null, false, null, (z30.l) objE, interfaceC3901q2, i14 & 14, 508);
            if (C3804c0.m()) {
                C3804c0.p();
            }
            mVar3 = mVar5;
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
            mVar3 = mVar2;
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: he0.u
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return l0.J(mVar3, list, pVar, lVar, lVar2, pVar2, aVar, lVar3, lVar4, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 z(final List list, final z0 z0Var, final z30.p pVar, final z30.l lVar, final z30.p pVar2, final z30.l lVar2, final z30.a aVar, final z30.l lVar3, final z30.l lVar4, v2.r0 LazyColumn) {
        kotlin.jvm.internal.s.i(LazyColumn, "$this$LazyColumn");
        v2.r0.g(LazyColumn, null, null, h4.m.c(-477836516, true, new z30.q() { // from class: he0.v
            @Override // z30.q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return l0.A(list, (v2.f) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
            }
        }), 3, null);
        v2.r0.i(LazyColumn, list.size(), null, null, h4.m.c(-2002988187, true, new z30.r() { // from class: he0.w
            @Override // z30.r
            public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                return l0.B(list, z0Var, pVar, lVar, pVar2, lVar2, aVar, lVar3, lVar4, (v2.f) obj, ((Integer) obj2).intValue(), (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
            }
        }), 6, null);
        return l30.j0.f45804a;
    }
}
