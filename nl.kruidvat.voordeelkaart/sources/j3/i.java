package j3;

import com.adyen.threeds2.R;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import kotlin.AbstractC3870l3;
import kotlin.C2396g1;
import kotlin.C3804c0;
import kotlin.C3812d1;
import kotlin.C3833g1;
import kotlin.C3837g5;
import kotlin.C3873m;
import kotlin.C3877m3;
import kotlin.C3881n0;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2371a0;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3805c1;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import l30.j0;
import n5.g;
import t2.y;
import z30.p;
import z30.s;

/* JADX INFO: compiled from: BasicTextContextMenuProvider.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a[\u0010\r\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022$\u0010\u000b\u001a \u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0004\u0012\u00020\n0\u00052\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\bH\u0001¢\u0006\u0004\b\r\u0010\u000e\u001a5\u0010\u0010\u001a\u00020\u000f2$\u0010\u000b\u001a \u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0004\u0012\u00020\n0\u0005H\u0001¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0013²\u0006\u0010\u0010\u0012\u001a\u0004\u0018\u00010\t8\n@\nX\u008a\u008e\u0002"}, d2 = {"Lo4/m;", "modifier", "Lz3/l3;", "Lj3/k;", "providableCompositionLocal", "Lkotlin/Function3;", "Lf3/g;", "Lj3/j;", "Lkotlin/Function0;", "Ll5/a0;", "Ll30/j0;", "contextMenu", "content", "f", "(Lo4/m;Lz3/l3;Lz30/s;Lz30/p;Lz3/q;I)V", "Lj3/c;", "m", "(Lz30/s;Lz3/q;I)Lj3/c;", "layoutCoordinates", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class i {

    /* JADX INFO: compiled from: Effects.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"j3/i$a", "Lz3/c1;", "Ll30/j0;", "d", "()V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements InterfaceC3805c1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c f41023a;

        public a(c cVar) {
            this.f41023a = cVar;
        }

        @Override // kotlin.InterfaceC3805c1
        public void d() {
            this.f41023a.h();
        }
    }

    public static final void f(final o4.m mVar, final AbstractC3870l3<k> abstractC3870l3, final s<? super f3.g, ? super j, ? super z30.a<? extends InterfaceC2371a0>, ? super InterfaceC3901q, ? super Integer, j0> sVar, final p<? super InterfaceC3901q, ? super Integer, j0> pVar, InterfaceC3901q interfaceC3901q, final int i11) {
        int i12;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-714464401);
        if ((i11 & 6) == 0) {
            i12 = (interfaceC3901qJ.X(mVar) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901qJ.X(abstractC3870l3) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i12 |= interfaceC3901qJ.G(sVar) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i12 |= interfaceC3901qJ.G(pVar) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if (interfaceC3901qJ.q((i12 & 1171) != 1170, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-714464401, i12, -1, "androidx.compose.foundation.text.contextmenu.provider.ProvideBasicTextContextMenu (BasicTextContextMenuProvider.kt:80)");
            }
            Object objE = interfaceC3901qJ.E();
            if (objE == InterfaceC3901q.INSTANCE.a()) {
                objE = C3837g5.i(null, C3837g5.k());
                interfaceC3901qJ.w(objE);
            }
            final InterfaceC3848i2 interfaceC3848i2 = (InterfaceC3848i2) objE;
            final c cVarM = m(sVar, interfaceC3901qJ, (i12 >> 6) & 14);
            C3881n0.c(abstractC3870l3.d(cVarM), h4.m.e(274270255, true, new p() { // from class: j3.e
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return i.i(mVar, interfaceC3848i2, pVar, cVarM, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            }, interfaceC3901qJ, 54), interfaceC3901qJ, C3877m3.f91614i | 48);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new p() { // from class: j3.f
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return i.l(mVar, abstractC3870l3, sVar, pVar, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final InterfaceC2371a0 g(InterfaceC3848i2<InterfaceC2371a0> interfaceC3848i2) {
        return interfaceC3848i2.getValue();
    }

    private static final void h(InterfaceC3848i2<InterfaceC2371a0> interfaceC3848i2, InterfaceC2371a0 interfaceC2371a0) {
        interfaceC3848i2.setValue(interfaceC2371a0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 i(o4.m mVar, final InterfaceC3848i2 interfaceC3848i2, p pVar, c cVar, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(274270255, i11, -1, "androidx.compose.foundation.text.contextmenu.provider.ProvideBasicTextContextMenu.<anonymous> (BasicTextContextMenuProvider.kt:87)");
            }
            Object objE = interfaceC3901q.E();
            InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
            if (objE == companion.a()) {
                objE = new z30.l() { // from class: j3.g
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return i.j(interfaceC3848i2, (InterfaceC2371a0) obj);
                    }
                };
                interfaceC3901q.w(objE);
            }
            o4.m mVarA = C2396g1.a(mVar, (z30.l) objE);
            InterfaceC2455v0 interfaceC2455v0I = t2.s.i(o4.e.INSTANCE.o(), true);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            o4.m mVarE = o4.k.e(interfaceC3901q, mVarA);
            g.Companion companion2 = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion2.b();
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0I, companion2.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion2.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion2.c());
            C3970z5.g(interfaceC3901qC, companion2.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion2.e());
            y yVar = y.f70889a;
            pVar.invoke(interfaceC3901q, 0);
            Object objE2 = interfaceC3901q.E();
            if (objE2 == companion.a()) {
                objE2 = new z30.a() { // from class: j3.h
                    @Override // z30.a
                    public final Object invoke() {
                        return i.k(interfaceC3848i2);
                    }
                };
                interfaceC3901q.w(objE2);
            }
            cVar.d((z30.a) objE2, interfaceC3901q, 6);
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
    public static final j0 j(InterfaceC3848i2 interfaceC3848i2, InterfaceC2371a0 interfaceC2371a0) {
        h(interfaceC3848i2, interfaceC2371a0);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC2371a0 k(InterfaceC3848i2 interfaceC3848i2) {
        InterfaceC2371a0 interfaceC2371a0G = g(interfaceC3848i2);
        if (interfaceC2371a0G != null) {
            return interfaceC2371a0G;
        }
        s2.e.d("Required value was null.");
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 l(o4.m mVar, AbstractC3870l3 abstractC3870l3, s sVar, p pVar, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        f(mVar, abstractC3870l3, sVar, pVar, interfaceC3901q, C3905q3.a(i11 | 1));
        return j0.f45804a;
    }

    public static final c m(s<? super f3.g, ? super j, ? super z30.a<? extends InterfaceC2371a0>, ? super InterfaceC3901q, ? super Integer, j0> sVar, InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(100861460, i11, -1, "androidx.compose.foundation.text.contextmenu.provider.basicTextContextMenuProvider (BasicTextContextMenuProvider.kt:106)");
        }
        boolean z11 = (((i11 & 14) ^ 6) > 4 && interfaceC3901q.X(sVar)) || (i11 & 6) == 4;
        Object objE = interfaceC3901q.E();
        if (z11 || objE == InterfaceC3901q.INSTANCE.a()) {
            objE = new c(sVar);
            interfaceC3901q.w(objE);
        }
        final c cVar = (c) objE;
        boolean zX = interfaceC3901q.X(cVar);
        Object objE2 = interfaceC3901q.E();
        if (zX || objE2 == InterfaceC3901q.INSTANCE.a()) {
            objE2 = new z30.l() { // from class: j3.d
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return i.n(cVar, (C3812d1) obj);
                }
            };
            interfaceC3901q.w(objE2);
        }
        C3833g1.c(cVar, (z30.l) objE2, interfaceC3901q, 0);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC3805c1 n(c cVar, C3812d1 c3812d1) {
        return new a(cVar);
    }
}
