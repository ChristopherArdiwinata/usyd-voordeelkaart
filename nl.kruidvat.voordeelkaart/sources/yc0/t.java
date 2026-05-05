package yc0;

import b6.FontWeight;
import com.adyen.threeds2.R;
import com.ovolab.aswgandalf.model.GandalfCMSParagraphComponent;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import f70.o0;
import java.util.Iterator;
import java.util.List;
import kotlin.C2207g1;
import kotlin.C2229o;
import kotlin.C3007e2;
import kotlin.C3353j2;
import kotlin.C3423nc;
import kotlin.C3804c0;
import kotlin.C3833g1;
import kotlin.C3873m;
import kotlin.C3886n5;
import kotlin.C3905q3;
import kotlin.C3941v4;
import kotlin.C3970z5;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3834g2;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.lf;
import l30.j0;
import l30.v;
import l6.x;
import n2.y;
import n5.g;
import o4.e;
import o4.m;
import t2.e3;
import t2.f0;
import t2.q3;
import t2.t3;
import t2.u3;
import t2.x3;
import v4.r1;
import x5.TextStyle;

/* JADX INFO: compiled from: DonatePointsComponent.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001aI\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\t\u0010\n\u001a;\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lo4/m;", "modifier", "", "Lcom/ovolab/aswgandalf/model/GandalfCMSParagraphComponent;", "selectablePoints", "paragraphs", "Lkotlin/Function1;", "Ll30/j0;", "onDonate", "f", "(Lo4/m;Ljava/util/List;Ljava/util/List;Lz30/l;Lz3/q;II)V", "onSelect", "j", "(Lo4/m;Ljava/util/List;Lz30/l;Lz3/q;II)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class t {

    /* JADX INFO: compiled from: DonatePointsComponent.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.mykruidvat.donate.DonatePointsComponentKt$SelectPointsComponent$1$1", f = "DonatePointsComponent.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f90479a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ List<GandalfCMSParagraphComponent> f90480b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.l<GandalfCMSParagraphComponent, j0> f90481c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(List<GandalfCMSParagraphComponent> list, z30.l<? super GandalfCMSParagraphComponent, j0> lVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f90480b = list;
            this.f90481c = lVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f90480b, this.f90481c, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f90479a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            GandalfCMSParagraphComponent gandalfCMSParagraphComponent = (GandalfCMSParagraphComponent) kotlin.collections.u.u0(this.f90480b);
            if (gandalfCMSParagraphComponent != null) {
                this.f90481c.invoke(gandalfCMSParagraphComponent);
            }
            return j0.f45804a;
        }
    }

    public static final void f(o4.m mVar, final List<GandalfCMSParagraphComponent> selectablePoints, final List<GandalfCMSParagraphComponent> paragraphs, final z30.l<? super GandalfCMSParagraphComponent, j0> onDonate, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        o4.m mVar2;
        int i13;
        final o4.m mVar3;
        kotlin.jvm.internal.s.i(selectablePoints, "selectablePoints");
        kotlin.jvm.internal.s.i(paragraphs, "paragraphs");
        kotlin.jvm.internal.s.i(onDonate, "onDonate");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-738396302);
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
            i13 |= interfaceC3901qJ.G(selectablePoints) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.G(paragraphs) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i13 |= interfaceC3901qJ.G(onDonate) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        int i15 = i13;
        if (interfaceC3901qJ.q((i15 & 1171) != 1170, i15 & 1)) {
            o4.m mVar4 = i14 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(-738396302, i15, -1, "nl.kruidvat.customer.app.ui.mykruidvat.donate.DonatePointsComponent (DonatePointsComponent.kt:53)");
            }
            Object objE = interfaceC3901qJ.E();
            InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
            if (objE == companion.a()) {
                objE = C3886n5.e(null, null, 2, null);
                interfaceC3901qJ.w(objE);
            }
            final InterfaceC3848i2 interfaceC3848i2 = (InterfaceC3848i2) objE;
            InterfaceC2455v0 interfaceC2455v0A = f0.a(t2.j.f70622a.k(), o4.e.INSTANCE.k(), interfaceC3901qJ, 0);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = o4.k.e(interfaceC3901qJ, mVar4);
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
            m.Companion companion3 = o4.m.INSTANCE;
            o4.m mVarH = x3.h(companion3, 0.0f, 1, null);
            Object objE2 = interfaceC3901qJ.E();
            if (objE2 == companion.a()) {
                objE2 = new z30.l() { // from class: yc0.o
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return t.g(interfaceC3848i2, (GandalfCMSParagraphComponent) obj);
                    }
                };
                interfaceC3901qJ.w(objE2);
            }
            o4.m mVar5 = mVar4;
            j(mVarH, selectablePoints, (z30.l) objE2, interfaceC3901qJ, (i15 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) | 390, 0);
            String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.donate_points_button, interfaceC3901qJ, 6);
            TextStyle textStyle = new TextStyle(ce0.a.r(), x.g(21), new FontWeight(700), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, x.g(24), null, null, null, 0, 0, null, 16646104, null);
            float f11 = 16;
            float fJ = l6.i.j(f11);
            o4.m mVarR = e3.r(x3.h(companion3, 0.0f, 1, null), l6.i.j(f11), l6.i.j(f11), l6.i.j(f11), 0.0f, 8, null);
            boolean z11 = (i15 & 7168) == 2048;
            Object objE3 = interfaceC3901qJ.E();
            if (z11 || objE3 == companion.a()) {
                objE3 = new z30.a() { // from class: yc0.p
                    @Override // z30.a
                    public final Object invoke() {
                        return t.h(interfaceC3848i2, onDonate);
                    }
                };
                interfaceC3901qJ.w(objE3);
            }
            C3007e2.h(strB, textStyle, mVarR, 0L, 0L, 0L, 0.0f, null, false, null, null, null, false, 0.0f, fJ, 0.0f, null, 0, null, false, false, null, null, (z30.a) objE3, interfaceC3901qJ, 0, 24576, 0, 8372216);
            interfaceC3901qJ = interfaceC3901qJ;
            C3353j2.f(e3.r(x3.h(companion3, 0.0f, 1, null), 0.0f, l6.i.j(f11), 0.0f, 0.0f, 13, null), 0.0f, 0L, interfaceC3901qJ, 6, 6);
            interfaceC3901qJ.Y(-451529387);
            Iterator<T> it = paragraphs.iterator();
            while (it.hasNext()) {
                String content = ((GandalfCMSParagraphComponent) it.next()).getContent();
                if (content == null) {
                    content = "";
                }
                lf.h(content, j0Var.c(e3.q(o4.m.INSTANCE, l6.i.j(f11), l6.i.j(f11), l6.i.j(f11), l6.i.j(f11)), o4.e.INSTANCE.k()), null, false, interfaceC3901qJ, 0, 12);
            }
            interfaceC3901qJ.R();
            interfaceC3901qJ.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
            mVar3 = mVar5;
        } else {
            interfaceC3901qJ.N();
            mVar3 = mVar2;
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: yc0.q
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return t.i(mVar3, selectablePoints, paragraphs, onDonate, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 g(InterfaceC3848i2 interfaceC3848i2, GandalfCMSParagraphComponent selectedPoints) {
        kotlin.jvm.internal.s.i(selectedPoints, "selectedPoints");
        interfaceC3848i2.setValue(selectedPoints);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 h(InterfaceC3848i2 interfaceC3848i2, z30.l lVar) {
        GandalfCMSParagraphComponent gandalfCMSParagraphComponent = (GandalfCMSParagraphComponent) interfaceC3848i2.getValue();
        if (gandalfCMSParagraphComponent != null) {
            lVar.invoke(gandalfCMSParagraphComponent);
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 i(o4.m mVar, List list, List list2, z30.l lVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        f(mVar, list, list2, lVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    public static final void j(o4.m mVar, final List<GandalfCMSParagraphComponent> selectablePoints, final z30.l<? super GandalfCMSParagraphComponent, j0> onSelect, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        o4.m mVar2;
        int i13;
        final o4.m mVar3;
        kotlin.jvm.internal.s.i(selectablePoints, "selectablePoints");
        kotlin.jvm.internal.s.i(onSelect, "onSelect");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-956062503);
        int i14 = i12 & 1;
        int i15 = 4;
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
            i13 |= interfaceC3901qJ.G(selectablePoints) ? 32 : 16;
        }
        int i16 = 256;
        if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.G(onSelect) ? 256 : 128;
        }
        boolean z11 = true;
        if (interfaceC3901qJ.q((i13 & 147) != 146, i13 & 1)) {
            o4.m mVar4 = i14 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(-956062503, i13, -1, "nl.kruidvat.customer.app.ui.mykruidvat.donate.SelectPointsComponent (DonatePointsComponent.kt:106)");
            }
            Object objE = interfaceC3901qJ.E();
            InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
            if (objE == companion.a()) {
                objE = C3941v4.a(0);
                interfaceC3901qJ.w(objE);
            }
            final InterfaceC3834g2 interfaceC3834g2 = (InterfaceC3834g2) objE;
            j0 j0Var = j0.f45804a;
            int i17 = i13 & 896;
            boolean zG = interfaceC3901qJ.G(selectablePoints) | (i17 == 256);
            Object objE2 = interfaceC3901qJ.E();
            if (zG || objE2 == companion.a()) {
                objE2 = new a(selectablePoints, onSelect, null);
                interfaceC3901qJ.w(objE2);
            }
            C3833g1.f(j0Var, (z30.p) objE2, interfaceC3901qJ, 6);
            o4.m mVar5 = mVar4;
            float f11 = 360;
            float f12 = f11;
            o4.m mVarG = n2.p.g(s4.f.a(e3.p(n2.j.d(mVar4, ce0.a.c(), null, 2, null), l6.i.j(16), 0.0f, 2, null), b3.g.c(l6.i.j(f11))), y.a(l6.i.j(1), ce0.a.j()), b3.g.c(l6.i.j(f12)));
            InterfaceC2455v0 interfaceC2455v0B = q3.b(t2.j.f70622a.j(), o4.e.INSTANCE.l(), interfaceC3901qJ, 0);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = o4.k.e(interfaceC3901qJ, mVarG);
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0B, companion2.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion2.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion2.c());
            C3970z5.g(interfaceC3901qC, companion2.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion2.e());
            u3 u3Var = u3.f70811a;
            interfaceC3901qJ.Y(-2041967108);
            int size = selectablePoints.size();
            final int i18 = 0;
            while (i18 < size) {
                m.Companion companion3 = o4.m.INSTANCE;
                boolean zD = interfaceC3901qJ.d(i18) | (i17 == i16 ? z11 : false) | interfaceC3901qJ.G(selectablePoints);
                Object objE3 = interfaceC3901qJ.E();
                if (zD || objE3 == InterfaceC3901q.INSTANCE.a()) {
                    objE3 = new z30.a() { // from class: yc0.r
                        @Override // z30.a
                        public final Object invoke() {
                            return t.k(interfaceC3834g2, i18, onSelect, selectablePoints);
                        }
                    };
                    interfaceC3901qJ.w(objE3);
                }
                o4.m mVarP = n2.f0.p(companion3, false, null, null, null, (z30.a) objE3, 15, null);
                e.Companion companion4 = o4.e.INSTANCE;
                u3 u3Var2 = u3Var;
                o4.m mVarN = e3.n(t3.e(u3Var2, u3Var.c(mVarP, companion4.i()), 1.0f, false, 2, null), l6.i.j(i15));
                boolean z12 = z11;
                int i19 = i16;
                InterfaceC3834g2 interfaceC3834g22 = interfaceC3834g2;
                int i21 = i17;
                int i22 = size;
                o4.m mVarA = s4.f.a(C2229o.b(n2.j.c(mVarN, C2207g1.a(interfaceC3834g2.g() == i18 ? ce0.a.Q() : r1.INSTANCE.i(), null, "", null, interfaceC3901qJ, 384, 10).getValue().getValue(), b3.g.c(l6.i.j(f12))), i2.l.l(300, 0, null, 6, null), null, 2, null), b3.g.c(l6.i.j(f12)));
                InterfaceC2455v0 interfaceC2455v0I = t2.s.i(companion4.e(), false);
                int iHashCode2 = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
                InterfaceC3888o0 interfaceC3888o0T2 = interfaceC3901qJ.t();
                o4.m mVarE2 = o4.k.e(interfaceC3901qJ, mVarA);
                g.Companion companion5 = n5.g.INSTANCE;
                z30.a<n5.g> aVarB2 = companion5.b();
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
                C3970z5.i(interfaceC3901qC2, interfaceC2455v0I, companion5.d());
                C3970z5.i(interfaceC3901qC2, interfaceC3888o0T2, companion5.f());
                C3970z5.d(interfaceC3901qC2, Integer.valueOf(iHashCode2), companion5.c());
                C3970z5.g(interfaceC3901qC2, companion5.a());
                C3970z5.i(interfaceC3901qC2, mVarE2, companion5.e());
                t2.y yVar = t2.y.f70889a;
                float f13 = 8;
                o4.m mVarO = e3.o(companion3, l6.i.j(f13), l6.i.j(f13));
                String plainText = selectablePoints.get(i18).getPlainText();
                if (plainText == null) {
                    plainText = "";
                }
                InterfaceC3901q interfaceC3901q2 = interfaceC3901qJ;
                C3423nc.o(plainText, mVarO, 0L, null, 0L, null, null, null, 0L, null, null, 0L, i6.v.INSTANCE.b(), false, 1, 0, null, new TextStyle(C2207g1.a(interfaceC3834g22.g() == i18 ? r1.INSTANCE.i() : ce0.a.u0(), null, "", null, interfaceC3901qJ, 384, 10).getValue().getValue(), x.g(16), FontWeight.INSTANCE.k(), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, i6.j.INSTANCE.a(), 0, x.g(20), null, null, null, 0, 0, null, 16613336, null), interfaceC3901q2, 0, 24960, 110588);
                interfaceC3901qJ = interfaceC3901q2;
                interfaceC3901qJ.y();
                i18++;
                u3Var = u3Var2;
                i17 = i21;
                i16 = i19;
                interfaceC3834g2 = interfaceC3834g22;
                z11 = z12;
                size = i22;
                i15 = 4;
                f12 = f12;
            }
            interfaceC3901qJ.R();
            interfaceC3901qJ.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
            mVar3 = mVar5;
        } else {
            interfaceC3901qJ.N();
            mVar3 = mVar2;
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: yc0.s
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return t.l(mVar3, selectablePoints, onSelect, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 k(InterfaceC3834g2 interfaceC3834g2, int i11, z30.l lVar, List list) {
        interfaceC3834g2.k(i11);
        lVar.invoke(list.get(i11));
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 l(o4.m mVar, List list, z30.l lVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        j(mVar, list, lVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }
}
