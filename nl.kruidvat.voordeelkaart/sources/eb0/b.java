package eb0;

import androidx.compose.ui.platform.c1;
import b6.FontWeight;
import com.adjust.sdk.Constants;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import i6.j;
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
import kotlin.C3423nc;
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
import kotlin.jvm.internal.u;
import l30.j0;
import l6.s;
import l6.x;
import n5.g;
import o4.m;
import t2.e3;
import t2.x3;
import t2.y;
import u5.i0;
import u5.w;
import v4.r1;
import x5.TextStyle;

/* JADX INFO: compiled from: BarcodeScanComposable.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a3\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00040\u0003H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"", OTUXParamsKeys.OT_UX_TITLE, "label", "Lkotlin/Function1;", "Ll30/j0;", "onScan", "b", "(Ljava/lang/String;Ljava/lang/String;Lz30/l;Lz3/q;I)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b {

    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Ll5/x0;", "", "Ll5/u0;", "measurables", "Ll6/c;", "constraints", "Ll5/w0;", "f", "(Ll5/x0;Ljava/util/List;J)Ll5/w0;"}, k = 3, mv = {2, 2, 0})
    public static final class a implements InterfaceC2455v0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2 f25344a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C2512z f25345b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C2502p f25346c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f25347d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2 f25348e;

        /* JADX INFO: renamed from: eb0.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ConstraintLayout.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ll5/s1$a;", "Ll30/j0;", "a", "(Ll5/s1$a;)V"}, k = 3, mv = {2, 2, 0})
        static final class C0367a extends u implements z30.l<AbstractC2444s1.a, j0> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ C2512z f25349b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ List f25350c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ Map f25351d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0367a(C2512z c2512z, List list, Map map) {
                super(1);
                this.f25349b = c2512z;
                this.f25350c = list;
                this.f25351d = map;
            }

            public final void a(AbstractC2444s1.a aVar) {
                this.f25349b.h(aVar, this.f25350c, this.f25351d);
            }

            @Override // z30.l
            public /* bridge */ /* synthetic */ j0 invoke(AbstractC2444s1.a aVar) {
                a(aVar);
                return j0.f45804a;
            }
        }

        public a(InterfaceC3848i2 interfaceC3848i2, C2512z c2512z, C2502p c2502p, int i11, InterfaceC3848i2 interfaceC3848i22) {
            this.f25344a = interfaceC3848i2;
            this.f25345b = c2512z;
            this.f25346c = c2502p;
            this.f25347d = i11;
            this.f25348e = interfaceC3848i22;
        }

        @Override // kotlin.InterfaceC2455v0
        public final InterfaceC2458w0 f(InterfaceC2461x0 interfaceC2461x0, List<? extends InterfaceC2451u0> list, long j11) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            this.f25344a.getValue();
            long jI = this.f25345b.i(j11, interfaceC2461x0.getLayoutDirection(), this.f25346c, list, linkedHashMap, this.f25347d);
            this.f25348e.getValue();
            return InterfaceC2461x0.U1(interfaceC2461x0, s.g(jI), s.f(jI), null, new C0367a(this.f25345b, list, linkedHashMap), 4, null);
        }
    }

    /* JADX INFO: renamed from: eb0.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "()V"}, k = 3, mv = {2, 2, 0})
    static final class C0368b extends u implements z30.a<j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2 f25352b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C2502p f25353c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0368b(InterfaceC3848i2 interfaceC3848i2, C2502p c2502p) {
            super(0);
            this.f25352b = interfaceC3848i2;
            this.f25353c = c2502p;
        }

        public final void a() {
            this.f25352b.setValue(Boolean.valueOf(!((Boolean) r0.getValue()).booleanValue()));
            this.f25353c.j(true);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ j0 invoke() {
            a();
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lu5/i0;", "Ll30/j0;", "a", "(Lu5/i0;)V"}, k = 3, mv = {2, 2, 0})
    static final class c extends u implements z30.l<i0, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C2512z f25354b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C2512z c2512z) {
            super(1);
            this.f25354b = c2512z;
        }

        public final void a(i0 i0Var) {
            C2488d0.a(i0Var, this.f25354b);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(i0 i0Var) {
            a(i0Var);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "(Lz3/q;I)V"}, k = 3, mv = {2, 2, 0})
    public static final class d extends u implements z30.p<InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2 f25355b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C2498l f25356c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ z30.a f25357d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f25358e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ String f25359f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ z30.l f25360g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(InterfaceC3848i2 interfaceC3848i2, C2498l c2498l, z30.a aVar, String str, String str2, z30.l lVar) {
            super(2);
            this.f25355b = interfaceC3848i2;
            this.f25356c = c2498l;
            this.f25357d = aVar;
            this.f25358e = str;
            this.f25359f = str2;
            this.f25360g = lVar;
        }

        public final void a(InterfaceC3901q interfaceC3901q, int i11) {
            if ((i11 & 3) == 2 && interfaceC3901q.k()) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(1200550679, i11, -1, "androidx.constraintlayout.compose.ConstraintLayout.<anonymous> (ConstraintLayout.kt:459)");
            }
            this.f25355b.setValue(j0.f45804a);
            int helpersHashCode = this.f25356c.getHelpersHashCode();
            this.f25356c.d();
            C2498l c2498l = this.f25356c;
            interfaceC3901q.Y(730527700);
            C2498l.b bVarG = c2498l.g();
            C2491f c2491fA = bVarG.a();
            C2491f c2491fB = bVarG.b();
            C2491f c2491fC = bVarG.c();
            long jG = x.g(24);
            long jG2 = x.g(30);
            b6.m mVarB = ce0.c.b();
            FontWeight fontWeight = new FontWeight(700);
            r1.Companion companion = r1.INSTANCE;
            long jI = companion.i();
            j.Companion companion2 = i6.j.INSTANCE;
            TextStyle textStyle = new TextStyle(jI, jG, fontWeight, null, null, mVarB, null, 0L, null, null, null, 0L, null, null, null, companion2.a(), 0, jG2, null, null, null, 0, 0, null, 16613336, null);
            m.Companion companion3 = o4.m.INSTANCE;
            Object objE = interfaceC3901q.E();
            InterfaceC3901q.Companion companion4 = InterfaceC3901q.INSTANCE;
            if (objE == companion4.a()) {
                objE = e.f25361a;
                interfaceC3901q.w(objE);
            }
            C3423nc.o(this.f25358e, c2498l.e(companion3, c2491fA, (z30.l) objE), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, textStyle, interfaceC3901q, 0, 0, 131068);
            float f11 = 10;
            o4.m mVarH = n2.p.h(s4.f.a(x3.i(companion3, l6.i.j(240)), b3.g.c(l6.i.j(f11))), l6.i.j(2), companion.i(), b3.g.c(l6.i.j(f11)));
            boolean zX = interfaceC3901q.X(c2491fA);
            Object objE2 = interfaceC3901q.E();
            if (zX || objE2 == companion4.a()) {
                objE2 = new f(c2491fA);
                interfaceC3901q.w(objE2);
            }
            o4.m mVarE = c2498l.e(mVarH, c2491fC, (z30.l) objE2);
            InterfaceC2455v0 interfaceC2455v0I = t2.s.i(o4.e.INSTANCE.o(), false);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            o4.m mVarE2 = o4.k.e(interfaceC3901q, mVarE);
            g.Companion companion5 = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion5.b();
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0I, companion5.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion5.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion5.c());
            C3970z5.g(interfaceC3901qC, companion5.a());
            C3970z5.i(interfaceC3901qC, mVarE2, companion5.e());
            y yVar = y.f70889a;
            l.c(null, new nl.kruidvat.customer.utils.g(this.f25360g), interfaceC3901q, 0, 1);
            interfaceC3901q.y();
            long jG3 = x.g(16);
            long jG4 = x.g(20);
            TextStyle textStyle2 = new TextStyle(companion.i(), jG3, new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, companion2.a(), 0, jG4, null, null, null, 0, 0, null, 16613336, null);
            boolean zX2 = interfaceC3901q.X(c2491fC);
            Object objE3 = interfaceC3901q.E();
            if (zX2 || objE3 == companion4.a()) {
                objE3 = new g(c2491fC);
                interfaceC3901q.w(objE3);
            }
            C3423nc.o(this.f25359f, c2498l.e(companion3, c2491fB, (z30.l) objE3), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, textStyle2, interfaceC3901q, 0, 0, 131068);
            interfaceC3901q.R();
            if (this.f25356c.getHelpersHashCode() != helpersHashCode) {
                C3833g1.h(this.f25357d, interfaceC3901q, 6);
            }
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(InterfaceC3901q interfaceC3901q, Integer num) {
            a(interfaceC3901q, num.intValue());
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: BarcodeScanComposable.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class e implements z30.l<C2489e, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f25361a = new e();

        e() {
        }

        public final void a(C2489e constrainAs) {
            kotlin.jvm.internal.s.i(constrainAs, "$this$constrainAs");
            InterfaceC2509w.b(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
            InterfaceC2490e0.a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
            InterfaceC2490e0.a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(C2489e c2489e) {
            a(c2489e);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: BarcodeScanComposable.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class f implements z30.l<C2489e, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C2491f f25362a;

        f(C2491f c2491f) {
            this.f25362a = c2491f;
        }

        public final void a(C2489e constrainAs) {
            kotlin.jvm.internal.s.i(constrainAs, "$this$constrainAs");
            InterfaceC2509w.b(constrainAs.getTop(), this.f25362a.getBottom(), l6.i.j(32), 0.0f, 4, null);
            InterfaceC2509w.b(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
            InterfaceC2490e0.a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
            InterfaceC2490e0.a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
            constrainAs.r(InterfaceC2506t.INSTANCE.a());
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(C2489e c2489e) {
            a(c2489e);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: BarcodeScanComposable.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class g implements z30.l<C2489e, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C2491f f25363a;

        g(C2491f c2491f) {
            this.f25363a = c2491f;
        }

        public final void a(C2489e constrainAs) {
            kotlin.jvm.internal.s.i(constrainAs, "$this$constrainAs");
            InterfaceC2509w.b(constrainAs.getTop(), this.f25363a.getBottom(), l6.i.j(16), 0.0f, 4, null);
            InterfaceC2490e0.a(constrainAs.getStart(), this.f25363a.getStart(), 0.0f, 0.0f, 6, null);
            InterfaceC2490e0.a(constrainAs.getEnd(), this.f25363a.getEnd(), 0.0f, 0.0f, 6, null);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(C2489e c2489e) {
            a(c2489e);
            return j0.f45804a;
        }
    }

    public static final void b(String title, String label, z30.l<? super String, j0> onScan, InterfaceC3901q interfaceC3901q, final int i11) {
        int i12;
        final String str;
        final String str2;
        final z30.l<? super String, j0> lVar;
        InterfaceC3901q interfaceC3901q2;
        C2502p c2502p;
        InterfaceC3848i2 interfaceC3848i2;
        kotlin.jvm.internal.s.i(title, "title");
        kotlin.jvm.internal.s.i(label, "label");
        kotlin.jvm.internal.s.i(onScan, "onScan");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-382896737);
        if ((i11 & 6) == 0) {
            i12 = (interfaceC3901qJ.X(title) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901qJ.X(label) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i12 |= interfaceC3901qJ.G(onScan) ? 256 : 128;
        }
        if (interfaceC3901qJ.q((i12 & 147) != 146, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-382896737, i12, -1, "nl.kruidvat.customer.app.ui.camera.BarcodeScanComposable (BarcodeScanComposable.kt:28)");
            }
            o4.m mVarN = e3.n(x3.h(o4.m.INSTANCE, 0.0f, 1, null), l6.i.j(16));
            interfaceC3901qJ.Y(-1003410150);
            interfaceC3901qJ.Y(212064437);
            interfaceC3901qJ.R();
            l6.e eVar = (l6.e) interfaceC3901qJ.Q(c1.h());
            Object objE = interfaceC3901qJ.E();
            InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
            if (objE == companion.a()) {
                objE = new C2512z(eVar);
                interfaceC3901qJ.w(objE);
            }
            C2512z c2512z = (C2512z) objE;
            Object objE2 = interfaceC3901qJ.E();
            if (objE2 == companion.a()) {
                objE2 = new C2498l();
                interfaceC3901qJ.w(objE2);
            }
            C2498l c2498l = (C2498l) objE2;
            Object objE3 = interfaceC3901qJ.E();
            if (objE3 == companion.a()) {
                objE3 = C3886n5.e(Boolean.FALSE, null, 2, null);
                interfaceC3901qJ.w(objE3);
            }
            InterfaceC3848i2 interfaceC3848i22 = (InterfaceC3848i2) objE3;
            Object objE4 = interfaceC3901qJ.E();
            if (objE4 == companion.a()) {
                objE4 = new C2502p(c2498l);
                interfaceC3901qJ.w(objE4);
            }
            C2502p c2502p2 = (C2502p) objE4;
            Object objE5 = interfaceC3901qJ.E();
            if (objE5 == companion.a()) {
                objE5 = C3837g5.i(j0.f45804a, C3837g5.k());
                interfaceC3901qJ.w(objE5);
            }
            InterfaceC3848i2 interfaceC3848i23 = (InterfaceC3848i2) objE5;
            boolean zG = interfaceC3901qJ.G(c2512z) | interfaceC3901qJ.d(257);
            Object objE6 = interfaceC3901qJ.E();
            if (zG || objE6 == companion.a()) {
                objE6 = new a(interfaceC3848i23, c2512z, c2502p2, 257, interfaceC3848i22);
                c2502p = c2502p2;
                interfaceC3848i2 = interfaceC3848i22;
                interfaceC3901qJ.w(objE6);
            } else {
                c2502p = c2502p2;
                interfaceC3848i2 = interfaceC3848i22;
            }
            InterfaceC2455v0 interfaceC2455v0 = (InterfaceC2455v0) objE6;
            Object objE7 = interfaceC3901qJ.E();
            if (objE7 == companion.a()) {
                objE7 = new C0368b(interfaceC3848i2, c2502p);
                interfaceC3901qJ.w(objE7);
            }
            z30.a aVar = (z30.a) objE7;
            boolean zG2 = interfaceC3901qJ.G(c2512z);
            Object objE8 = interfaceC3901qJ.E();
            if (zG2 || objE8 == companion.a()) {
                objE8 = new c(c2512z);
                interfaceC3901qJ.w(objE8);
            }
            o4.m mVarD = w.d(mVarN, false, (z30.l) objE8, 1, null);
            str = title;
            str2 = label;
            lVar = onScan;
            interfaceC3901q2 = interfaceC3901qJ;
            C2403i0.a(mVarD, h4.m.e(1200550679, true, new d(interfaceC3848i23, c2498l, aVar, title, label, onScan), interfaceC3901qJ, 54), interfaceC2455v0, interfaceC3901q2, 48, 0);
            interfaceC3901q2.R();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            str = title;
            str2 = label;
            lVar = onScan;
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: eb0.a
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return b.c(str, str2, lVar, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 c(String str, String str2, z30.l lVar, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        b(str, str2, lVar, interfaceC3901q, C3905q3.a(i11 | 1));
        return j0.f45804a;
    }
}
