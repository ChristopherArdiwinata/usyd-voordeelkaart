package ke0;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.cart.Cart;
import com.ovolab.asw.consumer2.network.model.cart.CartModification;
import com.ovolab.asw.consumer2.network.model.product.Product;
import com.ovolab.asw.consumer2.network.model.product.Stock;
import com.ovolab.asw.consumer2.network.network.ResponseApi;
import com.ovolab.asw.consumer2.network.network.controller.CartController;
import f40.g;
import f40.k;
import f70.b2;
import f70.e1;
import f70.o0;
import f70.p0;
import gk0.y;
import ke0.d;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;
import nl.kruidvat.customer.app.core.KVApp;
import z30.l;
import z30.p;

/* JADX INFO: compiled from: CartUpdater.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \b2\u00020\u0001:\u0001\u0019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\b\u001a\u00020\u00062\u0014\u0010\u0007\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ=\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00060\u00042\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\u000f\u0010\u0010JM\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00112\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00060\u00042\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u00132\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00060\u0013¢\u0006\u0004\b\u0016\u0010\u0017R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001e\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\"\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010%\u001a\u00020#8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b \u0010$¨\u0006&"}, d2 = {"Lke0/d;", "", "<init>", "()V", "Lkotlin/Function1;", "Lcom/ovolab/asw/consumer2/network/model/cart/Cart;", "Ll30/j0;", "onLoaded", "d", "(Lz30/l;)V", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "product", "", "onProgress", "onAdded", "e", "(Lcom/ovolab/asw/consumer2/network/model/product/Product;Lz30/l;Lz30/l;)V", "", "quantity", "Lkotlin/Function0;", "onUpdating", "onUpdated", "f", "(Lcom/ovolab/asw/consumer2/network/model/product/Product;ILz30/l;Lz30/a;Lz30/a;)V", "Lf70/b2;", "a", "Lf70/b2;", "cartJob", "b", "Z", "updating", "Lf70/o0;", "c", "Lf70/o0;", "scopeIO", "Lcom/ovolab/asw/consumer2/network/network/controller/CartController;", "()Lcom/ovolab/asw/consumer2/network/network/controller/CartController;", "cartController", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f44372e = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private b2 cartJob;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private boolean updating;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final o0 scopeIO = p0.a(e1.b());

    /* JADX INFO: renamed from: ke0.d$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CartUpdater.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jo\u0010\u0010\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u001a\b\u0002\u0010\u000e\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000b0\r2\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lke0/d$a;", "", "<init>", "()V", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "product", "", "numberInput", "previousQuantity", "Lkotlin/Function1;", "", "Ll30/j0;", "onAddEnable", "Lkotlin/Function2;", "onWarningMinimalStock", "onWarningMaximumStock", "d", "(Lcom/ovolab/asw/consumer2/network/model/product/Product;IILz30/l;Lz30/p;Lz30/l;)I", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ int e(Companion companion, Product product, int i11, int i12, l lVar, p pVar, l lVar2, int i13, Object obj) {
            if ((i13 & 8) != 0) {
                lVar = new l() { // from class: ke0.a
                    @Override // z30.l
                    public final Object invoke(Object obj2) {
                        return d.Companion.f(((Boolean) obj2).booleanValue());
                    }
                };
            }
            l lVar3 = lVar;
            if ((i13 & 16) != 0) {
                pVar = new p() { // from class: ke0.b
                    @Override // z30.p
                    public final Object invoke(Object obj2, Object obj3) {
                        return d.Companion.g((Product) obj2, ((Integer) obj3).intValue());
                    }
                };
            }
            p pVar2 = pVar;
            if ((i13 & 32) != 0) {
                lVar2 = new l() { // from class: ke0.c
                    @Override // z30.l
                    public final Object invoke(Object obj2) {
                        return d.Companion.h((Product) obj2);
                    }
                };
            }
            return companion.d(product, i11, i12, lVar3, pVar2, lVar2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final j0 f(boolean z11) {
            return j0.f45804a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final j0 g(Product product, int i11) {
            s.i(product, "<unused var>");
            return j0.f45804a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final j0 h(Product product) {
            s.i(product, "<unused var>");
            return j0.f45804a;
        }

        public final int d(Product product, int numberInput, int previousQuantity, l<? super Boolean, j0> onAddEnable, p<? super Product, ? super Integer, j0> onWarningMinimalStock, l<? super Product, j0> onWarningMaximumStock) {
            Long stockLevel;
            s.i(onAddEnable, "onAddEnable");
            s.i(onWarningMinimalStock, "onWarningMinimalStock");
            s.i(onWarningMaximumStock, "onWarningMaximumStock");
            if (product == null) {
                return 0;
            }
            Integer minOrderQuantity = product.getMinOrderQuantity();
            int iIntValue = minOrderQuantity != null ? minOrderQuantity.intValue() : 1;
            Integer maxOrderQuantity = product.getMaxOrderQuantity();
            int iLongValue = Integer.MAX_VALUE;
            int iIntValue2 = maxOrderQuantity != null ? maxOrderQuantity.intValue() : Integer.MAX_VALUE;
            Stock stock = product.getStock();
            if (stock != null && (stockLevel = stock.getStockLevel()) != null) {
                iLongValue = (int) stockLevel.longValue();
            }
            int iMin = Math.min(iIntValue2, iLongValue);
            if (numberInput > previousQuantity) {
                int iO = k.o(numberInput, new g(iIntValue, iMin));
                onAddEnable.invoke(Boolean.valueOf(iO < iMin));
                if (iIntValue > 1 && iO == iIntValue) {
                    onWarningMinimalStock.invoke(product, Integer.valueOf(iIntValue));
                    return iO;
                }
                if (numberInput >= iO && iO == iMin) {
                    onWarningMaximumStock.invoke(product);
                }
                return iO;
            }
            if (numberInput >= previousQuantity) {
                return k.o(numberInput, new g(iIntValue, iMin));
            }
            onAddEnable.invoke(Boolean.TRUE);
            int iF = k.f(numberInput, 0);
            if (iIntValue > 1) {
                if (iF < iIntValue) {
                    return 0;
                }
                if (iF == iIntValue) {
                    onWarningMinimalStock.invoke(product, Integer.valueOf(iIntValue));
                }
            }
            return iF;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: CartUpdater.kt */
    @f(c = "nl.kruidvat.customer.cart.CartUpdater$loadCart$1", f = "CartUpdater.kt", l = {30, 36}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class b extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f44376a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f44377b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f44378c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ l<Cart, j0> f44380e;

        /* JADX INFO: compiled from: CartUpdater.kt */
        @f(c = "nl.kruidvat.customer.cart.CartUpdater$loadCart$1$1", f = "CartUpdater.kt", l = {}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
        static final class a extends m implements p<o0, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f44381a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ l<Cart, j0> f44382b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Cart f44383c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(l<? super Cart, j0> lVar, Cart cart, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f44382b = lVar;
                this.f44383c = cart;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                return new a(this.f44382b, this.f44383c, continuation);
            }

            @Override // z30.p
            public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
                return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                q30.b.f();
                if (this.f44381a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                this.f44382b.invoke(this.f44383c);
                return j0.f45804a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(l<? super Cart, j0> lVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f44380e = lVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return d.this.new b(this.f44380e, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x007c, code lost:
        
            if (f70.i.g(r3, r5, r11) == r0) goto L19;
         */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                r11 = this;
                java.lang.Object r0 = q30.b.f()
                int r1 = r11.f44378c
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L28
                if (r1 == r3) goto L23
                if (r1 != r2) goto L1b
                java.lang.Object r0 = r11.f44377b
                com.ovolab.asw.consumer2.network.model.cart.Cart r0 = (com.ovolab.asw.consumer2.network.model.cart.Cart) r0
                java.lang.Object r0 = r11.f44376a
                com.ovolab.asw.consumer2.network.network.ResponseApi r0 = (com.ovolab.asw.consumer2.network.network.ResponseApi) r0
                l30.v.b(r12)
                r8 = r11
                goto L7f
            L1b:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r0)
                throw r12
            L23:
                l30.v.b(r12)
                r8 = r11
                goto L4b
            L28:
                l30.v.b(r12)
                ke0.d r12 = ke0.d.this
                com.ovolab.asw.consumer2.network.network.controller.CartController r4 = ke0.d.a(r12)
                nl.kruidvat.customer.app.core.KVApp$a r12 = nl.kruidvat.customer.app.core.KVApp.INSTANCE
                com.ovolab.asw.consumer2.app.ConsumerApp r12 = r12.get()
                nl.kruidvat.customer.app.core.KVApp r12 = (nl.kruidvat.customer.app.core.KVApp) r12
                boolean r6 = r12.S()
                r11.f44378c = r3
                r5 = 0
                r7 = 0
                r9 = 5
                r10 = 0
                r8 = r11
                java.lang.Object r12 = com.ovolab.asw.consumer2.network.network.controller.CartController.getCurrentCart$default(r4, r5, r6, r7, r8, r9, r10)
                if (r12 != r0) goto L4b
                goto L7e
            L4b:
                com.ovolab.asw.consumer2.network.network.ResponseApi r12 = (com.ovolab.asw.consumer2.network.network.ResponseApi) r12
                java.lang.Object r1 = r12.getBody()
                r3 = r1
                com.ovolab.asw.consumer2.network.model.cart.Cart r3 = (com.ovolab.asw.consumer2.network.model.cart.Cart) r3
                boolean r3 = r12.isSuccessful()
                r4 = 0
                if (r3 == 0) goto L5c
                goto L5d
            L5c:
                r1 = r4
            L5d:
                com.ovolab.asw.consumer2.network.model.cart.Cart r1 = (com.ovolab.asw.consumer2.network.model.cart.Cart) r1
                f70.k2 r3 = f70.e1.c()
                ke0.d$b$a r5 = new ke0.d$b$a
                z30.l<com.ovolab.asw.consumer2.network.model.cart.Cart, l30.j0> r6 = r8.f44380e
                r5.<init>(r6, r1, r4)
                java.lang.Object r12 = kotlin.coroutines.jvm.internal.l.a(r12)
                r8.f44376a = r12
                java.lang.Object r12 = kotlin.coroutines.jvm.internal.l.a(r1)
                r8.f44377b = r12
                r8.f44378c = r2
                java.lang.Object r12 = f70.i.g(r3, r5, r11)
                if (r12 != r0) goto L7f
            L7e:
                return r0
            L7f:
                l30.j0 r12 = l30.j0.f45804a
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: ke0.d.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: CartUpdater.kt */
    @f(c = "nl.kruidvat.customer.cart.CartUpdater$onAddToCart$1$1", f = "CartUpdater.kt", l = {R.styleable.AppCompatTheme_dialogCornerRadius, R.styleable.AppCompatTheme_dividerVertical}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class c extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f44384a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f44385b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f44386c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f44387d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ d f44388e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ l<Boolean, j0> f44389f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ l<Boolean, j0> f44390g;

        /* JADX INFO: compiled from: CartUpdater.kt */
        @f(c = "nl.kruidvat.customer.cart.CartUpdater$onAddToCart$1$1$1", f = "CartUpdater.kt", l = {}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
        static final class a extends m implements p<o0, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f44391a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ l<Boolean, j0> f44392b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ ResponseApi<CartModification, y<CartModification>> f44393c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ l<Boolean, j0> f44394d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ d f44395e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(l<? super Boolean, j0> lVar, ResponseApi<CartModification, y<CartModification>> responseApi, l<? super Boolean, j0> lVar2, d dVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f44392b = lVar;
                this.f44393c = responseApi;
                this.f44394d = lVar2;
                this.f44395e = dVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                return new a(this.f44392b, this.f44393c, this.f44394d, this.f44395e, continuation);
            }

            @Override // z30.p
            public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
                return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                q30.b.f();
                if (this.f44391a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                this.f44392b.invoke(kotlin.coroutines.jvm.internal.b.a(this.f44393c.isSuccessful()));
                this.f44394d.invoke(kotlin.coroutines.jvm.internal.b.a(false));
                this.f44395e.updating = false;
                return j0.f45804a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        c(String str, d dVar, l<? super Boolean, j0> lVar, l<? super Boolean, j0> lVar2, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f44387d = str;
            this.f44388e = dVar;
            this.f44389f = lVar;
            this.f44390g = lVar2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new c(this.f44387d, this.f44388e, this.f44389f, this.f44390g, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((c) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x01eb, code lost:
        
            if (f70.i.g(r0, r10, r182) == r7) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r183) {
            /*
                Method dump skipped, instruction units count: 497
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: ke0.d.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: ke0.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CartUpdater.kt */
    @f(c = "nl.kruidvat.customer.cart.CartUpdater$onUpdateCart$1$1", f = "CartUpdater.kt", l = {R.styleable.AppCompatTheme_popupMenuStyle, R.styleable.AppCompatTheme_ratingBarStyle, R.styleable.AppCompatTheme_searchViewStyle, 108, 110, R.styleable.AppCompatTheme_toolbarNavigationButtonStyle, R.styleable.AppCompatTheme_windowActionBarOverlay}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class C0629d extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f44396a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f44397b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f44398c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f44399d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ z30.a<j0> f44400e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f44401f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ d f44402g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ String f44403h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ l<Boolean, j0> f44404i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ z30.a<j0> f44405j;

        /* JADX INFO: renamed from: ke0.d$d$a */
        /* JADX INFO: compiled from: CartUpdater.kt */
        @f(c = "nl.kruidvat.customer.cart.CartUpdater$onUpdateCart$1$1$1", f = "CartUpdater.kt", l = {}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
        static final class a extends m implements p<o0, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f44406a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ l<Boolean, j0> f44407b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(l<? super Boolean, j0> lVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f44407b = lVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                return new a(this.f44407b, continuation);
            }

            @Override // z30.p
            public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
                return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                q30.b.f();
                if (this.f44406a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                this.f44407b.invoke(kotlin.coroutines.jvm.internal.b.a(true));
                return j0.f45804a;
            }
        }

        /* JADX INFO: renamed from: ke0.d$d$b */
        /* JADX INFO: compiled from: CartUpdater.kt */
        @f(c = "nl.kruidvat.customer.cart.CartUpdater$onUpdateCart$1$1$2", f = "CartUpdater.kt", l = {}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
        static final class b extends m implements p<o0, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f44408a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ z30.a<j0> f44409b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ l<Boolean, j0> f44410c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ d f44411d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            b(z30.a<j0> aVar, l<? super Boolean, j0> lVar, d dVar, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f44409b = aVar;
                this.f44410c = lVar;
                this.f44411d = dVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                return new b(this.f44409b, this.f44410c, this.f44411d, continuation);
            }

            @Override // z30.p
            public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
                return ((b) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                q30.b.f();
                if (this.f44408a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                this.f44409b.invoke();
                this.f44410c.invoke(kotlin.coroutines.jvm.internal.b.a(false));
                this.f44411d.updating = false;
                return j0.f45804a;
            }
        }

        /* JADX INFO: renamed from: ke0.d$d$c */
        /* JADX INFO: compiled from: CartUpdater.kt */
        @f(c = "nl.kruidvat.customer.cart.CartUpdater$onUpdateCart$1$1$3", f = "CartUpdater.kt", l = {}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
        static final class c extends m implements p<o0, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f44412a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ l<Boolean, j0> f44413b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ d f44414c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            c(l<? super Boolean, j0> lVar, d dVar, Continuation<? super c> continuation) {
                super(2, continuation);
                this.f44413b = lVar;
                this.f44414c = dVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                return new c(this.f44413b, this.f44414c, continuation);
            }

            @Override // z30.p
            public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
                return ((c) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                q30.b.f();
                if (this.f44412a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                this.f44413b.invoke(kotlin.coroutines.jvm.internal.b.a(false));
                this.f44414c.updating = false;
                return j0.f45804a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C0629d(z30.a<j0> aVar, int i11, d dVar, String str, l<? super Boolean, j0> lVar, z30.a<j0> aVar2, Continuation<? super C0629d> continuation) {
            super(2, continuation);
            this.f44400e = aVar;
            this.f44401f = i11;
            this.f44402g = dVar;
            this.f44403h = str;
            this.f44404i = lVar;
            this.f44405j = aVar2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new C0629d(this.f44400e, this.f44401f, this.f44402g, this.f44403h, this.f44404i, this.f44405j, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((C0629d) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:51:0x02e1, code lost:
        
            if (r0 != r7) goto L53;
         */
        /* JADX WARN: Code restructure failed: missing block: B:55:0x0306, code lost:
        
            if (r0 == r7) goto L63;
         */
        /* JADX WARN: Code restructure failed: missing block: B:59:0x0333, code lost:
        
            if (f70.i.g(r0, r3, r181) == r7) goto L63;
         */
        /* JADX WARN: Code restructure failed: missing block: B:62:0x0350, code lost:
        
            if (f70.i.g(r0, r1, r181) == r7) goto L63;
         */
        /* JADX WARN: Removed duplicated region for block: B:18:0x0074  */
        /* JADX WARN: Removed duplicated region for block: B:21:0x008f  */
        /* JADX WARN: Removed duplicated region for block: B:24:0x00b0 A[PHI: r0
          0x00b0: PHI (r0v10 java.lang.Object) = (r0v9 java.lang.Object), (r0v28 java.lang.Object) binds: [B:22:0x00ac, B:10:0x004e] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:26:0x00b9  */
        /* JADX WARN: Removed duplicated region for block: B:54:0x02e7  */
        /* JADX WARN: Removed duplicated region for block: B:61:0x0336  */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r182) throws java.lang.Exception {
            /*
                Method dump skipped, instruction units count: 874
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: ke0.d.C0629d.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CartController c() {
        return KVApp.INSTANCE.getApis().getCartController();
    }

    public final void d(l<? super Cart, j0> onLoaded) {
        s.i(onLoaded, "onLoaded");
        f70.k.d(this.scopeIO, null, null, new b(onLoaded, null), 3, null);
    }

    public final void e(Product product, l<? super Boolean, j0> onProgress, l<? super Boolean, j0> onAdded) {
        String code;
        s.i(product, "product");
        s.i(onProgress, "onProgress");
        s.i(onAdded, "onAdded");
        if (this.updating || (code = product.getCode()) == null) {
            return;
        }
        this.updating = true;
        onProgress.invoke(Boolean.TRUE);
        b2 b2Var = this.cartJob;
        if (b2Var != null) {
            b2.a.a(b2Var, null, 1, null);
        }
        this.cartJob = f70.k.d(this.scopeIO, null, null, new c(code, this, onAdded, onProgress, null), 3, null);
    }

    public final void f(Product product, int quantity, l<? super Boolean, j0> onProgress, z30.a<j0> onUpdating, z30.a<j0> onUpdated) {
        String code;
        s.i(product, "product");
        s.i(onProgress, "onProgress");
        s.i(onUpdating, "onUpdating");
        s.i(onUpdated, "onUpdated");
        if (this.updating || (code = product.getCode()) == null) {
            return;
        }
        b2 b2Var = this.cartJob;
        if (b2Var != null) {
            b2.a.a(b2Var, null, 1, null);
        }
        this.cartJob = f70.k.d(this.scopeIO, null, null, new C0629d(onUpdating, quantity, this, code, onProgress, onUpdated, null), 3, null);
    }
}
