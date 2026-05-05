package oc0;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.cart.Cart;
import com.ovolab.asw.consumer2.network.model.order.OrderEntry;
import com.ovolab.asw.consumer2.network.model.product.Product;
import i70.b0;
import i70.r0;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.a1;
import kotlin.collections.u;
import l30.j0;
import l30.s;
import l30.z;

/* JADX INFO: compiled from: ManageHomeCartUseCase.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\u0003J=\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00102\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u00122\u0016\b\u0002\u0010\u0015\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\b0\u0014¢\u0006\u0004\b\u0016\u0010\u0017JE\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u000b2\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u00122\u0016\b\u0002\u0010\u0015\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\b0\u0014¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR&\u0010\"\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b0\u001f0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R)\u0010(\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b0\u001f0#8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R \u0010+\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040)0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010!R#\u0010.\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040)0#8\u0006¢\u0006\f\n\u0004\b,\u0010%\u001a\u0004\b-\u0010'¨\u0006/"}, d2 = {"Loc0/m;", "", "<init>", "()V", "", "productCode", "", "inProgress", "Ll30/j0;", "u", "(Ljava/lang/String;Z)V", "", "newQuantity", "C", "(Ljava/lang/String;I)V", "s", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "product", "Lkotlin/Function0;", "onSuccess", "Lkotlin/Function1;", "onError", "k", "(Lcom/ovolab/asw/consumer2/network/model/product/Product;Lz30/a;Lz30/l;)V", "v", "(Lcom/ovolab/asw/consumer2/network/model/product/Product;ILz30/a;Lz30/l;)V", "Lke0/d;", "a", "Lke0/d;", "cartUpdater", "Li70/b0;", "La70/d;", "b", "Li70/b0;", "_productCartQuantities", "Li70/g;", "c", "Li70/g;", "r", "()Li70/g;", "productCartQuantities", "", "d", "_addToCartIdsInProgress", "e", "q", "addToCartIdsInProgress", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final ke0.d cartUpdater = new ke0.d();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final b0<a70.d<String, Integer>> _productCartQuantities;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final i70.g<a70.d<String, Integer>> productCartQuantities;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final b0<Set<String>> _addToCartIdsInProgress;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final i70.g<Set<String>> addToCartIdsInProgress;

    public m() {
        b0<a70.d<String, Integer>> b0VarA = r0.a(a70.a.e(kotlin.collections.r0.i()));
        this._productCartQuantities = b0VarA;
        this.productCartQuantities = i70.i.b(b0VarA);
        b0<Set<String>> b0VarA2 = r0.a(a1.d());
        this._addToCartIdsInProgress = b0VarA2;
        this.addToCartIdsInProgress = i70.i.b(b0VarA2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 A() {
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 B(m mVar, String str, z30.a aVar) {
        mVar.u(str, false);
        mVar.s();
        aVar.invoke();
        return j0.f45804a;
    }

    private final void C(String productCode, int newQuantity) {
        a70.d<String, Integer> value;
        Map mapW;
        b0<a70.d<String, Integer>> b0Var = this._productCartQuantities;
        do {
            value = b0Var.getValue();
            mapW = kotlin.collections.r0.w(value);
            if (newQuantity > 0) {
                mapW.put(productCode, Integer.valueOf(newQuantity));
            } else {
                mapW.remove(productCode);
            }
        } while (!b0Var.d(value, a70.a.e(mapW)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void l(m mVar, Product product, z30.a aVar, z30.l lVar, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            aVar = new z30.a() { // from class: oc0.f
                @Override // z30.a
                public final Object invoke() {
                    return m.m();
                }
            };
        }
        if ((i11 & 4) != 0) {
            lVar = new z30.l() { // from class: oc0.g
                @Override // z30.l
                public final Object invoke(Object obj2) {
                    return m.n((String) obj2);
                }
            };
        }
        mVar.k(product, aVar, lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 m() {
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 n(String str) {
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 o(boolean z11) {
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 p(m mVar, String str, z30.a aVar, z30.l lVar, boolean z11) {
        mVar.u(str, false);
        if (z11) {
            mVar.s();
            aVar.invoke();
        } else {
            lVar.invoke("Failed to add product to cart");
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 t(m mVar, Cart cart) {
        List<OrderEntry> entries;
        Map mapI = null;
        if (cart != null && (entries = cart.getEntries()) != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(f40.k.f(kotlin.collections.r0.e(u.y(entries, 10)), 16));
            for (OrderEntry orderEntry : entries) {
                Product product = orderEntry.getProduct();
                String code = product != null ? product.getCode() : null;
                if (code == null) {
                    code = "";
                }
                Integer quantity = orderEntry.getQuantity();
                s sVarA = z.a(code, Integer.valueOf(quantity != null ? quantity.intValue() : 0));
                linkedHashMap.put(sVarA.c(), sVarA.d());
            }
            mapI = linkedHashMap;
        }
        if (mapI == null) {
            mapI = kotlin.collections.r0.i();
        }
        mVar._productCartQuantities.setValue(a70.a.e(mapI));
        return j0.f45804a;
    }

    private final void u(String productCode, boolean inProgress) {
        Set<String> value;
        Set<String> set;
        b0<Set<String>> b0Var = this._addToCartIdsInProgress;
        do {
            value = b0Var.getValue();
            set = value;
        } while (!b0Var.d(value, inProgress ? a1.m(set, productCode) : a1.k(set, productCode)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void w(m mVar, Product product, int i11, z30.a aVar, z30.l lVar, int i12, Object obj) {
        if ((i12 & 4) != 0) {
            aVar = new z30.a() { // from class: oc0.d
                @Override // z30.a
                public final Object invoke() {
                    return m.x();
                }
            };
        }
        if ((i12 & 8) != 0) {
            lVar = new z30.l() { // from class: oc0.e
                @Override // z30.l
                public final Object invoke(Object obj2) {
                    return m.y((String) obj2);
                }
            };
        }
        mVar.v(product, i11, aVar, lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 x() {
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 y(String str) {
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 z(boolean z11) {
        return j0.f45804a;
    }

    public final void k(Product product, final z30.a<j0> onSuccess, final z30.l<? super String, j0> onError) {
        kotlin.jvm.internal.s.i(product, "product");
        kotlin.jvm.internal.s.i(onSuccess, "onSuccess");
        kotlin.jvm.internal.s.i(onError, "onError");
        final String code = product.getCode();
        if (code == null) {
            onError.invoke("Product code is null");
        } else {
            u(code, true);
            this.cartUpdater.e(product, new z30.l() { // from class: oc0.k
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return m.o(((Boolean) obj).booleanValue());
                }
            }, new z30.l() { // from class: oc0.l
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return m.p(this.f57160a, code, onSuccess, onError, ((Boolean) obj).booleanValue());
                }
            });
        }
    }

    public final i70.g<Set<String>> q() {
        return this.addToCartIdsInProgress;
    }

    public final i70.g<a70.d<String, Integer>> r() {
        return this.productCartQuantities;
    }

    public final void s() {
        this.cartUpdater.d(new z30.l() { // from class: oc0.c
            @Override // z30.l
            public final Object invoke(Object obj) {
                return m.t(this.f57156a, (Cart) obj);
            }
        });
    }

    public final void v(Product product, int newQuantity, final z30.a<j0> onSuccess, z30.l<? super String, j0> onError) {
        kotlin.jvm.internal.s.i(product, "product");
        kotlin.jvm.internal.s.i(onSuccess, "onSuccess");
        kotlin.jvm.internal.s.i(onError, "onError");
        final String code = product.getCode();
        if (code == null) {
            onError.invoke("Product code is null");
            return;
        }
        u(code, true);
        C(code, newQuantity);
        this.cartUpdater.f(product, newQuantity, new z30.l() { // from class: oc0.h
            @Override // z30.l
            public final Object invoke(Object obj) {
                return m.z(((Boolean) obj).booleanValue());
            }
        }, new z30.a() { // from class: oc0.i
            @Override // z30.a
            public final Object invoke() {
                return m.A();
            }
        }, new z30.a() { // from class: oc0.j
            @Override // z30.a
            public final Object invoke() {
                return m.B(this.f57157a, code, onSuccess);
            }
        });
    }
}
