package ed0;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import b6.FontWeight;
import com.adjust.sdk.Constants;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.order.Consignment;
import java.text.ParseException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.AbstractC2444s1;
import kotlin.C2403i0;
import kotlin.C2488d0;
import kotlin.C2489e;
import kotlin.C2491f;
import kotlin.C2498l;
import kotlin.C2502p;
import kotlin.C2512z;
import kotlin.C3353j2;
import kotlin.C3423nc;
import kotlin.C3559x2;
import kotlin.C3804c0;
import kotlin.C3833g1;
import kotlin.C3837g5;
import kotlin.C3873m;
import kotlin.C3886n5;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2451u0;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC2458w0;
import kotlin.InterfaceC2461x0;
import kotlin.InterfaceC2490e0;
import kotlin.InterfaceC2506t;
import kotlin.InterfaceC2509w;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import n5.g;
import o4.e;
import o4.m;
import t2.j;
import x5.TextStyle;

/* JADX INFO: compiled from: PlacedOrderComposable.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a!\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lo4/m;", "modifier", "Led0/b5;", "order", "Ll30/j0;", "b", "(Lo4/m;Led0/b5;Lz3/q;II)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class v5 {

    /* JADX INFO: compiled from: PlacedOrderComposable.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a implements z30.l<C2489e, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C2491f f26009a;

        a(C2491f c2491f) {
            this.f26009a = c2491f;
        }

        public final void a(C2489e constrainAs) {
            kotlin.jvm.internal.s.i(constrainAs, "$this$constrainAs");
            InterfaceC2509w.b(constrainAs.getTop(), this.f26009a.getTop(), l6.i.j(6), 0.0f, 4, null);
            InterfaceC2509w.b(constrainAs.getBottom(), this.f26009a.getBottom(), 0.0f, 0.0f, 6, null);
            InterfaceC2490e0.a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
            constrainAs.o(InterfaceC2506t.INSTANCE.a());
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(C2489e c2489e) {
            a(c2489e);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: PlacedOrderComposable.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b implements z30.l<C2489e, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C2491f f26010a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C2491f f26011b;

        b(C2491f c2491f, C2491f c2491f2) {
            this.f26010a = c2491f;
            this.f26011b = c2491f2;
        }

        public final void a(C2489e constrainAs) {
            kotlin.jvm.internal.s.i(constrainAs, "$this$constrainAs");
            InterfaceC2490e0.a(constrainAs.getStart(), this.f26010a.getEnd(), l6.i.j(6), 0.0f, 4, null);
            InterfaceC2509w.b(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
            InterfaceC2509w.b(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
            InterfaceC2490e0.a(constrainAs.getEnd(), this.f26011b.getStart(), l6.i.j(16), 0.0f, 4, null);
            constrainAs.r(InterfaceC2506t.INSTANCE.a());
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(C2489e c2489e) {
            a(c2489e);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: PlacedOrderComposable.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class c implements z30.l<C2489e, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f26012a = new c();

        c() {
        }

        public final void a(C2489e constrainAs) {
            kotlin.jvm.internal.s.i(constrainAs, "$this$constrainAs");
            InterfaceC2509w.b(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
            InterfaceC2509w.b(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
            InterfaceC2490e0.a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(C2489e c2489e) {
            a(c2489e);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Ll5/x0;", "", "Ll5/u0;", "measurables", "Ll6/c;", "constraints", "Ll5/w0;", "f", "(Ll5/x0;Ljava/util/List;J)Ll5/w0;"}, k = 3, mv = {2, 2, 0})
    public static final class d implements InterfaceC2455v0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2 f26013a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C2512z f26014b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C2502p f26015c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f26016d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2 f26017e;

        /* JADX INFO: compiled from: ConstraintLayout.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ll5/s1$a;", "Ll30/j0;", "a", "(Ll5/s1$a;)V"}, k = 3, mv = {2, 2, 0})
        static final class a extends kotlin.jvm.internal.u implements z30.l<AbstractC2444s1.a, l30.j0> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ C2512z f26018b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ List f26019c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ Map f26020d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C2512z c2512z, List list, Map map) {
                super(1);
                this.f26018b = c2512z;
                this.f26019c = list;
                this.f26020d = map;
            }

            public final void a(AbstractC2444s1.a aVar) {
                this.f26018b.h(aVar, this.f26019c, this.f26020d);
            }

            @Override // z30.l
            public /* bridge */ /* synthetic */ l30.j0 invoke(AbstractC2444s1.a aVar) {
                a(aVar);
                return l30.j0.f45804a;
            }
        }

        public d(InterfaceC3848i2 interfaceC3848i2, C2512z c2512z, C2502p c2502p, int i11, InterfaceC3848i2 interfaceC3848i22) {
            this.f26013a = interfaceC3848i2;
            this.f26014b = c2512z;
            this.f26015c = c2502p;
            this.f26016d = i11;
            this.f26017e = interfaceC3848i22;
        }

        @Override // kotlin.InterfaceC2455v0
        public final InterfaceC2458w0 f(InterfaceC2461x0 interfaceC2461x0, List<? extends InterfaceC2451u0> list, long j11) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            this.f26013a.getValue();
            long jI = this.f26014b.i(j11, interfaceC2461x0.getLayoutDirection(), this.f26015c, list, linkedHashMap, this.f26016d);
            this.f26017e.getValue();
            return InterfaceC2461x0.U1(interfaceC2461x0, l6.s.g(jI), l6.s.f(jI), null, new a(this.f26014b, list, linkedHashMap), 4, null);
        }
    }

    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "()V"}, k = 3, mv = {2, 2, 0})
    static final class e extends kotlin.jvm.internal.u implements z30.a<l30.j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2 f26021b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C2502p f26022c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(InterfaceC3848i2 interfaceC3848i2, C2502p c2502p) {
            super(0);
            this.f26021b = interfaceC3848i2;
            this.f26022c = c2502p;
        }

        public final void a() {
            this.f26021b.setValue(Boolean.valueOf(!((Boolean) r0.getValue()).booleanValue()));
            this.f26022c.j(true);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ l30.j0 invoke() {
            a();
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lu5/i0;", "Ll30/j0;", "a", "(Lu5/i0;)V"}, k = 3, mv = {2, 2, 0})
    static final class f extends kotlin.jvm.internal.u implements z30.l<u5.i0, l30.j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C2512z f26023b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(C2512z c2512z) {
            super(1);
            this.f26023b = c2512z;
        }

        public final void a(u5.i0 i0Var) {
            C2488d0.a(i0Var, this.f26023b);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(u5.i0 i0Var) {
            a(i0Var);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "(Lz3/q;I)V"}, k = 3, mv = {2, 2, 0})
    public static final class g extends kotlin.jvm.internal.u implements z30.p<InterfaceC3901q, Integer, l30.j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2 f26024b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C2498l f26025c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ z30.a f26026d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ List f26027e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ OrderUiModel f26028f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Context f26029g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(InterfaceC3848i2 interfaceC3848i2, C2498l c2498l, z30.a aVar, List list, OrderUiModel orderUiModel, Context context) {
            super(2);
            this.f26024b = interfaceC3848i2;
            this.f26025c = c2498l;
            this.f26026d = aVar;
            this.f26027e = list;
            this.f26028f = orderUiModel;
            this.f26029g = context;
        }

        public final void a(InterfaceC3901q interfaceC3901q, int i11) throws ParseException {
            int i12;
            int i13;
            int i14;
            int i15;
            kb0.k next;
            kb0.k next2;
            char c11;
            z4.c cVarC;
            if ((i11 & 3) == 2 && interfaceC3901q.k()) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(1200550679, i11, -1, "androidx.constraintlayout.compose.ConstraintLayout.<anonymous> (ConstraintLayout.kt:459)");
            }
            this.f26024b.setValue(l30.j0.f45804a);
            int helpersHashCode = this.f26025c.getHelpersHashCode();
            this.f26025c.d();
            C2498l c2498l = this.f26025c;
            interfaceC3901q.Y(-1371475812);
            C2498l.b bVarG = c2498l.g();
            C2491f c2491fA = bVarG.a();
            C2491f c2491fB = bVarG.b();
            C2491f c2491fC = bVarG.c();
            int i16 = 0;
            if (this.f26027e.size() > 1) {
                interfaceC3901q.Y(-1371543362);
                m.Companion companion = o4.m.INSTANCE;
                boolean zX = interfaceC3901q.X(c2491fB);
                Object objE = interfaceC3901q.E();
                if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                    objE = new a(c2491fB);
                    interfaceC3901q.w(objE);
                }
                o4.m mVarE = c2498l.e(companion, c2491fA, (z30.l) objE);
                InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(t2.j.f70622a.k(), o4.e.INSTANCE.g(), interfaceC3901q, 48);
                int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
                InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
                o4.m mVarE2 = o4.k.e(interfaceC3901q, mVarE);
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
                C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion2.d());
                C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion2.f());
                C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion2.c());
                C3970z5.g(interfaceC3901qC, companion2.a());
                C3970z5.i(interfaceC3901qC, mVarE2, companion2.e());
                t2.j0 j0Var = t2.j0.f70646a;
                float f11 = 8;
                t2.s.b(n2.j.d(t2.x3.r(s4.f.a(companion, b3.g.f()), l6.i.j(f11)), this.f26028f.getShowOrderActiveIndicator() ? ce0.a.Q() : v4.r1.INSTANCE.g(), null, 2, null), interfaceC3901q, 0);
                interfaceC3901q.Y(664280391);
                int i17 = 0;
                for (Object obj : this.f26027e) {
                    int i18 = i17 + 1;
                    if (i17 < 0) {
                        kotlin.collections.u.x();
                    }
                    o4.m mVarR = t2.e3.r(t2.e3.r(o4.m.INSTANCE, l6.i.j(5), 0.0f, 0.0f, 0.0f, 14, null), 0.0f, i17 > 0 ? l6.i.j(f11) : l6.i.j(2), 0.0f, 0.0f, 13, null);
                    if (i17 == 0) {
                        interfaceC3901q.Y(1758225189);
                        c11 = 6;
                        cVarC = s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.ic_order_history_step, interfaceC3901q, 6);
                        interfaceC3901q.R();
                    } else {
                        c11 = 6;
                        interfaceC3901q.Y(1758228107);
                        cVarC = s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.ic_order_history_step_short, interfaceC3901q, 6);
                        interfaceC3901q.R();
                    }
                    C3559x2.e(cVarC, null, mVarR, v4.r1.INSTANCE.h(), interfaceC3901q, z4.c.f91912g | 3120, 0);
                    helpersHashCode = helpersHashCode;
                    i16 = i16;
                    i17 = i18;
                    f11 = f11;
                }
                i12 = i16;
                i13 = helpersHashCode;
                i15 = 1;
                i14 = 6;
                interfaceC3901q.R();
                interfaceC3901q.y();
            } else {
                i12 = 0;
                i13 = helpersHashCode;
                i14 = 6;
                i15 = 1;
                interfaceC3901q.Y(-1374409591);
            }
            interfaceC3901q.R();
            m.Companion companion3 = o4.m.INSTANCE;
            boolean zX2 = interfaceC3901q.X(c2491fA) | interfaceC3901q.X(c2491fC);
            Object objE2 = interfaceC3901q.E();
            if (zX2 || objE2 == InterfaceC3901q.INSTANCE.a()) {
                objE2 = new b(c2491fA, c2491fC);
                interfaceC3901q.w(objE2);
            }
            o4.m mVarE3 = c2498l.e(companion3, c2491fB, (z30.l) objE2);
            t2.j jVar = t2.j.f70622a;
            j.f fVarR = jVar.r(l6.i.j(4));
            e.Companion companion4 = o4.e.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0A2 = t2.f0.a(fVarR, companion4.k(), interfaceC3901q, i14);
            int iHashCode2 = Long.hashCode(C3873m.b(interfaceC3901q, i12));
            InterfaceC3888o0 interfaceC3888o0T2 = interfaceC3901q.t();
            o4.m mVarE4 = o4.k.e(interfaceC3901q, mVarE3);
            g.Companion companion5 = n5.g.INSTANCE;
            z30.a<n5.g> aVarB2 = companion5.b();
            if (interfaceC3901q.l() == null) {
                C3873m.d();
            }
            interfaceC3901q.J();
            if (interfaceC3901q.getInserting()) {
                interfaceC3901q.M(aVarB2);
            } else {
                interfaceC3901q.u();
            }
            InterfaceC3901q interfaceC3901qC2 = C3970z5.c(interfaceC3901q);
            C3970z5.i(interfaceC3901qC2, interfaceC2455v0A2, companion5.d());
            C3970z5.i(interfaceC3901qC2, interfaceC3888o0T2, companion5.f());
            C3970z5.d(interfaceC3901qC2, Integer.valueOf(iHashCode2), companion5.c());
            C3970z5.g(interfaceC3901qC2, companion5.a());
            C3970z5.i(interfaceC3901qC2, mVarE4, companion5.e());
            t2.j0 j0Var2 = t2.j0.f70646a;
            o4.m mVarH = t2.x3.h(companion3, 0.0f, i15, null);
            float f12 = 8;
            InterfaceC2455v0 interfaceC2455v0B = t2.q3.b(jVar.r(l6.i.j(f12)), companion4.i(), interfaceC3901q, 54);
            int iHashCode3 = Long.hashCode(C3873m.b(interfaceC3901q, i12));
            InterfaceC3888o0 interfaceC3888o0T3 = interfaceC3901q.t();
            o4.m mVarE5 = o4.k.e(interfaceC3901q, mVarH);
            z30.a<n5.g> aVarB3 = companion5.b();
            if (interfaceC3901q.l() == null) {
                C3873m.d();
            }
            interfaceC3901q.J();
            if (interfaceC3901q.getInserting()) {
                interfaceC3901q.M(aVarB3);
            } else {
                interfaceC3901q.u();
            }
            InterfaceC3901q interfaceC3901qC3 = C3970z5.c(interfaceC3901q);
            C3970z5.i(interfaceC3901qC3, interfaceC2455v0B, companion5.d());
            C3970z5.i(interfaceC3901qC3, interfaceC3888o0T3, companion5.f());
            C3970z5.d(interfaceC3901qC3, Integer.valueOf(iHashCode3), companion5.c());
            C3970z5.g(interfaceC3901qC3, companion5.a());
            C3970z5.i(interfaceC3901qC3, mVarE5, companion5.e());
            t2.u3 u3Var = t2.u3.f70811a;
            if (!this.f26028f.getShowOrderActiveIndicator() || this.f26027e.size() >= 2) {
                interfaceC3901q.Y(-1772955569);
            } else {
                interfaceC3901q.Y(-1767486425);
                t2.s.b(n2.j.d(t2.x3.r(s4.f.a(companion3, b3.g.f()), l6.i.j(f12)), ce0.a.Q(), null, 2, null), interfaceC3901q, i12);
            }
            interfaceC3901q.R();
            String strH = this.f26028f.h(this.f26029g);
            if (strH == null) {
                strH = "";
            }
            int i19 = i12;
            int i21 = i15;
            int i22 = i13;
            C3423nc.o(strH, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), l6.x.g(16), new FontWeight(700), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(20), null, null, null, 0, 0, null, 16646104, null), interfaceC3901q, 0, 0, 131070);
            interfaceC3901q.y();
            String orderNumber = this.f26028f.getOrderNumber();
            if (orderNumber == null) {
                orderNumber = "";
            }
            C3423nc.o(s5.f.c(nl.kruidvat.voordeelkaart.R.string.order_number, new Object[]{orderNumber}, interfaceC3901q, 6), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), l6.x.g(16), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(20), null, null, null, 0, 0, null, 16646104, null), interfaceC3901q, 0, 0, 131070);
            InterfaceC3901q interfaceC3901q2 = interfaceC3901q;
            if (this.f26027e.isEmpty()) {
                interfaceC3901q2.Y(600016766);
                Iterator<kb0.k> it = kb0.k.c().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it.next();
                    String code = next2.getCode();
                    String deliveryType = this.f26028f.getDeliveryType();
                    if (deliveryType == null) {
                        deliveryType = "";
                    }
                    if (kotlin.jvm.internal.s.e(code, deliveryType)) {
                        break;
                    }
                }
                kb0.k kVar = next2;
                if (kVar == null) {
                    kVar = kb0.k.PICKUP;
                }
                C3423nc.o(this.f26028f.f(kVar, null, Integer.valueOf(i19), Integer.valueOf(i21)), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, this.f26028f.m(null), interfaceC3901q, 0, 0, 131070);
                interfaceC3901q2 = interfaceC3901q;
                l30.j0 j0Var3 = l30.j0.f45804a;
                interfaceC3901q2.R();
            } else {
                interfaceC3901q2.Y(600781970);
                int i23 = i19;
                for (Object obj2 : this.f26027e) {
                    int i24 = i23 + 1;
                    if (i23 < 0) {
                        kotlin.collections.u.x();
                    }
                    Consignment consignment = (Consignment) obj2;
                    o4.m mVarR2 = t2.e3.r(o4.m.INSTANCE, 0.0f, i23 == 0 ? l6.i.j(f12) : l6.i.j(22), 0.0f, 0.0f, 13, null);
                    Iterator<kb0.k> it2 = kb0.k.c().iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                        String code2 = next.getCode();
                        String deliveryType2 = this.f26028f.getDeliveryType();
                        if (deliveryType2 == null) {
                            deliveryType2 = "";
                        }
                        if (kotlin.jvm.internal.s.e(code2, deliveryType2)) {
                            break;
                        }
                    }
                    kb0.k kVar2 = next;
                    if (kVar2 == null) {
                        kVar2 = kb0.k.PICKUP;
                    }
                    z3.b(mVarR2, this.f26028f.f(kVar2, consignment, Integer.valueOf(i23), Integer.valueOf(this.f26027e.size())), this.f26028f.m(consignment), interfaceC3901q, 0, 0);
                    interfaceC3901q2 = interfaceC3901q;
                    i23 = i24;
                }
                interfaceC3901q2.R();
            }
            interfaceC3901q2.y();
            o4.m mVarR3 = t2.x3.r(o4.m.INSTANCE, l6.i.j(16));
            Object objE3 = interfaceC3901q2.E();
            if (objE3 == InterfaceC3901q.INSTANCE.a()) {
                objE3 = c.f26012a;
                interfaceC3901q2.w(objE3);
            }
            C3559x2.e(s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.ic_arrow_next_nav, interfaceC3901q2, 6), "go arrow", c2498l.e(mVarR3, c2491fC, (z30.l) objE3), ce0.a.B(), interfaceC3901q2, z4.c.f91912g | 3120, 0);
            interfaceC3901q2.R();
            if (this.f26025c.getHelpersHashCode() != i22) {
                C3833g1.h(this.f26026d, interfaceC3901q2, 6);
            }
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ l30.j0 invoke(InterfaceC3901q interfaceC3901q, Integer num) throws ParseException {
            a(interfaceC3901q, num.intValue());
            return l30.j0.f45804a;
        }
    }

    public static final void b(o4.m mVar, OrderUiModel order, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        o4.m mVar2;
        int i13;
        final OrderUiModel orderUiModel;
        final o4.m mVar3;
        C2502p c2502p;
        InterfaceC3848i2 interfaceC3848i2;
        kotlin.jvm.internal.s.i(order, "order");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-735133438);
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
            i13 |= interfaceC3901qJ.G(order) ? 32 : 16;
        }
        if (interfaceC3901qJ.q((i13 & 19) != 18, i13 & 1)) {
            o4.m mVar4 = i14 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(-735133438, i13, -1, "nl.kruidvat.customer.app.ui.orders.PlacedOrderComposable (PlacedOrderComposable.kt:47)");
            }
            Context context = (Context) interfaceC3901qJ.Q(AndroidCompositionLocals_androidKt.d());
            List<Consignment> listK = order.k();
            if (listK == null) {
                listK = kotlin.collections.u.n();
            }
            List<Consignment> list = listK;
            float f11 = 16;
            o4.m mVarR = t2.e3.r(t2.x3.h(mVar4, 0.0f, 1, null), l6.i.j(f11), l6.i.j(f11), l6.i.j(f11), 0.0f, 8, null);
            e.Companion companion = o4.e.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0I = t2.s.i(companion.e(), false);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = o4.k.e(interfaceC3901qJ, mVarR);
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
            o4.m mVarH = t2.x3.h(companion3, 0.0f, 1, null);
            t2.j jVar = t2.j.f70622a;
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(jVar.k(), companion.k(), interfaceC3901qJ, 0);
            int iHashCode2 = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T2 = interfaceC3901qJ.t();
            o4.m mVarE2 = o4.k.e(interfaceC3901qJ, mVarH);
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
            o4.m mVarH2 = t2.x3.h(companion3, 0.0f, 1, null);
            InterfaceC2455v0 interfaceC2455v0B = t2.q3.b(jVar.r(l6.i.j(6)), companion.i(), interfaceC3901qJ, 54);
            int iHashCode3 = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T3 = interfaceC3901qJ.t();
            o4.m mVarE3 = o4.k.e(interfaceC3901qJ, mVarH2);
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
            o4.m mVarH3 = t2.x3.h(companion3, 0.0f, 1, null);
            interfaceC3901qJ.Y(-1003410150);
            interfaceC3901qJ.Y(212064437);
            interfaceC3901qJ.R();
            l6.e eVar = (l6.e) interfaceC3901qJ.Q(androidx.compose.ui.platform.c1.h());
            Object objE = interfaceC3901qJ.E();
            InterfaceC3901q.Companion companion4 = InterfaceC3901q.INSTANCE;
            if (objE == companion4.a()) {
                objE = new C2512z(eVar);
                interfaceC3901qJ.w(objE);
            }
            C2512z c2512z = (C2512z) objE;
            Object objE2 = interfaceC3901qJ.E();
            if (objE2 == companion4.a()) {
                objE2 = new C2498l();
                interfaceC3901qJ.w(objE2);
            }
            C2498l c2498l = (C2498l) objE2;
            Object objE3 = interfaceC3901qJ.E();
            if (objE3 == companion4.a()) {
                objE3 = C3886n5.e(Boolean.FALSE, null, 2, null);
                interfaceC3901qJ.w(objE3);
            }
            InterfaceC3848i2 interfaceC3848i22 = (InterfaceC3848i2) objE3;
            Object objE4 = interfaceC3901qJ.E();
            if (objE4 == companion4.a()) {
                objE4 = new C2502p(c2498l);
                interfaceC3901qJ.w(objE4);
            }
            C2502p c2502p2 = (C2502p) objE4;
            Object objE5 = interfaceC3901qJ.E();
            if (objE5 == companion4.a()) {
                objE5 = C3837g5.i(l30.j0.f45804a, C3837g5.k());
                interfaceC3901qJ.w(objE5);
            }
            InterfaceC3848i2 interfaceC3848i23 = (InterfaceC3848i2) objE5;
            boolean zG = interfaceC3901qJ.G(c2512z) | interfaceC3901qJ.d(257);
            Object objE6 = interfaceC3901qJ.E();
            if (zG || objE6 == companion4.a()) {
                objE6 = new d(interfaceC3848i23, c2512z, c2502p2, 257, interfaceC3848i22);
                c2502p = c2502p2;
                interfaceC3848i2 = interfaceC3848i22;
                interfaceC3901qJ.w(objE6);
            } else {
                c2502p = c2502p2;
                interfaceC3848i2 = interfaceC3848i22;
            }
            InterfaceC2455v0 interfaceC2455v0 = (InterfaceC2455v0) objE6;
            Object objE7 = interfaceC3901qJ.E();
            if (objE7 == companion4.a()) {
                objE7 = new e(interfaceC3848i2, c2502p);
                interfaceC3901qJ.w(objE7);
            }
            z30.a aVar = (z30.a) objE7;
            boolean zG2 = interfaceC3901qJ.G(c2512z);
            Object objE8 = interfaceC3901qJ.E();
            if (zG2 || objE8 == companion4.a()) {
                objE8 = new f(c2512z);
                interfaceC3901qJ.w(objE8);
            }
            o4.m mVarD = u5.w.d(mVarH3, false, (z30.l) objE8, 1, null);
            orderUiModel = order;
            C2403i0.a(mVarD, h4.m.e(1200550679, true, new g(interfaceC3848i23, c2498l, aVar, list, order, context), interfaceC3901qJ, 54), interfaceC2455v0, interfaceC3901qJ, 48, 0);
            interfaceC3901qJ.R();
            interfaceC3901qJ.y();
            mVar3 = mVar4;
            C3353j2.h(t2.e3.r(companion3, 0.0f, l6.i.j(f11), 0.0f, 0.0f, 13, null), l6.i.j(1), ce0.a.j(), interfaceC3901qJ, 438, 0);
            interfaceC3901qJ.y();
            interfaceC3901qJ.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            orderUiModel = order;
            interfaceC3901qJ.N();
            mVar3 = mVar2;
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: ed0.u5
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return v5.c(mVar3, orderUiModel, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 c(o4.m mVar, OrderUiModel orderUiModel, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        b(mVar, orderUiModel, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }
}
