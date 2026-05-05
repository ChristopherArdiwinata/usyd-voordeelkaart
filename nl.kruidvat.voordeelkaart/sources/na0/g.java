package na0;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.network.ResponseApi;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import na0.f;

/* JADX INFO: compiled from: CartRepository.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001aC\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0004\"\u0004\b\u0000\u0010\u0000*$\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u000e\b\u0001\u0012\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00020\u0001j\b\u0012\u0004\u0012\u00028\u0000`\u0003H\u0003¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001f\u0010\b\u001a\u0004\u0018\u00010\u0007\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0004\b\b\u0010\t\u001a\u0013\u0010\f\u001a\u00020\u000b*\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"T", "Lcom/ovolab/asw/consumer2/network/network/ResponseApi;", "Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/network/ApiResponse;", "Lna0/f$c;", "d", "(Lcom/ovolab/asw/consumer2/network/network/ResponseApi;)Lna0/f$c;", "", "b", "(Lna0/f$c;)Ljava/lang/String;", "Lcom/ovolab/asw/consumer2/network/model/cart/Cart;", "", "c", "(Lcom/ovolab/asw/consumer2/network/model/cart/Cart;)Z", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class g {
    public static final <T> String b(f.c<? extends T> cVar) {
        kotlin.jvm.internal.s.i(cVar, "<this>");
        if (cVar instanceof f.c.b) {
            return null;
        }
        if (cVar instanceof f.c.a.C0792c) {
            return ((f.c.a.C0792c) cVar).b().getFormattedErrorBody();
        }
        if (!(cVar instanceof f.c.a.b)) {
            if (cVar instanceof f.c.a.C0791a) {
                return "No product bundle";
            }
            throw new NoWhenBranchMatchedException();
        }
        Throwable thB = ((f.c.a.b) cVar).b();
        if (thB != null) {
            return thB.getMessage();
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0069 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0060 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[LOOP:0: B:15:0x0026->B:43:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean c(com.ovolab.asw.consumer2.network.model.cart.Cart r5) {
        /*
            if (r5 == 0) goto L7
            java.lang.String r0 = r5.getCartType()
            goto L8
        L7:
            r0 = 0
        L8:
            java.lang.String r1 = "DIGITAL"
            boolean r0 = kotlin.jvm.internal.s.e(r0, r1)
            r1 = 1
            if (r0 != 0) goto L6a
            r0 = 0
            if (r5 == 0) goto L65
            java.util.List r5 = r5.getEntries()
            if (r5 == 0) goto L65
            boolean r2 = r5.isEmpty()
            if (r2 == 0) goto L22
        L20:
            r5 = r1
            goto L61
        L22:
            java.util.Iterator r5 = r5.iterator()
        L26:
            boolean r2 = r5.hasNext()
            if (r2 == 0) goto L20
            java.lang.Object r2 = r5.next()
            com.ovolab.asw.consumer2.network.model.order.OrderEntry r2 = (com.ovolab.asw.consumer2.network.model.order.OrderEntry) r2
            com.ovolab.asw.consumer2.network.model.product.Product r3 = r2.getProduct()
            if (r3 == 0) goto L43
            java.lang.Boolean r3 = r3.getMarketplaceProduct()
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            boolean r3 = kotlin.jvm.internal.s.e(r3, r4)
            goto L44
        L43:
            r3 = r0
        L44:
            if (r3 != 0) goto L5d
            com.ovolab.asw.consumer2.network.model.product.Product r2 = r2.getProduct()
            if (r2 == 0) goto L57
            java.lang.Boolean r2 = r2.getDigitalProduct()
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            boolean r2 = kotlin.jvm.internal.s.e(r2, r3)
            goto L58
        L57:
            r2 = r0
        L58:
            if (r2 == 0) goto L5b
            goto L5d
        L5b:
            r2 = r0
            goto L5e
        L5d:
            r2 = r1
        L5e:
            if (r2 != 0) goto L26
            r5 = r0
        L61:
            if (r5 != r1) goto L65
            r5 = r1
            goto L66
        L65:
            r5 = r0
        L66:
            if (r5 == 0) goto L69
            goto L6a
        L69:
            return r0
        L6a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: na0.g.c(com.ovolab.asw.consumer2.network.model.cart.Cart):boolean");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T> f.c<T> d(ResponseApi<? extends T, ? extends gk0.y<? extends T>> responseApi) {
        return responseApi.isSuccessful() ? new f.c.b(responseApi.getBody()) : new f.c.a.C0792c(responseApi);
    }
}
