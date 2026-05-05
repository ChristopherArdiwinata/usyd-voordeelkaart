package cc0;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.product.Product;
import com.ovolab.aswgandalf.model.GandalfAdditionalInformation;
import da0.CartUpdate;
import da0.OrderWarning;
import da0.QuantityUpdate;
import da0.b;
import g80.c;
import ie0.ProductUiState;
import java.util.List;
import kotlin.C3804c0;
import kotlin.C3873m;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import l30.j0;
import n2.v2;
import n5.g;
import t2.e3;
import t2.f0;
import t2.x3;
import zb0.DigitalSavingsPointsState;
import zb0.DigitalSavingsProductDetailsState;
import zb0.DigitalSavingsWarningDialogInfo;

/* JADX INFO: compiled from: DigitalSavingsProductsList.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0083\u0001\u0010\u0016\u001a\u00020\u00122\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u001a\u0010\u0013\u001a\u0016\u0012\u0004\u0012\u00020\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0012\u0004\u0012\u00020\u00120\u000f2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u0014H\u0007¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u001b²\u0006\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u00188\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u001a\u001a\u00020\r8\n@\nX\u008a\u008e\u0002"}, d2 = {"Lo4/m;", "modifier", "", "Lie0/e0;", "products", "Lcom/ovolab/aswgandalf/model/GandalfProductsAdditionalInformation;", "productsDigitalSavingsInfo", "Lzb0/u1;", "productsDetails", "Lzb0/t1;", "points", "Lzb0/o2;", "warningDialogInfo", "", "isScrolling", "Lkotlin/Function2;", "Lda0/f;", "Lcom/ovolab/aswgandalf/model/GandalfAdditionalInformation;", "Ll30/j0;", "onUpdateCart", "Lkotlin/Function0;", "onClearErrors", "h", "(Lo4/m;Ljava/util/List;Ljava/util/List;Lzb0/u1;Lzb0/t1;Lzb0/o2;ZLz30/p;Lz30/a;Lz3/q;II)V", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "showAPDDialog", "showWarningDialog", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class r {
    /* JADX WARN: Removed duplicated region for block: B:119:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0261 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void h(o4.m r40, final java.util.List<ie0.ProductUiState> r41, final java.util.List<com.ovolab.aswgandalf.model.GandalfProductsAdditionalInformation> r42, final zb0.DigitalSavingsProductDetailsState r43, final zb0.DigitalSavingsPointsState r44, final zb0.DigitalSavingsWarningDialogInfo r45, final boolean r46, final z30.p<? super da0.CartUpdate, ? super com.ovolab.aswgandalf.model.GandalfAdditionalInformation, l30.j0> r47, final z30.a<l30.j0> r48, kotlin.InterfaceC3901q r49, final int r50, final int r51) {
        /*
            Method dump skipped, instruction units count: 935
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cc0.r.h(o4.m, java.util.List, java.util.List, zb0.u1, zb0.t1, zb0.o2, boolean, z30.p, z30.a, z3.q, int, int):void");
    }

    private static final Product i(InterfaceC3848i2<Product> interfaceC3848i2) {
        return interfaceC3848i2.getValue();
    }

    private static final void j(InterfaceC3848i2<Product> interfaceC3848i2, Product product) {
        interfaceC3848i2.setValue(product);
    }

    private static final boolean k(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    private static final void l(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 m(z30.p pVar, ProductUiState productUiState, int i11, GandalfAdditionalInformation gandalfAdditionalInformation, QuantityUpdate it) {
        s.i(it, "it");
        pVar.invoke(new CartUpdate(productUiState.getProduct(), Integer.valueOf(i11), c.j.f31504b, it), gandalfAdditionalInformation);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 n(InterfaceC3848i2 interfaceC3848i2, OrderWarning it) {
        s.i(it, "it");
        l(interfaceC3848i2, true);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 o(InterfaceC3848i2 interfaceC3848i2, Product it) {
        s.i(it, "it");
        j(interfaceC3848i2, it);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 p(z30.a aVar, InterfaceC3848i2 interfaceC3848i2) {
        aVar.invoke();
        l(interfaceC3848i2, false);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 q(InterfaceC3848i2 interfaceC3848i2) {
        j(interfaceC3848i2, null);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 r(b.TextBottomSheetItem textBottomSheetItem, b.TextBottomSheetItem textBottomSheetItem2, o4.m mod, z30.a aVar, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        s.i(mod, "mod");
        if ((i11 & 6) == 0) {
            i12 = i11 | (interfaceC3901q.X(mod) ? 4 : 2);
        } else {
            i12 = i11;
        }
        if (interfaceC3901q.q((i12 & 131) != 130, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(768168556, i12, -1, "nl.kruidvat.customer.app.ui.digital_saving.redeem.DigitalSavingsProductsList.<anonymous>.<anonymous> (DigitalSavingsProductsList.kt:100)");
            }
            float f11 = 16;
            o4.m mVarI = v2.i(e3.p(e3.r(x3.h(mod, 0.0f, 1, null), 0.0f, l6.i.j(f11), 0.0f, l6.i.j(8), 5, null), l6.i.j(f11), 0.0f, 2, null), v2.d(0, interfaceC3901q, 0, 1), false, null, false, 14, null);
            InterfaceC2455v0 interfaceC2455v0A = f0.a(t2.j.f70622a.k(), o4.e.INSTANCE.k(), interfaceC3901q, 0);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            o4.m mVarE = o4.k.e(interfaceC3901q, mVarI);
            g.Companion companion = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion.b();
            if (interfaceC3901q.l() == null) {
                C3873m.d();
            }
            interfaceC3901q.J();
            if (interfaceC3901q.getInserting()) {
                interfaceC3901q.M(aVarB);
            } else {
                interfaceC3901q.u();
            }
            InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901q);
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion.c());
            C3970z5.g(interfaceC3901qC, companion.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion.e());
            t2.j0 j0Var = t2.j0.f70646a;
            bd0.m.y(textBottomSheetItem, interfaceC3901q, 0);
            bd0.m.y(textBottomSheetItem2, interfaceC3901q, 0);
            interfaceC3901q.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 s(o4.m mVar, List list, List list2, DigitalSavingsProductDetailsState digitalSavingsProductDetailsState, DigitalSavingsPointsState digitalSavingsPointsState, DigitalSavingsWarningDialogInfo digitalSavingsWarningDialogInfo, boolean z11, z30.p pVar, z30.a aVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        h(mVar, list, list2, digitalSavingsProductDetailsState, digitalSavingsPointsState, digitalSavingsWarningDialogInfo, z11, pVar, aVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }
}
