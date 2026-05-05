package fd0;

import b6.FontWeight;
import com.adjust.sdk.Constants;
import com.adyen.threeds2.R;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.AbstractC2444s1;
import kotlin.C2488d0;
import kotlin.C2489e;
import kotlin.C2491f;
import kotlin.C2498l;
import kotlin.C2502p;
import kotlin.C2512z;
import kotlin.C3376ka;
import kotlin.C3423nc;
import kotlin.C3559x2;
import kotlin.C3804c0;
import kotlin.C3833g1;
import kotlin.C3886n5;
import kotlin.C3905q3;
import kotlin.InterfaceC2451u0;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC2458w0;
import kotlin.InterfaceC2461x0;
import kotlin.InterfaceC2490e0;
import kotlin.InterfaceC2506t;
import kotlin.InterfaceC2509w;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import o4.m;
import t2.x3;
import x5.TextStyle;

/* JADX INFO: compiled from: PayWithPointsComposable.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aG\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\r²\u0006\u000e\u0010\f\u001a\u00020\u00058\n@\nX\u008a\u008e\u0002"}, d2 = {"Lo4/m;", "modifier", "", "points", "amount", "", "isEnabled", "Lkotlin/Function1;", "Ll30/j0;", "onSwitch", "b", "(Lo4/m;Ljava/lang/String;Ljava/lang/String;ZLz30/l;Lz3/q;II)V", "checked", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class f0 {

    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Ll5/x0;", "", "Ll5/u0;", "measurables", "Ll6/c;", "constraints", "Ll5/w0;", "f", "(Ll5/x0;Ljava/util/List;J)Ll5/w0;"}, k = 3, mv = {2, 2, 0})
    public static final class a implements InterfaceC2455v0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2 f29887a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C2512z f29888b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C2502p f29889c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f29890d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2 f29891e;

        /* JADX INFO: renamed from: fd0.f0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ConstraintLayout.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ll5/s1$a;", "Ll30/j0;", "a", "(Ll5/s1$a;)V"}, k = 3, mv = {2, 2, 0})
        static final class C0412a extends kotlin.jvm.internal.u implements z30.l<AbstractC2444s1.a, l30.j0> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ C2512z f29892b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ List f29893c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ Map f29894d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0412a(C2512z c2512z, List list, Map map) {
                super(1);
                this.f29892b = c2512z;
                this.f29893c = list;
                this.f29894d = map;
            }

            public final void a(AbstractC2444s1.a aVar) {
                this.f29892b.h(aVar, this.f29893c, this.f29894d);
            }

            @Override // z30.l
            public /* bridge */ /* synthetic */ l30.j0 invoke(AbstractC2444s1.a aVar) {
                a(aVar);
                return l30.j0.f45804a;
            }
        }

        public a(InterfaceC3848i2 interfaceC3848i2, C2512z c2512z, C2502p c2502p, int i11, InterfaceC3848i2 interfaceC3848i22) {
            this.f29887a = interfaceC3848i2;
            this.f29888b = c2512z;
            this.f29889c = c2502p;
            this.f29890d = i11;
            this.f29891e = interfaceC3848i22;
        }

        @Override // kotlin.InterfaceC2455v0
        public final InterfaceC2458w0 f(InterfaceC2461x0 interfaceC2461x0, List<? extends InterfaceC2451u0> list, long j11) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            this.f29887a.getValue();
            long jI = this.f29888b.i(j11, interfaceC2461x0.getLayoutDirection(), this.f29889c, list, linkedHashMap, this.f29890d);
            this.f29891e.getValue();
            return InterfaceC2461x0.U1(interfaceC2461x0, l6.s.g(jI), l6.s.f(jI), null, new C0412a(this.f29888b, list, linkedHashMap), 4, null);
        }
    }

    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "()V"}, k = 3, mv = {2, 2, 0})
    static final class b extends kotlin.jvm.internal.u implements z30.a<l30.j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2 f29895b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C2502p f29896c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC3848i2 interfaceC3848i2, C2502p c2502p) {
            super(0);
            this.f29895b = interfaceC3848i2;
            this.f29896c = c2502p;
        }

        public final void a() {
            this.f29895b.setValue(Boolean.valueOf(!((Boolean) r0.getValue()).booleanValue()));
            this.f29896c.j(true);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ l30.j0 invoke() {
            a();
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lu5/i0;", "Ll30/j0;", "a", "(Lu5/i0;)V"}, k = 3, mv = {2, 2, 0})
    static final class c extends kotlin.jvm.internal.u implements z30.l<u5.i0, l30.j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C2512z f29897b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C2512z c2512z) {
            super(1);
            this.f29897b = c2512z;
        }

        public final void a(u5.i0 i0Var) {
            C2488d0.a(i0Var, this.f29897b);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(u5.i0 i0Var) {
            a(i0Var);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "(Lz3/q;I)V"}, k = 3, mv = {2, 2, 0})
    public static final class d extends kotlin.jvm.internal.u implements z30.p<InterfaceC3901q, Integer, l30.j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2 f29898b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C2498l f29899c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ z30.a f29900d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f29901e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ String f29902f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ z30.l f29903g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ boolean f29904h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(InterfaceC3848i2 interfaceC3848i2, C2498l c2498l, z30.a aVar, String str, String str2, z30.l lVar, boolean z11) {
            super(2);
            this.f29898b = interfaceC3848i2;
            this.f29899c = c2498l;
            this.f29900d = aVar;
            this.f29901e = str;
            this.f29902f = str2;
            this.f29903g = lVar;
            this.f29904h = z11;
        }

        public final void a(InterfaceC3901q interfaceC3901q, int i11) {
            if ((i11 & 3) == 2 && interfaceC3901q.k()) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(1200550679, i11, -1, "androidx.constraintlayout.compose.ConstraintLayout.<anonymous> (ConstraintLayout.kt:459)");
            }
            this.f29898b.setValue(l30.j0.f45804a);
            int helpersHashCode = this.f29899c.getHelpersHashCode();
            this.f29899c.d();
            C2498l c2498l = this.f29899c;
            interfaceC3901q.Y(1112706617);
            C2498l.b bVarG = c2498l.g();
            C2491f c2491fA = bVarG.a();
            C2491f c2491fB = bVarG.b();
            C2491f c2491fC = bVarG.c();
            C2491f c2491fD = bVarG.d();
            m.Companion companion = o4.m.INSTANCE;
            Object objE = interfaceC3901q.E();
            InterfaceC3901q.Companion companion2 = InterfaceC3901q.INSTANCE;
            if (objE == companion2.a()) {
                objE = e.f29905a;
                interfaceC3901q.w(objE);
            }
            C3559x2.e(s5.d.c(2131165796, interfaceC3901q, 6), "koko mascotte", x3.r(c2498l.e(companion, c2491fA, (z30.l) objE), l6.i.j(64)), v4.r1.INSTANCE.h(), interfaceC3901q, z4.c.f91912g | 3120, 0);
            boolean zX = interfaceC3901q.X(c2491fA);
            Object objE2 = interfaceC3901q.E();
            if (zX || objE2 == companion2.a()) {
                objE2 = new f(c2491fA);
                interfaceC3901q.w(objE2);
            }
            o4.m mVarE = c2498l.e(companion, c2491fB, (z30.l) objE2);
            String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.pay_with_points_title, interfaceC3901q, 6);
            long jG = l6.x.g(16);
            long jG2 = l6.x.g(20);
            C3423nc.o(strB, mVarE, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), jG, new FontWeight(700), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, jG2, null, null, null, 0, 0, null, 16646104, null), interfaceC3901q, 0, 0, 131068);
            boolean zX2 = interfaceC3901q.X(c2491fB) | interfaceC3901q.X(c2491fD);
            Object objE3 = interfaceC3901q.E();
            if (zX2 || objE3 == companion2.a()) {
                objE3 = new g(c2491fB, c2491fD);
                interfaceC3901q.w(objE3);
            }
            o4.m mVarE2 = c2498l.e(companion, c2491fC, (z30.l) objE3);
            String strC = s5.f.c(nl.kruidvat.voordeelkaart.R.string.pay_with_points_subtitle, new Object[]{this.f29901e, this.f29902f}, interfaceC3901q, 6);
            long jG3 = l6.x.g(16);
            long jG4 = l6.x.g(20);
            C3423nc.o(strC, mVarE2, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), jG3, new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, jG4, null, null, null, 0, 0, null, 16646104, null), interfaceC3901q, 0, 0, 131068);
            Object objE4 = interfaceC3901q.E();
            if (objE4 == companion2.a()) {
                objE4 = C3886n5.e(Boolean.valueOf(this.f29904h), null, 2, null);
                interfaceC3901q.w(objE4);
            }
            InterfaceC3848i2 interfaceC3848i2 = (InterfaceC3848i2) objE4;
            boolean zX3 = interfaceC3901q.X(c2491fC);
            Object objE5 = interfaceC3901q.E();
            if (zX3 || objE5 == companion2.a()) {
                objE5 = new h(c2491fC);
                interfaceC3901q.w(objE5);
            }
            o4.m mVarE3 = c2498l.e(companion, c2491fD, (z30.l) objE5);
            boolean zC = f0.c(interfaceC3848i2);
            boolean zX4 = interfaceC3901q.X(this.f29903g);
            Object objE6 = interfaceC3901q.E();
            if (zX4 || objE6 == companion2.a()) {
                objE6 = new i(this.f29903g, interfaceC3848i2);
                interfaceC3901q.w(objE6);
            }
            C3376ka.c(zC, (z30.l) objE6, mVarE3, null, false, null, null, interfaceC3901q, 0, R.styleable.AppCompatTheme_windowFixedHeightMajor);
            interfaceC3901q.R();
            if (this.f29899c.getHelpersHashCode() != helpersHashCode) {
                C3833g1.h(this.f29900d, interfaceC3901q, 6);
            }
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ l30.j0 invoke(InterfaceC3901q interfaceC3901q, Integer num) {
            a(interfaceC3901q, num.intValue());
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: PayWithPointsComposable.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class e implements z30.l<C2489e, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f29905a = new e();

        e() {
        }

        public final void a(C2489e constrainAs) {
            kotlin.jvm.internal.s.i(constrainAs, "$this$constrainAs");
            InterfaceC2490e0.a(constrainAs.getStart(), constrainAs.getParent().getStart(), l6.i.j(16), 0.0f, 4, null);
            InterfaceC2509w.b(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
            InterfaceC2509w.b(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(C2489e c2489e) {
            a(c2489e);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: PayWithPointsComposable.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class f implements z30.l<C2489e, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C2491f f29906a;

        f(C2491f c2491f) {
            this.f29906a = c2491f;
        }

        public final void a(C2489e constrainAs) {
            kotlin.jvm.internal.s.i(constrainAs, "$this$constrainAs");
            InterfaceC2490e0.a(constrainAs.getStart(), this.f29906a.getEnd(), l6.i.j(16), 0.0f, 4, null);
            InterfaceC2509w.b(constrainAs.getTop(), this.f29906a.getTop(), 0.0f, 0.0f, 6, null);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(C2489e c2489e) {
            a(c2489e);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: PayWithPointsComposable.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class g implements z30.l<C2489e, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C2491f f29907a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C2491f f29908b;

        g(C2491f c2491f, C2491f c2491f2) {
            this.f29907a = c2491f;
            this.f29908b = c2491f2;
        }

        public final void a(C2489e constrainAs) {
            kotlin.jvm.internal.s.i(constrainAs, "$this$constrainAs");
            InterfaceC2490e0.a(constrainAs.getStart(), this.f29907a.getStart(), 0.0f, 0.0f, 6, null);
            float f11 = 8;
            InterfaceC2509w.b(constrainAs.getTop(), this.f29907a.getBottom(), l6.i.j(f11), 0.0f, 4, null);
            InterfaceC2490e0.a(constrainAs.getEnd(), this.f29908b.getStart(), l6.i.j(f11), 0.0f, 4, null);
            InterfaceC2509w.b(constrainAs.getBottom(), constrainAs.getParent().getBottom(), l6.i.j(16), 0.0f, 4, null);
            constrainAs.r(InterfaceC2506t.INSTANCE.a());
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(C2489e c2489e) {
            a(c2489e);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: PayWithPointsComposable.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class h implements z30.l<C2489e, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C2491f f29909a;

        h(C2491f c2491f) {
            this.f29909a = c2491f;
        }

        public final void a(C2489e constrainAs) {
            kotlin.jvm.internal.s.i(constrainAs, "$this$constrainAs");
            InterfaceC2509w.b(constrainAs.getTop(), this.f29909a.getTop(), 0.0f, 0.0f, 6, null);
            InterfaceC2509w.b(constrainAs.getBottom(), this.f29909a.getBottom(), 0.0f, 0.0f, 6, null);
            InterfaceC2490e0.a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), l6.i.j(16), 0.0f, 4, null);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(C2489e c2489e) {
            a(c2489e);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: PayWithPointsComposable.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class i implements z30.l<Boolean, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z30.l<Boolean, l30.j0> f29910a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<Boolean> f29911b;

        /* JADX WARN: Multi-variable type inference failed */
        i(z30.l<? super Boolean, l30.j0> lVar, InterfaceC3848i2<Boolean> interfaceC3848i2) {
            this.f29910a = lVar;
            this.f29911b = interfaceC3848i2;
        }

        public final void a(boolean z11) {
            f0.d(this.f29911b, z11);
            this.f29910a.invoke(Boolean.valueOf(f0.c(this.f29911b)));
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(Boolean bool) {
            a(bool.booleanValue());
            return l30.j0.f45804a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:98:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void b(o4.m r22, final java.lang.String r23, final java.lang.String r24, boolean r25, final z30.l<? super java.lang.Boolean, l30.j0> r26, kotlin.InterfaceC3901q r27, final int r28, final int r29) {
        /*
            Method dump skipped, instruction units count: 516
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: fd0.f0.b(o4.m, java.lang.String, java.lang.String, boolean, z30.l, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean c(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 e(o4.m mVar, String str, String str2, boolean z11, z30.l lVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        b(mVar, str, str2, z11, lVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }
}
