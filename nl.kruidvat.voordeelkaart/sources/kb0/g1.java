package kb0;

import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.ovolab.asw.consumer2.network.model.order.OrderEntry;
import com.ovolab.asw.consumer2.network.model.product.Product;
import ib0.KVOnlineOrderEntryUiModel;
import java.util.List;
import kotlin.C1437r;
import kotlin.C3804c0;
import kotlin.C3905q3;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import lb0.KVOrderEntriesUiModel;
import sb0.n6;
import t2.e3;
import x5.TextStyle;

/* JADX INFO: compiled from: OrderItemsComposable.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u0099\u0001\u0010\u0012\u001a\u00020\r2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001aÇ\u0001\u0010\u001d\u001a\u00020\r2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0018\u001a\u0004\u0018\u00010\u00162\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0007¢\u0006\u0004\b\u001d\u0010\u001e\u001a%\u0010 \u001a\u00020\r2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0016H\u0007¢\u0006\u0004\b \u0010!¨\u0006\""}, d2 = {"Lo4/m;", "modifier", "", "hasMultipleSeller", "showTitle", "showSellerTooltip", "Lx5/b4;", "titleStyle", "Ll6/i;", "sellerPadding", "Llb0/f;", "entries", "Lkotlin/Function0;", "Ll30/j0;", "onProductsList", "onContactSeller", "onReturnProduct", "onSellerInfo", "m", "(Lo4/m;ZZZLx5/b4;FLlb0/f;Lz30/a;Lz30/a;Lz30/a;Lz30/a;Lz3/q;III)V", "", "Lib0/j;", "", OTUXParamsKeys.OT_UX_TITLE, "seller", "Lsb0/n6;", "type", "Led0/i;", "consignmentStatus", "l", "(Lo4/m;ZZZLx5/b4;FLjava/util/List;Ljava/lang/String;Ljava/lang/String;Lsb0/n6;Led0/i;Lz30/a;Lz30/a;Lz30/a;Lz30/a;Lz3/q;III)V", "imageUrl", "x", "(Lo4/m;Ljava/lang/String;Lz3/q;II)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class g1 {

    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements z30.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f43542a = new a();

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void invoke(KVOnlineOrderEntryUiModel kVOnlineOrderEntryUiModel) {
            return null;
        }
    }

    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b implements z30.l<Integer, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z30.l f43543a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ List f43544b;

        public b(z30.l lVar, List list) {
            this.f43543a = lVar;
            this.f43544b = list;
        }

        public final Object a(int i11) {
            return this.f43543a.invoke(this.f43544b.get(i11));
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return a(num.intValue());
        }
    }

    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class c implements z30.r<v2.f, Integer, InterfaceC3901q, Integer, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f43545a;

        public c(List list) {
            this.f43545a = list;
        }

        public final void a(v2.f fVar, int i11, InterfaceC3901q interfaceC3901q, int i12) {
            int i13;
            Product product;
            if ((i12 & 6) == 0) {
                i13 = (interfaceC3901q.X(fVar) ? 4 : 2) | i12;
            } else {
                i13 = i12;
            }
            if ((i12 & 48) == 0) {
                i13 |= interfaceC3901q.d(i11) ? 32 : 16;
            }
            if (!interfaceC3901q.q((i13 & 147) != 146, i13 & 1)) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(802480018, i13, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:178)");
            }
            KVOnlineOrderEntryUiModel kVOnlineOrderEntryUiModel = (KVOnlineOrderEntryUiModel) this.f43545a.get(i11);
            interfaceC3901q.Y(-947587411);
            o4.m mVarR = e3.r(o4.m.INSTANCE, 0.0f, 0.0f, l6.i.j(8), 0.0f, 11, null);
            OrderEntry entry = kVOnlineOrderEntryUiModel.getEntry();
            g1.x(mVarR, (entry == null || (product = entry.getProduct()) == null) ? null : C1437r.a(product), interfaceC3901q, 6, 0);
            interfaceC3901q.R();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }

        @Override // z30.r
        public /* bridge */ /* synthetic */ l30.j0 f(v2.f fVar, Integer num, InterfaceC3901q interfaceC3901q, Integer num2) {
            a(fVar, num.intValue(), interfaceC3901q, num2.intValue());
            return l30.j0.f45804a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x0b1a  */
    /* JADX WARN: Removed duplicated region for block: B:353:0x0b37  */
    /* JADX WARN: Removed duplicated region for block: B:356:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x012c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void l(o4.m r107, boolean r108, boolean r109, boolean r110, x5.TextStyle r111, float r112, final java.util.List<ib0.KVOnlineOrderEntryUiModel> r113, final java.lang.String r114, final java.lang.String r115, final sb0.n6 r116, final ed0.i r117, z30.a<l30.j0> r118, z30.a<l30.j0> r119, z30.a<l30.j0> r120, z30.a<l30.j0> r121, kotlin.InterfaceC3901q r122, final int r123, final int r124, final int r125) {
        /*
            Method dump skipped, instruction units count: 2899
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kb0.g1.l(o4.m, boolean, boolean, boolean, x5.b4, float, java.util.List, java.lang.String, java.lang.String, sb0.n6, ed0.i, z30.a, z30.a, z30.a, z30.a, z3.q, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:182:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0120  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m(o4.m r58, boolean r59, boolean r60, boolean r61, x5.TextStyle r62, float r63, final lb0.KVOrderEntriesUiModel r64, z30.a<l30.j0> r65, z30.a<l30.j0> r66, z30.a<l30.j0> r67, z30.a<l30.j0> r68, kotlin.InterfaceC3901q r69, final int r70, final int r71, final int r72) {
        /*
            Method dump skipped, instruction units count: 747
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kb0.g1.m(o4.m, boolean, boolean, boolean, x5.b4, float, lb0.f, z30.a, z30.a, z30.a, z30.a, z3.q, int, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 n() {
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 o(o4.m mVar, boolean z11, boolean z12, boolean z13, TextStyle textStyle, float f11, KVOrderEntriesUiModel kVOrderEntriesUiModel, z30.a aVar, z30.a aVar2, z30.a aVar3, z30.a aVar4, int i11, int i12, int i13, InterfaceC3901q interfaceC3901q, int i14) {
        m(mVar, z11, z12, z13, textStyle, f11, kVOrderEntriesUiModel, aVar, aVar2, aVar3, aVar4, interfaceC3901q, C3905q3.a(i11 | 1), C3905q3.a(i12), i13);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 p() {
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 q(z30.a aVar) {
        aVar.invoke();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 r(z30.a aVar) {
        if (aVar != null) {
            aVar.invoke();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 s(List list, v2.r0 LazyRow) {
        kotlin.jvm.internal.s.i(LazyRow, "$this$LazyRow");
        j jVar = j.f43557a;
        v2.r0.g(LazyRow, null, null, jVar.d(), 3, null);
        LazyRow.c(list.size(), null, new b(a.f43542a, list), h4.m.c(802480018, true, new c(list)));
        v2.r0.g(LazyRow, null, null, jVar.c(), 3, null);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 t(z30.a aVar) {
        if (aVar != null) {
            aVar.invoke();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 u(z30.a aVar) {
        if (aVar != null) {
            aVar.invoke();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 v(z30.a aVar) {
        if (aVar != null) {
            aVar.invoke();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 w(o4.m mVar, boolean z11, boolean z12, boolean z13, TextStyle textStyle, float f11, List list, String str, String str2, n6 n6Var, ed0.i iVar, z30.a aVar, z30.a aVar2, z30.a aVar3, z30.a aVar4, int i11, int i12, int i13, InterfaceC3901q interfaceC3901q, int i14) {
        l(mVar, z11, z12, z13, textStyle, f11, list, str, str2, n6Var, iVar, aVar, aVar2, aVar3, aVar4, interfaceC3901q, C3905q3.a(i11 | 1), C3905q3.a(i12), i13);
        return l30.j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:54:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void x(o4.m r21, java.lang.String r22, kotlin.InterfaceC3901q r23, final int r24, final int r25) {
        /*
            Method dump skipped, instruction units count: 320
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kb0.g1.x(o4.m, java.lang.String, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 y(o4.m mVar, String str, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        x(mVar, str, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }
}
