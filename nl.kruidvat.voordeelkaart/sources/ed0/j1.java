package ed0;

import b6.FontWeight;
import c6.TextFieldValue;
import com.adjust.sdk.Constants;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.contact.ContactReason;
import ib0.MarketplaceSellerInfoUiModel;
import java.util.Iterator;
import java.util.List;
import kotlin.C3126q1;
import kotlin.C3410n;
import kotlin.C3423nc;
import kotlin.C3804c0;
import kotlin.C3873m;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2414l;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import n5.g;
import o4.e;
import o4.m;
import x5.TextStyle;

/* JADX INFO: compiled from: OrderDetailsContactSellerComposable.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\u001ak\u0010\u0010\u001a\u00020\f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0018\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a)\u0010\u0014\u001a\u00020\f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u001a²\u0006\u0010\u0010\u0016\u001a\u0004\u0018\u00010\t8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0017\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0019\u001a\u00020\u00188\n@\nX\u008a\u008e\u0002"}, d2 = {"Lo4/m;", "modifier", "", "orderNumber", "", "sellerContacted", "Lib0/l;", "store", "", "Lcom/ovolab/asw/consumer2/network/model/contact/ContactReason;", "reasons", "Lkotlin/Function2;", "Ll30/j0;", "onSelectReason", "Lkotlin/Function0;", "onClose", "k", "(Lo4/m;Ljava/lang/String;ZLib0/l;Ljava/util/List;Lz30/p;Lz30/a;Lz3/q;II)V", "imageUrl", "name", "A", "(Lo4/m;Ljava/lang/String;Ljava/lang/String;Lz3/q;II)V", "selectedReason", "expanded", "Lc6/t0;", "text", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class j1 {

    /* JADX INFO: compiled from: OrderDetailsContactSellerComposable.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.orders.OrderDetailsContactSellerComposableKt$OrderDetailsContactSellerComposable$2$2$1", f = "OrderDetailsContactSellerComposable.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f25738a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ List<ContactReason> f25739b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<ContactReason> f25740c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(List<ContactReason> list, InterfaceC3848i2<ContactReason> interfaceC3848i2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f25739b = list;
            this.f25740c = interfaceC3848i2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f25739b, this.f25740c, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f25738a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            j1.u(this.f25740c, (ContactReason) kotlin.collections.u.u0(this.f25739b));
            return l30.j0.f45804a;
        }
    }

    public static final void A(o4.m mVar, final String imageUrl, final String name, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        o4.m mVar2;
        int i13;
        InterfaceC3901q interfaceC3901q2;
        final o4.m mVar3;
        kotlin.jvm.internal.s.i(imageUrl, "imageUrl");
        kotlin.jvm.internal.s.i(name, "name");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-958155216);
        int i14 = i12 & 1;
        if (i14 != 0) {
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
            i13 |= interfaceC3901qJ.X(imageUrl) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.X(name) ? 256 : 128;
        }
        int i15 = i13;
        if (interfaceC3901qJ.q((i15 & 147) != 146, i15 & 1)) {
            o4.m mVar4 = i14 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(-958155216, i15, -1, "nl.kruidvat.customer.app.ui.orders.PartnerBannerComposable (OrderDetailsContactSellerComposable.kt:338)");
            }
            o4.m mVarC = n2.j.c(mVar4, ce0.a.D0(), b3.g.c(l6.i.j(8)));
            e.Companion companion = o4.e.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0I = t2.s.i(companion.o(), false);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = o4.k.e(interfaceC3901qJ, mVarC);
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0I, companion2.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion2.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion2.c());
            C3970z5.g(interfaceC3901qC, companion2.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion2.e());
            t2.y yVar = t2.y.f70889a;
            m.Companion companion3 = o4.m.INSTANCE;
            float f11 = 16;
            o4.m mVarN = t2.e3.n(companion3, l6.i.j(f11));
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(t2.j.f70622a.k(), companion.k(), interfaceC3901qJ, 0);
            int iHashCode2 = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T2 = interfaceC3901qJ.t();
            o4.m mVarE2 = o4.k.e(interfaceC3901qJ, mVarN);
            z30.a<n5.g> aVarB2 = companion2.b();
            if (interfaceC3901qJ.l() == null) {
                C3873m.d();
            }
            interfaceC3901qJ.J();
            if (interfaceC3901qJ.getInserting()) {
                interfaceC3901qJ.M(aVarB2);
            } else {
                interfaceC3901qJ.u();
            }
            InterfaceC3901q interfaceC3901qC2 = C3970z5.c(interfaceC3901qJ);
            C3970z5.i(interfaceC3901qC2, interfaceC2455v0A, companion2.d());
            C3970z5.i(interfaceC3901qC2, interfaceC3888o0T2, companion2.f());
            C3970z5.d(interfaceC3901qC2, Integer.valueOf(iHashCode2), companion2.c());
            C3970z5.g(interfaceC3901qC2, companion2.a());
            C3970z5.i(interfaceC3901qC2, mVarE2, companion2.e());
            t2.j0 j0Var = t2.j0.f70646a;
            C3126q1.b(imageUrl, t2.x3.i(companion3, l6.i.j(40)), null, null, InterfaceC2414l.INSTANCE.c(), "logo", null, interfaceC3901qJ, ((i15 >> 3) & 14) | 221232, 76);
            interfaceC3901q2 = interfaceC3901qJ;
            o4.m mVar5 = mVar4;
            C3423nc.o(name, t2.e3.r(companion3, 0.0f, l6.i.j(f11), 0.0f, 0.0f, 13, null), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), l6.x.g(16), new FontWeight(700), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(20), null, null, null, 0, 0, null, 16646104, null), interfaceC3901q2, ((i15 >> 6) & 14) | 48, 0, 131068);
            interfaceC3901q2.y();
            interfaceC3901q2.y();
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
            interfaceC3878m4M.a(new z30.p() { // from class: ed0.g1
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return j1.B(mVar3, imageUrl, name, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 B(o4.m mVar, String str, String str2, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        A(mVar, str, str2, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0adc  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0ae9  */
    /* JADX WARN: Removed duplicated region for block: B:165:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00cc  */
    /* JADX WARN: Type inference failed for: r10v41 */
    /* JADX WARN: Type inference failed for: r10v42 */
    /* JADX WARN: Type inference failed for: r10v45 */
    /* JADX WARN: Type inference failed for: r18v5 */
    /* JADX WARN: Type inference failed for: r18v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r18v7 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9, types: [boolean, int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void k(o4.m r115, final java.lang.String r116, final boolean r117, ib0.MarketplaceSellerInfoUiModel r118, final java.util.List<com.ovolab.asw.consumer2.network.model.contact.ContactReason> r119, final z30.p<? super java.lang.String, ? super java.lang.String, l30.j0> r120, final z30.a<l30.j0> r121, kotlin.InterfaceC3901q r122, final int r123, final int r124) {
        /*
            Method dump skipped, instruction units count: 2812
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ed0.j1.k(o4.m, java.lang.String, boolean, ib0.l, java.util.List, z30.p, z30.a, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 l(InterfaceC3848i2 interfaceC3848i2) {
        w(interfaceC3848i2, true);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 m(InterfaceC3848i2 interfaceC3848i2) {
        w(interfaceC3848i2, false);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 n(List list, final InterfaceC3848i2 interfaceC3848i2, final InterfaceC3848i2 interfaceC3848i22, t2.i0 DropdownMenu, InterfaceC3901q interfaceC3901q, int i11) {
        InterfaceC3901q interfaceC3901q2 = interfaceC3901q;
        kotlin.jvm.internal.s.i(DropdownMenu, "$this$DropdownMenu");
        if (interfaceC3901q2.q((i11 & 17) != 16, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(477126773, i11, -1, "nl.kruidvat.customer.app.ui.orders.OrderDetailsContactSellerComposable.<anonymous>.<anonymous>.<anonymous> (OrderDetailsContactSellerComposable.kt:229)");
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                final ContactReason contactReason = (ContactReason) it.next();
                o4.m mVarH = t2.x3.h(o4.m.INSTANCE, 0.0f, 1, null);
                h4.f fVarE = h4.m.e(1370332888, true, new z30.p() { // from class: ed0.h1
                    @Override // z30.p
                    public final Object invoke(Object obj, Object obj2) {
                        return j1.o(contactReason, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                    }
                }, interfaceC3901q2, 54);
                boolean zG = interfaceC3901q2.G(contactReason);
                Object objE = interfaceC3901q2.E();
                if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                    objE = new z30.a() { // from class: ed0.i1
                        @Override // z30.a
                        public final Object invoke() {
                            return j1.p(contactReason, interfaceC3848i2, interfaceC3848i22);
                        }
                    };
                    interfaceC3901q2.w(objE);
                }
                C3410n.e(fVarE, (z30.a) objE, mVarH, null, c.f25530a.c(), false, null, null, null, interfaceC3901q2, 24966, 488);
                interfaceC3901q2 = interfaceC3901q;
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
    public static final l30.j0 o(ContactReason contactReason, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1370332888, i11, -1, "nl.kruidvat.customer.app.ui.orders.OrderDetailsContactSellerComposable.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (OrderDetailsContactSellerComposable.kt:236)");
            }
            String label = contactReason.getLabel();
            if (label == null) {
                label = "";
            }
            long jG = l6.x.g(16);
            long jG2 = l6.x.g(20);
            String str = label;
            C3423nc.o(str, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), jG, new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, jG2, null, null, null, 0, 0, null, 16646104, null), interfaceC3901q, 0, 0, 131070);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 p(ContactReason contactReason, InterfaceC3848i2 interfaceC3848i2, InterfaceC3848i2 interfaceC3848i22) {
        u(interfaceC3848i2, contactReason);
        w(interfaceC3848i22, false);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 q(kotlin.g3 KeyboardActions) {
        kotlin.jvm.internal.s.i(KeyboardActions, "$this$KeyboardActions");
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 r(InterfaceC3848i2 interfaceC3848i2, TextFieldValue it) {
        kotlin.jvm.internal.s.i(it, "it");
        y(interfaceC3848i2, it);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 s(InterfaceC3848i2 interfaceC3848i2, z30.p pVar, InterfaceC3848i2 interfaceC3848i22) {
        ContactReason contactReasonT = t(interfaceC3848i2);
        if (contactReasonT != null) {
            String label = contactReasonT.getLabel();
            if (label == null) {
                label = "";
            }
            pVar.invoke(label, x(interfaceC3848i22).l());
        }
        return l30.j0.f45804a;
    }

    private static final ContactReason t(InterfaceC3848i2<ContactReason> interfaceC3848i2) {
        return interfaceC3848i2.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u(InterfaceC3848i2<ContactReason> interfaceC3848i2, ContactReason contactReason) {
        interfaceC3848i2.setValue(contactReason);
    }

    private static final boolean v(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    private static final void w(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    private static final TextFieldValue x(InterfaceC3848i2<TextFieldValue> interfaceC3848i2) {
        return interfaceC3848i2.getValue();
    }

    private static final void y(InterfaceC3848i2<TextFieldValue> interfaceC3848i2, TextFieldValue textFieldValue) {
        interfaceC3848i2.setValue(textFieldValue);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 z(o4.m mVar, String str, boolean z11, MarketplaceSellerInfoUiModel marketplaceSellerInfoUiModel, List list, z30.p pVar, z30.a aVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        k(mVar, str, z11, marketplaceSellerInfoUiModel, list, pVar, aVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }
}
