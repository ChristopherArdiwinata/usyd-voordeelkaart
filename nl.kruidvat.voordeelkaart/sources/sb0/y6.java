package sb0;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import b6.FontWeight;
import com.adjust.sdk.Constants;
import com.adyen.threeds2.R;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import i6.j;
import i6.v;
import java.util.List;
import java.util.Locale;
import kotlin.C2220l;
import kotlin.C3353j2;
import kotlin.C3423nc;
import kotlin.C3559x2;
import kotlin.C3804c0;
import kotlin.C3833g1;
import kotlin.C3873m;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import n5.g;
import o4.e;
import o4.m;
import t2.j;
import x5.TextStyle;

/* JADX INFO: compiled from: DeliverySlotComposable.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aE\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\t\u0010\n\u001a/\u0010\r\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u00032\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\fH\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a!\u0010\u0010\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lo4/m;", "modifier", "", "Lsb0/z6;", "slots", "selectedSlot", "Lkotlin/Function1;", "Ll30/j0;", "onSlotSelect", "k", "(Lo4/m;Ljava/util/List;Lsb0/z6;Lz30/l;Lz3/q;II)V", "slot", "Lkotlin/Function0;", "h", "(Lo4/m;Lsb0/z6;Lz30/a;Lz3/q;II)V", "timeSlot", "o", "(Lo4/m;Lsb0/z6;Lz3/q;II)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class y6 {

    /* JADX INFO: compiled from: DeliverySlotComposable.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a implements z30.a<l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z30.l<DeliverySlotUiModel, l30.j0> f68755a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ DeliverySlotUiModel f68756b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ f70.o0 f68757c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ v2.z0 f68758d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f68759e;

        /* JADX INFO: renamed from: sb0.y6$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DeliverySlotComposable.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.checkout.DeliverySlotComposableKt$DeliverySlotsComposable$1$1$1$2$1$1$1", f = "DeliverySlotComposable.kt", l = {R.styleable.AppCompatTheme_listPreferredItemPaddingEnd}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
        static final class C1052a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f68760a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ v2.z0 f68761b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ int f68762c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C1052a(v2.z0 z0Var, int i11, Continuation<? super C1052a> continuation) {
                super(2, continuation);
                this.f68761b = z0Var;
                this.f68762c = i11;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
                return new C1052a(this.f68761b, this.f68762c, continuation);
            }

            @Override // z30.p
            public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
                return ((C1052a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object objF = q30.b.f();
                int i11 = this.f68760a;
                if (i11 == 0) {
                    l30.v.b(obj);
                    v2.z0 z0Var = this.f68761b;
                    int i12 = this.f68762c;
                    this.f68760a = 1;
                    if (v2.z0.r(z0Var, i12, 0, this, 2, null) == objF) {
                        return objF;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    l30.v.b(obj);
                }
                return l30.j0.f45804a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        a(z30.l<? super DeliverySlotUiModel, l30.j0> lVar, DeliverySlotUiModel deliverySlotUiModel, f70.o0 o0Var, v2.z0 z0Var, int i11) {
            this.f68755a = lVar;
            this.f68756b = deliverySlotUiModel;
            this.f68757c = o0Var;
            this.f68758d = z0Var;
            this.f68759e = i11;
        }

        public final void a() {
            this.f68755a.invoke(this.f68756b);
            f70.k.d(this.f68757c, null, null, new C1052a(this.f68758d, this.f68759e, null), 3, null);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ l30.j0 invoke() {
            a();
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b implements z30.l<Integer, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z30.p f68763a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ List f68764b;

        public b(z30.p pVar, List list) {
            this.f68763a = pVar;
            this.f68764b = list;
        }

        public final Object a(int i11) {
            return this.f68763a.invoke(Integer.valueOf(i11), this.f68764b.get(i11));
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return a(num.intValue());
        }
    }

    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class c implements z30.l<Integer, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f68765a;

        public c(List list) {
            this.f68765a = list;
        }

        public final Object a(int i11) {
            this.f68765a.get(i11);
            return null;
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return a(num.intValue());
        }
    }

    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class d implements z30.r<v2.f, Integer, InterfaceC3901q, Integer, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f68766a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.l f68767b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ f70.o0 f68768c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ v2.z0 f68769d;

        public d(List list, z30.l lVar, f70.o0 o0Var, v2.z0 z0Var) {
            this.f68766a = list;
            this.f68767b = lVar;
            this.f68768c = o0Var;
            this.f68769d = z0Var;
        }

        public final void a(v2.f fVar, int i11, InterfaceC3901q interfaceC3901q, int i12) {
            int i13;
            DeliverySlotUiModel deliverySlotUiModel;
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
                C3804c0.q(2039820996, i13, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:214)");
            }
            DeliverySlotUiModel deliverySlotUiModel2 = (DeliverySlotUiModel) this.f68766a.get(i11);
            interfaceC3901q.Y(98280476);
            o4.m mVarH = t2.x3.h(o4.m.INSTANCE, 0.0f, 1, null);
            boolean zX = interfaceC3901q.X(this.f68767b) | interfaceC3901q.G(deliverySlotUiModel2) | interfaceC3901q.G(this.f68768c) | interfaceC3901q.X(this.f68769d) | ((((i13 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) ^ 48) > 32 && interfaceC3901q.d(i11)) || (i13 & 48) == 32);
            Object objE = interfaceC3901q.E();
            if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                deliverySlotUiModel = deliverySlotUiModel2;
                a aVar = new a(this.f68767b, deliverySlotUiModel, this.f68768c, this.f68769d, i11);
                interfaceC3901q.w(aVar);
                objE = aVar;
            } else {
                deliverySlotUiModel = deliverySlotUiModel2;
            }
            y6.h(mVarH, deliverySlotUiModel, (z30.a) objE, interfaceC3901q, 6, 0);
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

    public static final void h(o4.m mVar, final DeliverySlotUiModel slot, final z30.a<l30.j0> onSlotSelect, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        o4.m mVar2;
        int i13;
        InterfaceC3901q interfaceC3901q2;
        final o4.m mVar3;
        boolean z11;
        kotlin.jvm.internal.s.i(slot, "slot");
        kotlin.jvm.internal.s.i(onSlotSelect, "onSlotSelect");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-359346288);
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
            i13 |= interfaceC3901qJ.G(slot) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.G(onSlotSelect) ? 256 : 128;
        }
        if (interfaceC3901qJ.q((i13 & 147) != 146, i13 & 1)) {
            o4.m mVar4 = i14 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(-359346288, i13, -1, "nl.kruidvat.customer.app.ui.checkout.DeliverySlotItemComposable (DeliverySlotComposable.kt:101)");
            }
            Context context = (Context) interfaceC3901qJ.Q(AndroidCompositionLocals_androidKt.d());
            float f11 = 1;
            float f12 = 8;
            o4.m mVarA = s4.f.a(n2.p.h(mVar4, l6.i.j(f11), ce0.a.j(), b3.g.c(l6.i.j(f12))), b3.g.c(l6.i.j(f12)));
            boolean z12 = (i13 & 896) == 256;
            Object objE = interfaceC3901qJ.E();
            if (z12 || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: sb0.w6
                    @Override // z30.a
                    public final Object invoke() {
                        return y6.i(onSlotSelect);
                    }
                };
                interfaceC3901qJ.w(objE);
            }
            o4.m mVarL = ee0.l0.l(mVarA, (z30.a) objE);
            e.Companion companion = o4.e.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0I = t2.s.i(companion.o(), false);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = o4.k.e(interfaceC3901qJ, mVarL);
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
            o4.m mVarB = t2.e2.b(t2.e3.o(companion3, l6.i.j(12), l6.i.j(16)), t2.g2.Max);
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(t2.j.f70622a.k(), companion.k(), interfaceC3901qJ, 0);
            int iHashCode2 = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T2 = interfaceC3901qJ.t();
            o4.m mVarE2 = o4.k.e(interfaceC3901qJ, mVarB);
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
            o4.m mVarC = j0Var.c(companion3, companion.g());
            String formattedDate = slot.getFormattedDate();
            if (formattedDate.length() > 0) {
                StringBuilder sb2 = new StringBuilder();
                String strValueOf = String.valueOf(formattedDate.charAt(0));
                kotlin.jvm.internal.s.g(strValueOf, "null cannot be cast to non-null type java.lang.String");
                String upperCase = strValueOf.toUpperCase(Locale.ROOT);
                kotlin.jvm.internal.s.h(upperCase, "toUpperCase(...)");
                sb2.append((Object) upperCase);
                z11 = true;
                String strSubstring = formattedDate.substring(1);
                kotlin.jvm.internal.s.h(strSubstring, "substring(...)");
                sb2.append(strSubstring);
                formattedDate = sb2.toString();
            } else {
                z11 = true;
            }
            v.Companion companion4 = i6.v.INSTANCE;
            int iB = companion4.b();
            long jG = l6.x.g(16);
            long jG2 = l6.x.g(20);
            b6.m mVarA2 = ce0.c.a();
            FontWeight fontWeight = new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE);
            long jU0 = ce0.a.u0();
            j.Companion companion5 = i6.j.INSTANCE;
            TextStyle textStyle = new TextStyle(jU0, jG, fontWeight, null, null, mVarA2, null, 0L, null, null, null, 0L, null, null, null, companion5.a(), 0, jG2, null, null, null, 0, 0, null, 16613336, null);
            o4.m mVar5 = mVar4;
            C3423nc.o(formattedDate, mVarC, 0L, null, 0L, null, null, null, 0L, null, null, 0L, iB, false, 1, 0, null, textStyle, interfaceC3901qJ, 0, 24960, 110588);
            o4.m mVarN = t2.e3.n(companion3, l6.i.j(f12));
            if (slot.getHasLowerPrice()) {
                mVarN = n2.j.c(mVarN, ce0.a.v(), b3.g.c(l6.i.j(4)));
            }
            o4.m mVarC2 = j0Var.c(mVarN, companion.g());
            InterfaceC2455v0 interfaceC2455v0I2 = t2.s.i(companion.o(), false);
            int iHashCode3 = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T3 = interfaceC3901qJ.t();
            o4.m mVarE3 = o4.k.e(interfaceC3901qJ, mVarC2);
            z30.a<n5.g> aVarB3 = companion2.b();
            if (interfaceC3901qJ.l() == null) {
                C3873m.d();
            }
            interfaceC3901qJ.J();
            if (interfaceC3901qJ.getInserting()) {
                interfaceC3901qJ.M(aVarB3);
            } else {
                interfaceC3901qJ.u();
            }
            InterfaceC3901q interfaceC3901qC3 = C3970z5.c(interfaceC3901qJ);
            C3970z5.i(interfaceC3901qC3, interfaceC2455v0I2, companion2.d());
            C3970z5.i(interfaceC3901qC3, interfaceC3888o0T3, companion2.f());
            C3970z5.d(interfaceC3901qC3, Integer.valueOf(iHashCode3), companion2.c());
            C3970z5.g(interfaceC3901qC3, companion2.a());
            C3970z5.i(interfaceC3901qC3, mVarE3, companion2.e());
            Object objE2 = interfaceC3901qJ.E();
            if (objE2 == InterfaceC3901q.INSTANCE.a()) {
                objE2 = slot.g(context);
                interfaceC3901qJ.w(objE2);
            }
            String str = (String) objE2;
            float f13 = 2;
            o4.m mVarN2 = t2.e3.n(companion3, l6.i.j(f13));
            int iA = companion5.a();
            int iB2 = companion4.b();
            long jG3 = l6.x.g(16);
            long jG4 = l6.x.g(20);
            interfaceC3901q2 = interfaceC3901qJ;
            C3423nc.o(str, mVarN2, 0L, null, 0L, null, null, null, 0L, null, i6.j.h(iA), 0L, iB2, false, 1, 0, null, new TextStyle(kotlin.jvm.internal.s.e(str, s5.f.b(nl.kruidvat.voordeelkaart.R.string.slot_gratis_price, interfaceC3901qJ, 6)) ? ce0.a.Q() : ce0.a.u0(), jG3, new FontWeight(800), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, jG4, null, null, null, 0, 0, null, 16646104, null), interfaceC3901q2, 54, 24960, 109564);
            interfaceC3901q2.y();
            C3353j2.h(t2.e3.r(t2.x3.h(companion3, 0.0f, 1, null), 0.0f, l6.i.j(f13), 0.0f, 0.0f, 13, null), l6.i.j(f11), slot.getIsSelected() ? ce0.a.i() : v4.r1.INSTANCE.g(), interfaceC3901q2, 54, 0);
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
            interfaceC3878m4M.a(new z30.p() { // from class: sb0.x6
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return y6.j(mVar3, slot, onSlotSelect, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 i(z30.a aVar) {
        aVar.invoke();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 j(o4.m mVar, DeliverySlotUiModel deliverySlotUiModel, z30.a aVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        h(mVar, deliverySlotUiModel, aVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    public static final void k(o4.m mVar, final List<DeliverySlotUiModel> slots, final DeliverySlotUiModel deliverySlotUiModel, final z30.l<? super DeliverySlotUiModel, l30.j0> onSlotSelect, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        o4.m mVar2;
        int i13;
        InterfaceC3901q interfaceC3901q2;
        final o4.m mVar3;
        kotlin.jvm.internal.s.i(slots, "slots");
        kotlin.jvm.internal.s.i(onSlotSelect, "onSlotSelect");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-954409181);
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
            i13 |= interfaceC3901qJ.G(slots) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.G(deliverySlotUiModel) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i13 |= interfaceC3901qJ.G(onSlotSelect) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if (interfaceC3901qJ.q((i13 & 1171) != 1170, i13 & 1)) {
            o4.m mVar4 = i14 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(-954409181, i13, -1, "nl.kruidvat.customer.app.ui.checkout.DeliverySlotsComposable (DeliverySlotComposable.kt:57)");
            }
            final v2.z0 z0VarC = v2.c1.c(0, 0, interfaceC3901qJ, 0, 3);
            Object objE = interfaceC3901qJ.E();
            InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
            if (objE == companion.a()) {
                objE = C3833g1.j(p30.i.f60821a, interfaceC3901qJ);
                interfaceC3901qJ.w(objE);
            }
            final f70.o0 o0Var = (f70.o0) objE;
            o4.m mVarH = t2.x3.h(mVar4, 0.0f, 1, null);
            t2.j jVar = t2.j.f70622a;
            j.m mVarK = jVar.k();
            e.Companion companion2 = o4.e.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(mVarK, companion2.k(), interfaceC3901qJ, 0);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = o4.k.e(interfaceC3901qJ, mVarH);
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
            o4.m mVar5 = mVar4;
            o4.m mVarH2 = t2.x3.h(mVar5, 0.0f, 1, null);
            e.c cVarI = companion2.i();
            j.f fVarR = jVar.r(l6.i.j(8));
            boolean zG = ((i13 & 7168) == 2048) | interfaceC3901qJ.G(slots) | interfaceC3901qJ.G(o0Var) | interfaceC3901qJ.X(z0VarC);
            Object objE2 = interfaceC3901qJ.E();
            if (zG || objE2 == companion.a()) {
                objE2 = new z30.l() { // from class: sb0.r6
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return y6.l(slots, onSlotSelect, o0Var, z0VarC, (v2.r0) obj);
                    }
                };
                interfaceC3901qJ.w(objE2);
            }
            v2.e.h(mVarH2, z0VarC, null, false, fVarR, cVarI, null, false, null, (z30.l) objE2, interfaceC3901qJ, 221184, 460);
            interfaceC3901q2 = interfaceC3901qJ;
            if (deliverySlotUiModel == null) {
                interfaceC3901q2.Y(1090201739);
            } else {
                interfaceC3901q2.Y(1090201740);
                o(t2.x3.h(o4.m.INSTANCE, 0.0f, 1, null), deliverySlotUiModel, interfaceC3901q2, 6, 0);
            }
            interfaceC3901q2.R();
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
            interfaceC3878m4M.a(new z30.p() { // from class: sb0.s6
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return y6.n(mVar3, slots, deliverySlotUiModel, onSlotSelect, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 l(List list, z30.l lVar, f70.o0 o0Var, v2.z0 z0Var, v2.r0 LazyRow) {
        kotlin.jvm.internal.s.i(LazyRow, "$this$LazyRow");
        k6 k6Var = k6.f67968a;
        v2.r0.g(LazyRow, null, null, k6Var.f(), 3, null);
        LazyRow.c(list.size(), new b(new z30.p() { // from class: sb0.v6
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return y6.m(((Integer) obj).intValue(), (DeliverySlotUiModel) obj2);
            }
        }, list), new c(list), h4.m.c(2039820996, true, new d(list, lVar, o0Var, z0Var)));
        v2.r0.g(LazyRow, null, null, k6Var.d(), 3, null);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object m(int i11, DeliverySlotUiModel item) {
        kotlin.jvm.internal.s.i(item, "item");
        return String.valueOf(i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 n(o4.m mVar, List list, DeliverySlotUiModel deliverySlotUiModel, z30.l lVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        k(mVar, list, deliverySlotUiModel, lVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    public static final void o(o4.m mVar, final DeliverySlotUiModel timeSlot, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        final o4.m mVar2;
        int i13;
        InterfaceC3901q interfaceC3901q2;
        kotlin.jvm.internal.s.i(timeSlot, "timeSlot");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(1105705046);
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
            i13 |= interfaceC3901qJ.G(timeSlot) ? 32 : 16;
        }
        if (interfaceC3901qJ.q((i13 & 19) != 18, i13 & 1)) {
            o4.m mVar3 = i14 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(1105705046, i13, -1, "nl.kruidvat.customer.app.ui.checkout.DeliveryTimeSlotComposable (DeliverySlotComposable.kt:180)");
            }
            float f11 = 16;
            o4.m mVar4 = mVar3;
            float f12 = 8;
            o4.m mVarH = n2.p.h(t2.x3.h(t2.e3.r(mVar3, l6.i.j(f11), l6.i.j(f11), l6.i.j(f11), 0.0f, 8, null), 0.0f, 1, null), l6.i.j(1), ce0.a.i(), b3.g.c(l6.i.j(f12)));
            boolean zG = interfaceC3901qJ.G(timeSlot);
            Object objE = interfaceC3901qJ.E();
            if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.l() { // from class: sb0.t6
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return y6.p(timeSlot, (u5.i0) obj);
                    }
                };
                interfaceC3901qJ.w(objE);
            }
            o4.m mVarC = u5.w.c(mVarH, true, (z30.l) objE);
            e.Companion companion = o4.e.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0I = t2.s.i(companion.e(), false);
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
            o4.m mVarH2 = t2.x3.h(companion3, 0.0f, 1, null);
            t2.j jVar = t2.j.f70622a;
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(jVar.k(), companion.k(), interfaceC3901qJ, 0);
            int iHashCode2 = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T2 = interfaceC3901qJ.t();
            o4.m mVarE2 = o4.k.e(interfaceC3901qJ, mVarH2);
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
            o4.m mVarH3 = t2.x3.h(t2.e3.n(companion3, l6.i.j(f11)), 0.0f, 1, null);
            InterfaceC2455v0 interfaceC2455v0B = t2.q3.b(jVar.r(l6.i.j(f12)), companion.i(), interfaceC3901qJ, 54);
            int iHashCode3 = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T3 = interfaceC3901qJ.t();
            o4.m mVarE3 = o4.k.e(interfaceC3901qJ, mVarH3);
            z30.a<n5.g> aVarB3 = companion2.b();
            if (interfaceC3901qJ.l() == null) {
                C3873m.d();
            }
            interfaceC3901qJ.J();
            if (interfaceC3901qJ.getInserting()) {
                interfaceC3901qJ.M(aVarB3);
            } else {
                interfaceC3901qJ.u();
            }
            InterfaceC3901q interfaceC3901qC3 = C3970z5.c(interfaceC3901qJ);
            C3970z5.i(interfaceC3901qC3, interfaceC2455v0B, companion2.d());
            C3970z5.i(interfaceC3901qC3, interfaceC3888o0T3, companion2.f());
            C3970z5.d(interfaceC3901qC3, Integer.valueOf(iHashCode3), companion2.c());
            C3970z5.g(interfaceC3901qC3, companion2.a());
            C3970z5.i(interfaceC3901qC3, mVarE3, companion2.e());
            t2.u3 u3Var = t2.u3.f70811a;
            C3559x2.e(s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.ic_selected_entry, interfaceC3901qJ, 6), "selected icon", null, v4.r1.INSTANCE.h(), interfaceC3901qJ, z4.c.f91912g | 3120, 4);
            C3423nc.o(timeSlot.getFormattedSlotTime(), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), l6.x.g(16), new FontWeight(700), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(20), null, null, null, 0, 0, null, 16646104, null), interfaceC3901qJ, 0, 0, 131070);
            interfaceC3901qJ.y();
            C2220l.d(j0Var, kotlin.jvm.internal.s.e(timeSlot.getDeliverySlot().getFastlane(), Boolean.TRUE), null, null, null, null, k6.f67968a.e(), interfaceC3901qJ, 1572870, 30);
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.y();
            interfaceC3901q2.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
            mVar2 = mVar4;
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: sb0.u6
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return y6.q(mVar2, timeSlot, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 p(DeliverySlotUiModel deliverySlotUiModel, u5.i0 semantics) {
        kotlin.jvm.internal.s.i(semantics, "$this$semantics");
        u5.g0.b0(semantics, deliverySlotUiModel.getFormattedSlotTime());
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 q(o4.m mVar, DeliverySlotUiModel deliverySlotUiModel, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        o(mVar, deliverySlotUiModel, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }
}
