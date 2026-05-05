package kotlin;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.platform.c1;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import h5.h0;
import h5.t0;
import kotlin.AbstractC3870l3;
import kotlin.C3480r9;
import kotlin.C3804c0;
import kotlin.C3873m;
import kotlin.C3877m3;
import kotlin.C3881n0;
import kotlin.C3970z5;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import l30.j0;
import l6.e;
import l6.i;
import n2.BorderStroke;
import n2.f0;
import n2.j;
import n5.g;
import o4.k;
import o4.m;
import s4.f;
import t2.s;
import t2.y;
import u5.g0;
import u5.i0;
import u5.w;
import v4.c3;
import v4.e3;
import v4.e4;
import v4.m4;
import v4.r1;
import v4.x2;
import v4.x3;
import w3.q0;
import z30.l;
import z30.p;

/* JADX INFO: renamed from: v3.r9, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Surface.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u001ae\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0089\u0001\u0010\u0016\u001a\u00020\r2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\r0\f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001a5\u0010\u001a\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\u0019H\u0003¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u001f\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u001d\u0010\u001e\"\u001d\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00070\u001f8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Lo4/m;", "modifier", "Lv4/e4;", "shape", "Lv4/r1;", "color", "contentColor", "Ll6/i;", "tonalElevation", "shadowElevation", "Ln2/x;", "border", "Lkotlin/Function0;", "Ll30/j0;", "content", "c", "(Lo4/m;Lv4/e4;JJFFLn2/x;Lz30/p;Lz3/q;II)V", "onClick", "", "enabled", "Lr2/m;", "interactionSource", "d", "(Lz30/a;Lo4/m;ZLv4/e4;JJFFLn2/x;Lr2/m;Lz30/p;Lz3/q;III)V", OTUXParamsKeys.OT_UX_BACKGROUND_COLOR, "", "g", "(Lo4/m;Lv4/e4;JLn2/x;F)Lo4/m;", "elevation", "h", "(JFLz3/q;I)J", "Lz3/l3;", "a", "Lz3/l3;", "getLocalAbsoluteTonalElevation", "()Lz3/l3;", "LocalAbsoluteTonalElevation", "material3"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3480r9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final AbstractC3870l3<i> f79197a = C3881n0.h(null, new z30.a() { // from class: v3.p9
        @Override // z30.a
        public final Object invoke() {
            return C3480r9.b();
        }
    }, 1, null);

    /* JADX INFO: renamed from: v3.r9$a */
    /* JADX INFO: compiled from: Surface.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a implements p<InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ m f79198a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ e4 f79199b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ long f79200c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ float f79201d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ BorderStroke f79202e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ float f79203f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ p<InterfaceC3901q, Integer, j0> f79204g;

        /* JADX INFO: renamed from: v3.r9$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Surface.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class C1168a implements PointerInputEventHandler {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final C1168a f79205a = new C1168a();

            C1168a() {
            }

            @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
            public final Object invoke(h0 h0Var, Continuation<? super j0> continuation) {
                return j0.f45804a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        a(m mVar, e4 e4Var, long j11, float f11, BorderStroke borderStroke, float f12, p<? super InterfaceC3901q, ? super Integer, j0> pVar) {
            this.f79198a = mVar;
            this.f79199b = e4Var;
            this.f79200c = j11;
            this.f79201d = f11;
            this.f79202e = borderStroke;
            this.f79203f = f12;
            this.f79204g = pVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final j0 c(i0 i0Var) {
            g0.Z(i0Var, true);
            return j0.f45804a;
        }

        public final void b(InterfaceC3901q interfaceC3901q, int i11) {
            if (!interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(421772006, i11, -1, "androidx.compose.material3.Surface.<anonymous> (Surface.kt:110)");
            }
            m mVarG = C3480r9.g(this.f79198a, this.f79199b, C3480r9.h(this.f79200c, this.f79201d, interfaceC3901q, 0), this.f79202e, ((e) interfaceC3901q.Q(c1.h())).O1(this.f79203f));
            Object objE = interfaceC3901q.E();
            InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
            if (objE == companion.a()) {
                objE = new l() { // from class: v3.q9
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return C3480r9.a.c((i0) obj);
                    }
                };
                interfaceC3901q.w(objE);
            }
            m mVarC = w.c(mVarG, false, (l) objE);
            j0 j0Var = j0.f45804a;
            Object objE2 = interfaceC3901q.E();
            if (objE2 == companion.a()) {
                objE2 = C1168a.f79205a;
                interfaceC3901q.w(objE2);
            }
            m mVarC2 = t0.c(mVarC, j0Var, (PointerInputEventHandler) objE2);
            p<InterfaceC3901q, Integer, j0> pVar = this.f79204g;
            InterfaceC2455v0 interfaceC2455v0I = s.i(o4.e.INSTANCE.o(), true);
            int iA = C3873m.a(interfaceC3901q, 0);
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            m mVarE = k.e(interfaceC3901q, mVarC2);
            g.Companion companion2 = g.INSTANCE;
            z30.a<g> aVarB = companion2.b();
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
            p<g, Integer, j0> pVarC = companion2.c();
            if (interfaceC3901qC.getInserting() || !kotlin.jvm.internal.s.e(interfaceC3901qC.E(), Integer.valueOf(iA))) {
                interfaceC3901qC.w(Integer.valueOf(iA));
                interfaceC3901qC.f(Integer.valueOf(iA), pVarC);
            }
            C3970z5.i(interfaceC3901qC, mVarE, companion2.e());
            y yVar = y.f70889a;
            pVar.invoke(interfaceC3901q, 0);
            interfaceC3901q.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(InterfaceC3901q interfaceC3901q, Integer num) {
            b(interfaceC3901q, num.intValue());
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: v3.r9$b */
    /* JADX INFO: compiled from: Surface.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b implements p<InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ m f79206a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ e4 f79207b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ long f79208c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ float f79209d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ BorderStroke f79210e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ r2.m f79211f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ boolean f79212g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ z30.a<j0> f79213h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ float f79214i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ p<InterfaceC3901q, Integer, j0> f79215j;

        /* JADX WARN: Multi-variable type inference failed */
        b(m mVar, e4 e4Var, long j11, float f11, BorderStroke borderStroke, r2.m mVar2, boolean z11, z30.a<j0> aVar, float f12, p<? super InterfaceC3901q, ? super Integer, j0> pVar) {
            this.f79206a = mVar;
            this.f79207b = e4Var;
            this.f79208c = j11;
            this.f79209d = f11;
            this.f79210e = borderStroke;
            this.f79211f = mVar2;
            this.f79212g = z11;
            this.f79213h = aVar;
            this.f79214i = f12;
            this.f79215j = pVar;
        }

        public final void a(InterfaceC3901q interfaceC3901q, int i11) {
            if (!interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(849208527, i11, -1, "androidx.compose.material3.Surface.<anonymous> (Surface.kt:215)");
            }
            m mVarC = q0.c(f0.l(C3480r9.g(C3279e3.h(this.f79206a), this.f79207b, C3480r9.h(this.f79208c, this.f79209d, interfaceC3901q, 0), this.f79210e, ((e) interfaceC3901q.Q(c1.h())).O1(this.f79214i)), this.f79211f, C3507t6.e(false, 0.0f, 0L, 7, null), this.f79212g, null, null, this.f79213h, 24, null), null, 1, null);
            p<InterfaceC3901q, Integer, j0> pVar = this.f79215j;
            InterfaceC2455v0 interfaceC2455v0I = s.i(o4.e.INSTANCE.o(), true);
            int iA = C3873m.a(interfaceC3901q, 0);
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            m mVarE = k.e(interfaceC3901q, mVarC);
            g.Companion companion = g.INSTANCE;
            z30.a<g> aVarB = companion.b();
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0I, companion.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion.f());
            p<g, Integer, j0> pVarC = companion.c();
            if (interfaceC3901qC.getInserting() || !kotlin.jvm.internal.s.e(interfaceC3901qC.E(), Integer.valueOf(iA))) {
                interfaceC3901qC.w(Integer.valueOf(iA));
                interfaceC3901qC.f(Integer.valueOf(iA), pVarC);
            }
            C3970z5.i(interfaceC3901qC, mVarE, companion.e());
            y yVar = y.f70889a;
            pVar.invoke(interfaceC3901q, 0);
            interfaceC3901q.y();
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final i b() {
        return i.d(i.j(0));
    }

    public static final void c(m mVar, e4 e4Var, long j11, long j12, float f11, float f12, BorderStroke borderStroke, p<? super InterfaceC3901q, ? super Integer, j0> pVar, InterfaceC3901q interfaceC3901q, int i11, int i12) {
        if ((i12 & 1) != 0) {
            mVar = m.INSTANCE;
        }
        if ((i12 & 2) != 0) {
            e4Var = x3.a();
        }
        if ((i12 & 4) != 0) {
            j11 = C3294f3.f77854a.a(interfaceC3901q, 6).getSurface();
        }
        if ((i12 & 8) != 0) {
            j12 = C3292f1.g(j11, interfaceC3901q, (i11 >> 6) & 14);
        }
        if ((i12 & 16) != 0) {
            f11 = i.j(0);
        }
        if ((i12 & 32) != 0) {
            f12 = i.j(0);
        }
        if ((i12 & 64) != 0) {
            borderStroke = null;
        }
        if (C3804c0.m()) {
            C3804c0.q(-1093433818, i11, -1, "androidx.compose.material3.Surface (Surface.kt:104)");
        }
        AbstractC3870l3<i> abstractC3870l3 = f79197a;
        float fJ = i.j(((i) interfaceC3901q.Q(abstractC3870l3)).getValue() + f11);
        C3881n0.d(new C3877m3[]{C3412n1.a().d(r1.j(j12)), abstractC3870l3.d(i.d(fJ))}, h4.m.e(421772006, true, new a(mVar, e4Var, j11, fJ, borderStroke, f12, pVar), interfaceC3901q, 54), interfaceC3901q, C3877m3.f91614i | 48);
        if (C3804c0.m()) {
            C3804c0.p();
        }
    }

    public static final void d(z30.a<j0> aVar, m mVar, boolean z11, e4 e4Var, long j11, long j12, float f11, float f12, BorderStroke borderStroke, r2.m mVar2, p<? super InterfaceC3901q, ? super Integer, j0> pVar, InterfaceC3901q interfaceC3901q, int i11, int i12, int i13) {
        m mVar3 = (i13 & 2) != 0 ? m.INSTANCE : mVar;
        boolean z12 = (i13 & 4) != 0 ? true : z11;
        e4 e4VarA = (i13 & 8) != 0 ? x3.a() : e4Var;
        long surface = (i13 & 16) != 0 ? C3294f3.f77854a.a(interfaceC3901q, 6).getSurface() : j11;
        long jG = (i13 & 32) != 0 ? C3292f1.g(surface, interfaceC3901q, (i11 >> 12) & 14) : j12;
        float fJ = (i13 & 64) != 0 ? i.j(0) : f11;
        float fJ2 = (i13 & 128) != 0 ? i.j(0) : f12;
        BorderStroke borderStroke2 = (i13 & 256) != 0 ? null : borderStroke;
        r2.m mVar4 = (i13 & 512) == 0 ? mVar2 : null;
        if (C3804c0.m()) {
            C3804c0.q(-1472753265, i11, i12, "androidx.compose.material3.Surface (Surface.kt:207)");
        }
        if (mVar4 == null) {
            interfaceC3901q.Y(-1701037204);
            Object objE = interfaceC3901q.E();
            if (objE == InterfaceC3901q.INSTANCE.a()) {
                objE = r2.l.a();
                interfaceC3901q.w(objE);
            }
            mVar4 = (r2.m) objE;
        } else {
            interfaceC3901q.Y(2023337163);
        }
        interfaceC3901q.R();
        AbstractC3870l3<i> abstractC3870l3 = f79197a;
        float fJ3 = i.j(((i) interfaceC3901q.Q(abstractC3870l3)).getValue() + fJ);
        C3881n0.d(new C3877m3[]{C3412n1.a().d(r1.j(jG)), abstractC3870l3.d(i.d(fJ3))}, h4.m.e(849208527, true, new b(mVar3, e4VarA, surface, fJ3, borderStroke2, mVar4, z12, aVar, fJ2, pVar), interfaceC3901q, 54), interfaceC3901q, C3877m3.f91614i | 48);
        if (C3804c0.m()) {
            C3804c0.p();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m g(m mVar, e4 e4Var, long j11, BorderStroke borderStroke, float f11) {
        e4 e4Var2;
        m mVarD;
        if (f11 > 0.0f) {
            e4Var2 = e4Var;
            mVarD = c3.d(m.INSTANCE, (124895 & 1) != 0 ? 1.0f : 0.0f, (124895 & 2) != 0 ? 1.0f : 0.0f, (124895 & 4) == 0 ? 0.0f : 1.0f, (124895 & 8) != 0 ? 0.0f : 0.0f, (124895 & 16) != 0 ? 0.0f : 0.0f, (124895 & 32) != 0 ? 0.0f : f11, (124895 & 64) != 0 ? 0.0f : 0.0f, (124895 & 128) != 0 ? 0.0f : 0.0f, (124895 & 256) == 0 ? 0.0f : 0.0f, (124895 & 512) != 0 ? 8.0f : 0.0f, (124895 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? m4.INSTANCE.a() : 0L, (124895 & 2048) != 0 ? x3.a() : e4Var2, (124895 & 4096) != 0 ? false : false, (124895 & 8192) != 0 ? null : null, (124895 & 16384) != 0 ? e3.a() : 0L, (32768 & 124895) != 0 ? e3.a() : 0L, (124895 & WXMediaMessage.THUMB_LENGTH_LIMIT) != 0 ? x2.INSTANCE.a() : 0);
        } else {
            e4Var2 = e4Var;
            mVarD = m.INSTANCE;
        }
        return f.a(j.c(mVar.x(mVarD).x(borderStroke != null ? n2.p.g(m.INSTANCE, borderStroke, e4Var2) : m.INSTANCE), j11, e4Var2), e4Var2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long h(long j11, float f11, InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(-2079918090, i11, -1, "androidx.compose.material3.surfaceColorAtElevation (Surface.kt:478)");
        }
        long jE = C3292f1.e(C3294f3.f77854a.a(interfaceC3901q, 6), j11, f11, interfaceC3901q, (i11 << 3) & 1008);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return jE;
    }
}
