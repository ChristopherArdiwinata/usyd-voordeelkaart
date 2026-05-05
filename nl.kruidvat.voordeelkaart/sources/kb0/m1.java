package kb0;

import b6.FontWeight;
import com.adyen.threeds2.R;
import java.util.List;
import kotlin.C3353j2;
import kotlin.C3423nc;
import kotlin.C3804c0;
import kotlin.C3873m;
import kotlin.C3905q3;
import kotlin.C3941v4;
import kotlin.C3970z5;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3834g2;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import lb0.KVOrderStepUiModel;
import n5.g;
import o4.e;
import o4.m;
import t2.e3;
import t2.j;
import v4.h4;
import x5.TextStyle;

/* JADX INFO: compiled from: OrderStepsComposable.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\u001a'\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001aI\u0010\u000f\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00050\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0012²\u0006\u000e\u0010\u0011\u001a\u00020\r8\n@\nX\u008a\u008e\u0002"}, d2 = {"Lo4/m;", "modifier", "", "Llb0/h;", "steps", "Ll30/j0;", "f", "(Lo4/m;Ljava/util/List;Lz3/q;II)V", "step", "", "applyTopPadding", "isLastItem", "Lkotlin/Function1;", "", "onLastItemHeight", "l", "(Lo4/m;Llb0/h;ZZLz30/l;Lz3/q;II)V", "lastItemHeight", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class m1 {

    /* JADX INFO: compiled from: OrderStepsComposable.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f43622a;

        static {
            int[] iArr = new int[lb0.a.values().length];
            try {
                iArr[lb0.a.TP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[lb0.a.FP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[lb0.a.DIGITAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f43622a = iArr;
        }
    }

    public static final void f(o4.m mVar, final List<KVOrderStepUiModel> steps, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        final o4.m mVar2;
        int i13;
        kotlin.jvm.internal.s.i(steps, "steps");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(1968519922);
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
            i13 |= interfaceC3901qJ.G(steps) ? 32 : 16;
        }
        if (interfaceC3901qJ.q((i13 & 19) != 18, i13 & 1)) {
            o4.m mVar3 = i14 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(1968519922, i13, -1, "nl.kruidvat.customer.app.ui.cart.order.OrderStepsComposable (OrderStepsComposable.kt:44)");
            }
            Object objE = interfaceC3901qJ.E();
            InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
            if (objE == companion.a()) {
                objE = C3941v4.a(0);
                interfaceC3901qJ.w(objE);
            }
            final InterfaceC3834g2 interfaceC3834g2 = (InterfaceC3834g2) objE;
            float f11 = 16;
            o4.m mVarR = e3.r(mVar3, l6.i.j(f11), l6.i.j(f11), l6.i.j(f11), 0.0f, 8, null);
            o4.m mVar4 = mVar3;
            t2.j jVar = t2.j.f70622a;
            j.m mVarK = jVar.k();
            e.Companion companion2 = o4.e.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(mVarK, companion2.k(), interfaceC3901qJ, 0);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = o4.k.e(interfaceC3901qJ, mVarR);
            g.Companion companion3 = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion3.b();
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion3.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion3.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion3.c());
            C3970z5.g(interfaceC3901qC, companion3.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion3.e());
            t2.j0 j0Var = t2.j0.f70646a;
            C3423nc.o(s5.f.b(nl.kruidvat.voordeelkaart.R.string.order_confirmation_next_steps, interfaceC3901qJ, 6), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), l6.x.g(21), FontWeight.INSTANCE.k(), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(24), null, null, null, 0, 0, null, 16646104, null), interfaceC3901qJ, 0, 0, 131070);
            interfaceC3901qJ = interfaceC3901qJ;
            o4.m mVarR2 = e3.r(o4.m.INSTANCE, 0.0f, l6.i.j(f11), 0.0f, 0.0f, 13, null);
            Object objE2 = interfaceC3901qJ.E();
            if (objE2 == companion.a()) {
                objE2 = new z30.l() { // from class: kb0.h1
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return m1.i(interfaceC3834g2, (x4.f) obj);
                    }
                };
                interfaceC3901qJ.w(objE2);
            }
            o4.m mVarB = s4.k.b(mVarR2, (z30.l) objE2);
            InterfaceC2455v0 interfaceC2455v0A2 = t2.f0.a(jVar.k(), companion2.k(), interfaceC3901qJ, 0);
            int iHashCode2 = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T2 = interfaceC3901qJ.t();
            o4.m mVarE2 = o4.k.e(interfaceC3901qJ, mVarB);
            z30.a<n5.g> aVarB2 = companion3.b();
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
            C3970z5.i(interfaceC3901qC2, interfaceC2455v0A2, companion3.d());
            C3970z5.i(interfaceC3901qC2, interfaceC3888o0T2, companion3.f());
            C3970z5.d(interfaceC3901qC2, Integer.valueOf(iHashCode2), companion3.c());
            C3970z5.g(interfaceC3901qC2, companion3.a());
            C3970z5.i(interfaceC3901qC2, mVarE2, companion3.e());
            interfaceC3901qJ.Y(1583141935);
            int i15 = 0;
            for (Object obj : steps) {
                int i16 = i15 + 1;
                if (i15 < 0) {
                    kotlin.collections.u.x();
                }
                KVOrderStepUiModel kVOrderStepUiModel = (KVOrderStepUiModel) obj;
                m.Companion companion4 = o4.m.INSTANCE;
                boolean z11 = i15 != 0;
                boolean z12 = i15 == steps.size() - 1;
                Object objE3 = interfaceC3901qJ.E();
                if (objE3 == InterfaceC3901q.INSTANCE.a()) {
                    objE3 = new z30.l() { // from class: kb0.i1
                        @Override // z30.l
                        public final Object invoke(Object obj2) {
                            return m1.j(interfaceC3834g2, ((Integer) obj2).intValue());
                        }
                    };
                    interfaceC3901qJ.w(objE3);
                }
                z30.l lVar = (z30.l) objE3;
                InterfaceC3901q interfaceC3901q2 = interfaceC3901qJ;
                l(companion4, kVOrderStepUiModel, z11, z12, lVar, interfaceC3901q2, 24582, 0);
                interfaceC3901qJ = interfaceC3901q2;
                i15 = i16;
            }
            interfaceC3901qJ.R();
            interfaceC3901qJ.y();
            C3353j2.h(e3.r(o4.m.INSTANCE, 0.0f, l6.i.j(24), 0.0f, 0.0f, 13, null), l6.i.j(1), ce0.a.j(), interfaceC3901qJ, 438, 0);
            interfaceC3901qJ.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
            mVar2 = mVar4;
        } else {
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: kb0.j1
                @Override // z30.p
                public final Object invoke(Object obj2, Object obj3) {
                    return m1.k(mVar2, steps, i11, i12, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    private static final int g(InterfaceC3834g2 interfaceC3834g2) {
        return interfaceC3834g2.g();
    }

    private static final void h(InterfaceC3834g2 interfaceC3834g2, int i11) {
        interfaceC3834g2.k(i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 i(InterfaceC3834g2 interfaceC3834g2, x4.f drawBehind) {
        kotlin.jvm.internal.s.i(drawBehind, "$this$drawBehind");
        long j11 = ce0.a.j();
        float f11 = 12;
        float fO1 = drawBehind.O1(l6.i.j(f11));
        long jE = u4.e.e((((long) Float.floatToRawIntBits(drawBehind.O1(l6.i.j(18)))) & 4294967295L) | (Float.floatToRawIntBits(fO1) << 32));
        float fO12 = drawBehind.O1(l6.i.j(f11));
        x4.f.c0(drawBehind, j11, jE, u4.e.e((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (drawBehind.a() & 4294967295L)) - g(interfaceC3834g2))) & 4294967295L) | (Float.floatToRawIntBits(fO12) << 32)), drawBehind.O1(l6.i.j(2)), h4.INSTANCE.b(), null, 0.0f, null, 0, 480, null);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 j(InterfaceC3834g2 interfaceC3834g2, int i11) {
        h(interfaceC3834g2, i11);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 k(o4.m mVar, List list, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        f(mVar, list, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:139:0x06d2  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x06e0  */
    /* JADX WARN: Removed duplicated region for block: B:144:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00a0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void l(o4.m r73, final lb0.KVOrderStepUiModel r74, boolean r75, boolean r76, final z30.l<? super java.lang.Integer, l30.j0> r77, kotlin.InterfaceC3901q r78, final int r79, final int r80) {
        /*
            Method dump skipped, instruction units count: 1773
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kb0.m1.l(o4.m, lb0.h, boolean, boolean, z30.l, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 m(z30.l lVar, l6.s sVar) {
        lVar.invoke(Integer.valueOf((int) (sVar.getPackedValue() & 4294967295L)));
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 n(o4.m mVar, KVOrderStepUiModel kVOrderStepUiModel, boolean z11, boolean z12, z30.l lVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        l(mVar, kVOrderStepUiModel, z11, z12, lVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }
}
