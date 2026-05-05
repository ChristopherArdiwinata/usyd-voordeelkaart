package kotlin;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.c1;
import b6.FontWeight;
import com.adjust.sdk.Constants;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import f70.o0;
import f70.y0;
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
import kotlin.C3559x2;
import kotlin.C3804c0;
import kotlin.C3833g1;
import kotlin.C3837g5;
import kotlin.C3873m;
import kotlin.C3886n5;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2223m;
import kotlin.InterfaceC2451u0;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC2458w0;
import kotlin.InterfaceC2461x0;
import kotlin.InterfaceC2490e0;
import kotlin.InterfaceC2506t;
import kotlin.InterfaceC2509w;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.u;
import l30.j0;
import l30.v;
import l6.i;
import l6.x;
import n5.g;
import o4.e;
import o4.k;
import o4.m;
import t2.e3;
import t2.f0;
import t2.j;
import t2.q3;
import t2.u3;
import t2.x3;
import u5.g0;
import u5.i0;
import u5.w;
import v4.r1;
import x5.SpanStyle;
import x5.TextStyle;
import x5.e;
import z30.l;
import z30.p;
import z30.q;

/* JADX INFO: compiled from: KVToast.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aQ\u0010\f\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0007¢\u0006\u0004\b\f\u0010\r\u001a\u0091\u0001\u0010\u001a\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0010\u001a\u00020\u000f2\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u00022\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0016\u001a\u00020\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u00142\b\b\u0002\u0010\u0018\u001a\u00020\u00142\b\b\u0002\u0010\u0019\u001a\u00020\u00142\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0007¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u0081\u0001\u0010\u001d\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0001\u0010\u0010\u001a\u00020\u000f2\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u00022\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0016\u001a\u00020\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u00142\b\b\u0002\u0010\u0018\u001a\u00020\u00142\b\b\u0002\u0010\u0019\u001a\u00020\u00142\u0010\b\u0002\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bH\u0007¢\u0006\u0004\b\u001d\u0010\u001e\u001au\u0010!\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010 \u001a\u0004\u0018\u00010\u001f2\u0006\u0010\u000e\u001a\u00020\u00022\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0016\u001a\u00020\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u00142\b\b\u0002\u0010\u0018\u001a\u00020\u00142\b\b\u0002\u0010\u0019\u001a\u00020\u00142\b\b\u0002\u0010\u0005\u001a\u00020\u00042\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0007¢\u0006\u0004\b!\u0010\"\u001aq\u0010$\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010 \u001a\u00020\u001f2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u001f2\b\b\u0002\u0010\u0016\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u00142\b\b\u0002\u0010\u0018\u001a\u00020\u00142\b\b\u0002\u0010\u0019\u001a\u00020\u00142\u0010\b\u0002\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bH\u0007¢\u0006\u0004\b$\u0010%\u001ae\u0010+\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010'\u001a\u00020&2\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0016\u001a\u00020\u00142\u0010\b\u0002\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\b\b\u0002\u0010(\u001a\u00020\u00022\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\t0)H\u0003¢\u0006\u0004\b+\u0010,¨\u0006-"}, d2 = {"Lo4/m;", "modifier", "", "visible", "", "durationMs", "Lo4/e$c;", "appearedFrom", "Lkotlin/Function0;", "Ll30/j0;", "onDismiss", "content", m20.a.f49006c, "(Lo4/m;ZJLo4/e$c;Lz30/a;Lz30/p;Lz3/q;II)V", "show", "", OTUXParamsKeys.OT_UX_TITLE, "", "subtitlesList", "annotatedStringSubtitle", "Ll6/i;", "topCorner", "bottomCorner", "topPadding", "bottomPadding", "horizontalPadding", "o", "(Lo4/m;ZJILjava/util/List;ZFFFFFLz30/a;Lz3/q;III)V", "onClick", "n", "(Lo4/m;ILjava/util/List;ZFFFFFLz30/a;Lz3/q;II)V", "", "text", "u", "(Lo4/m;Ljava/lang/String;ZFFFFFJLz30/a;Lz3/q;II)V", "subtext", "t", "(Lo4/m;Ljava/lang/String;Ljava/lang/String;FFFFFLz30/a;Lz3/q;II)V", "Lv4/r1;", "color", "isError", "Lkotlin/Function1;", "Lt2/x;", "A", "(Lo4/m;JFFLz30/a;ZLz30/q;Lz3/q;II)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class eg {

    /* JADX INFO: compiled from: KVToast.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a implements l<C2489e, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f71803a = new a();

        a() {
        }

        public final void a(C2489e constrainAs) {
            s.i(constrainAs, "$this$constrainAs");
            InterfaceC2509w.b(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
            InterfaceC2490e0.a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(C2489e c2489e) {
            a(c2489e);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: KVToast.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b implements l<C2489e, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C2491f f71804a;

        b(C2491f c2491f) {
            this.f71804a = c2491f;
        }

        public final void a(C2489e constrainAs) {
            s.i(constrainAs, "$this$constrainAs");
            InterfaceC2509w.b(constrainAs.getTop(), this.f71804a.getTop(), 0.0f, 0.0f, 6, null);
            InterfaceC2490e0.a(constrainAs.getStart(), this.f71804a.getEnd(), i.j(8), 0.0f, 4, null);
            InterfaceC2490e0.a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
            constrainAs.r(InterfaceC2506t.INSTANCE.a());
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(C2489e c2489e) {
            a(c2489e);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: KVToast.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class c implements l<C2489e, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C2491f f71805a;

        c(C2491f c2491f) {
            this.f71805a = c2491f;
        }

        public final void a(C2489e constrainAs) {
            s.i(constrainAs, "$this$constrainAs");
            InterfaceC2490e0.a(constrainAs.getStart(), this.f71805a.getStart(), 0.0f, 0.0f, 6, null);
            InterfaceC2509w.b(constrainAs.getTop(), this.f71805a.getBottom(), i.j((float) 0.5d), 0.0f, 4, null);
            InterfaceC2490e0.a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
            constrainAs.r(InterfaceC2506t.INSTANCE.a());
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(C2489e c2489e) {
            a(c2489e);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Ll5/x0;", "", "Ll5/u0;", "measurables", "Ll6/c;", "constraints", "Ll5/w0;", "f", "(Ll5/x0;Ljava/util/List;J)Ll5/w0;"}, k = 3, mv = {2, 2, 0})
    public static final class d implements InterfaceC2455v0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2 f71806a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C2512z f71807b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C2502p f71808c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f71809d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2 f71810e;

        /* JADX INFO: compiled from: ConstraintLayout.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ll5/s1$a;", "Ll30/j0;", "a", "(Ll5/s1$a;)V"}, k = 3, mv = {2, 2, 0})
        static final class a extends u implements l<AbstractC2444s1.a, j0> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ C2512z f71811b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ List f71812c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ Map f71813d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C2512z c2512z, List list, Map map) {
                super(1);
                this.f71811b = c2512z;
                this.f71812c = list;
                this.f71813d = map;
            }

            public final void a(AbstractC2444s1.a aVar) {
                this.f71811b.h(aVar, this.f71812c, this.f71813d);
            }

            @Override // z30.l
            public /* bridge */ /* synthetic */ j0 invoke(AbstractC2444s1.a aVar) {
                a(aVar);
                return j0.f45804a;
            }
        }

        public d(InterfaceC3848i2 interfaceC3848i2, C2512z c2512z, C2502p c2502p, int i11, InterfaceC3848i2 interfaceC3848i22) {
            this.f71806a = interfaceC3848i2;
            this.f71807b = c2512z;
            this.f71808c = c2502p;
            this.f71809d = i11;
            this.f71810e = interfaceC3848i22;
        }

        @Override // kotlin.InterfaceC2455v0
        public final InterfaceC2458w0 f(InterfaceC2461x0 interfaceC2461x0, List<? extends InterfaceC2451u0> list, long j11) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            this.f71806a.getValue();
            long jI = this.f71807b.i(j11, interfaceC2461x0.getLayoutDirection(), this.f71808c, list, linkedHashMap, this.f71809d);
            this.f71810e.getValue();
            return InterfaceC2461x0.U1(interfaceC2461x0, l6.s.g(jI), l6.s.f(jI), null, new a(this.f71807b, list, linkedHashMap), 4, null);
        }
    }

    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "()V"}, k = 3, mv = {2, 2, 0})
    static final class e extends u implements z30.a<j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2 f71814b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C2502p f71815c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(InterfaceC3848i2 interfaceC3848i2, C2502p c2502p) {
            super(0);
            this.f71814b = interfaceC3848i2;
            this.f71815c = c2502p;
        }

        public final void a() {
            this.f71814b.setValue(Boolean.valueOf(!((Boolean) r0.getValue()).booleanValue()));
            this.f71815c.j(true);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ j0 invoke() {
            a();
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lu5/i0;", "Ll30/j0;", "a", "(Lu5/i0;)V"}, k = 3, mv = {2, 2, 0})
    static final class f extends u implements l<i0, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C2512z f71816b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(C2512z c2512z) {
            super(1);
            this.f71816b = c2512z;
        }

        public final void a(i0 i0Var) {
            C2488d0.a(i0Var, this.f71816b);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(i0 i0Var) {
            a(i0Var);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "(Lz3/q;I)V"}, k = 3, mv = {2, 2, 0})
    public static final class g extends u implements p<InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2 f71817b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C2498l f71818c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ z30.a f71819d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f71820e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ List f71821f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ boolean f71822g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(InterfaceC3848i2 interfaceC3848i2, C2498l c2498l, z30.a aVar, int i11, List list, boolean z11) {
            super(2);
            this.f71817b = interfaceC3848i2;
            this.f71818c = c2498l;
            this.f71819d = aVar;
            this.f71820e = i11;
            this.f71821f = list;
            this.f71822g = z11;
        }

        public final void a(InterfaceC3901q interfaceC3901q, int i11) {
            int iQ;
            if ((i11 & 3) == 2 && interfaceC3901q.k()) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(1200550679, i11, -1, "androidx.constraintlayout.compose.ConstraintLayout.<anonymous> (ConstraintLayout.kt:459)");
            }
            this.f71817b.setValue(j0.f45804a);
            int helpersHashCode = this.f71818c.getHelpersHashCode();
            this.f71818c.d();
            C2498l c2498l = this.f71818c;
            interfaceC3901q.Y(531885985);
            C2498l.b bVarG = c2498l.g();
            C2491f c2491fA = bVarG.a();
            C2491f c2491fB = bVarG.b();
            C2491f c2491fC = bVarG.c();
            m.Companion companion = m.INSTANCE;
            Object objE = interfaceC3901q.E();
            InterfaceC3901q.Companion companion2 = InterfaceC3901q.INSTANCE;
            if (objE == companion2.a()) {
                objE = a.f71803a;
                interfaceC3901q.w(objE);
            }
            C3019f4.b(c2498l.e(companion, c2491fA, (l) objE), 0.0f, 0L, 0L, 0L, null, interfaceC3901q, 0, 62);
            boolean zX = interfaceC3901q.X(c2491fA);
            Object objE2 = interfaceC3901q.E();
            if (zX || objE2 == companion2.a()) {
                objE2 = new b(c2491fA);
                interfaceC3901q.w(objE2);
            }
            m mVarE = c2498l.e(companion, c2491fB, (l) objE2);
            String strB = s5.f.b(this.f71820e, interfaceC3901q, 0);
            long jG = x.g(16);
            long jG2 = x.g(20);
            int i12 = 0;
            C3423nc.o(strB, mVarE, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), jG, FontWeight.INSTANCE.k(), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, jG2, null, null, null, 0, 0, null, 16646104, null), interfaceC3901q, 0, 0, 131068);
            InterfaceC3901q interfaceC3901q2 = interfaceC3901q;
            List list = this.f71821f;
            if (list == null || list.isEmpty()) {
                interfaceC3901q2.Y(527034546);
            } else {
                interfaceC3901q2.Y(532765299);
                Context context = (Context) interfaceC3901q2.Q(AndroidCompositionLocals_androidKt.d());
                Object objE3 = interfaceC3901q2.E();
                if (objE3 == companion2.a()) {
                    e.b bVar = new e.b(0, 1, null);
                    for (Object obj : this.f71821f) {
                        int i13 = i12 + 1;
                        if (i12 < 0) {
                            kotlin.collections.u.x();
                        }
                        int iIntValue = ((Number) obj).intValue();
                        if (i12 == 0) {
                            iQ = bVar.q(new SpanStyle(ce0.a.u0(), x.g(13), FontWeight.INSTANCE.h(), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, null, 65496, null));
                            try {
                                String string = context.getString(iIntValue);
                                s.h(string, "getString(...)");
                                bVar.h(string);
                                bVar.h(" ");
                                j0 j0Var = j0.f45804a;
                            } finally {
                                bVar.n(iQ);
                            }
                        } else if (this.f71822g) {
                            iQ = bVar.q(new SpanStyle(ce0.a.u0(), x.g(13), FontWeight.INSTANCE.k(), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, null, 65496, null));
                            try {
                                String string2 = context.getString(iIntValue);
                                s.h(string2, "getString(...)");
                                bVar.h(string2);
                                if (i12 < this.f71821f.size() - 1) {
                                    bVar.h(" ");
                                }
                                j0 j0Var2 = j0.f45804a;
                                bVar.n(iQ);
                            } finally {
                            }
                        } else {
                            iQ = bVar.q(new SpanStyle(ce0.a.u0(), x.g(13), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, null, 65496, null));
                            try {
                                String string3 = context.getString(iIntValue);
                                s.h(string3, "getString(...)");
                                bVar.h(string3);
                                if (i12 < this.f71821f.size() - 1) {
                                    bVar.h(" ");
                                }
                                j0 j0Var3 = j0.f45804a;
                            } finally {
                            }
                        }
                        i12 = i13;
                    }
                    objE3 = bVar.r();
                    interfaceC3901q2.w(objE3);
                }
                x5.e eVar = (x5.e) objE3;
                m.Companion companion3 = m.INSTANCE;
                boolean zX2 = interfaceC3901q2.X(c2491fB);
                Object objE4 = interfaceC3901q2.E();
                if (zX2 || objE4 == InterfaceC3901q.INSTANCE.a()) {
                    objE4 = new c(c2491fB);
                    interfaceC3901q2.w(objE4);
                }
                m mVarE2 = c2498l.e(companion3, c2491fC, (l) objE4);
                long jG3 = x.g(13);
                long jG4 = x.g(16);
                C3423nc.p(eVar, mVarE2, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 2, null, null, new TextStyle(ce0.a.u0(), jG3, new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, jG4, null, null, null, 0, 0, null, 16646104, null), interfaceC3901q, 6, 196608, 229372);
                interfaceC3901q2 = interfaceC3901q;
            }
            interfaceC3901q2.R();
            interfaceC3901q2.R();
            if (this.f71818c.getHelpersHashCode() != helpersHashCode) {
                C3833g1.h(this.f71819d, interfaceC3901q2, 6);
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

    /* JADX INFO: compiled from: KVToast.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.common.KVToastKt$KVToast$1$1", f = "KVToast.kt", l = {64}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class h extends kotlin.coroutines.jvm.internal.m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f71823a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f71824b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ long f71825c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ z30.a<j0> f71826d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(boolean z11, long j11, z30.a<j0> aVar, Continuation<? super h> continuation) {
            super(2, continuation);
            this.f71824b = z11;
            this.f71825c = j11;
            this.f71826d = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new h(this.f71824b, this.f71825c, this.f71826d, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((h) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f71823a;
            if (i11 == 0) {
                v.b(obj);
                if (this.f71824b) {
                    long j11 = this.f71825c;
                    this.f71823a = 1;
                    if (y0.b(j11, this) == objF) {
                        return objF;
                    }
                }
                return j0.f45804a;
            }
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            this.f71826d.invoke();
            return j0.f45804a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:123:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final void A(o4.m r18, final long r19, float r21, float r22, z30.a<l30.j0> r23, boolean r24, final z30.q<? super t2.x, ? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r25, kotlin.InterfaceC3901q r26, final int r27, final int r28) {
        /*
            Method dump skipped, instruction units count: 498
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.eg.A(o4.m, long, float, float, z30.a, boolean, z30.q, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 B(boolean z11, i0 semantics) {
        s.i(semantics, "$this$semantics");
        g0.k0(semantics, z11 ? u5.i.INSTANCE.a() : u5.i.INSTANCE.b());
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 C(m mVar, long j11, float f11, float f12, z30.a aVar, boolean z11, q qVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        A(mVar, j11, f11, f12, aVar, z11, qVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0195  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void D(o4.m r26, final boolean r27, long r28, o4.e.c r30, final z30.a<l30.j0> r31, final z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r32, kotlin.InterfaceC3901q r33, final int r34, final int r35) {
        /*
            Method dump skipped, instruction units count: 420
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.eg.D(o4.m, boolean, long, o4.e$c, z30.a, z30.p, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 E(p pVar, InterfaceC2223m AnimatedVisibility, InterfaceC3901q interfaceC3901q, int i11) {
        s.i(AnimatedVisibility, "$this$AnimatedVisibility");
        if (C3804c0.m()) {
            C3804c0.q(-1620874560, i11, -1, "nl.kruidvat.customer.app.ui.common.KVToast.<anonymous> (KVToast.kt:74)");
        }
        pVar.invoke(interfaceC3901q, 0);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 F(m mVar, boolean z11, long j11, e.c cVar, z30.a aVar, p pVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        D(mVar, z11, j11, cVar, aVar, pVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:147:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0112  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void n(o4.m r25, final int r26, final java.util.List<java.lang.Integer> r27, boolean r28, float r29, float r30, float r31, float r32, float r33, z30.a<l30.j0> r34, kotlin.InterfaceC3901q r35, final int r36, final int r37) {
        /*
            Method dump skipped, instruction units count: 543
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.eg.n(o4.m, int, java.util.List, boolean, float, float, float, float, float, z30.a, z3.q, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:168:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x011a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void o(o4.m r31, final boolean r32, long r33, final int r35, java.util.List<java.lang.Integer> r36, boolean r37, float r38, float r39, float r40, float r41, float r42, final z30.a<l30.j0> r43, kotlin.InterfaceC3901q r44, final int r45, final int r46, final int r47) {
        /*
            Method dump skipped, instruction units count: 655
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.eg.o(o4.m, boolean, long, int, java.util.List, boolean, float, float, float, float, float, z30.a, z3.q, int, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 p(m mVar, int i11, List list, boolean z11, float f11, float f12, float f13, float f14, float f15, z30.a aVar, InterfaceC3901q interfaceC3901q, int i12) {
        if (interfaceC3901q.q((i12 & 3) != 2, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-2025651143, i12, -1, "nl.kruidvat.customer.app.ui.common.KVConfirmationToast.<anonymous> (KVToast.kt:98)");
            }
            n(mVar, i11, list, z11, f11, f12, f13, f14, f15, aVar, interfaceC3901q, 0, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 q(m mVar, boolean z11, long j11, int i11, List list, boolean z12, float f11, float f12, float f13, float f14, float f15, z30.a aVar, int i12, int i13, int i14, InterfaceC3901q interfaceC3901q, int i15) {
        o(mVar, z11, j11, i11, list, z12, f11, f12, f13, f14, f15, aVar, interfaceC3901q, C3905q3.a(i12 | 1), C3905q3.a(i13), i14);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 r(float f11, float f12, float f13, int i11, List list, boolean z11, t2.x KVMessageContainer, InterfaceC3901q interfaceC3901q, int i12) {
        s.i(KVMessageContainer, "$this$KVMessageContainer");
        if (interfaceC3901q.q((i12 & 17) != 16, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(786225639, i12, -1, "nl.kruidvat.customer.app.ui.common.KVConfirmation.<anonymous> (KVToast.kt:134)");
            }
            m mVarP = e3.p(e3.r(x3.h(m.INSTANCE, 0.0f, 1, null), 0.0f, f11, 0.0f, f12, 5, null), f13, 0.0f, 2, null);
            interfaceC3901q.Y(-1003410150);
            interfaceC3901q.Y(212064437);
            interfaceC3901q.R();
            l6.e eVar = (l6.e) interfaceC3901q.Q(c1.h());
            Object objE = interfaceC3901q.E();
            InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
            if (objE == companion.a()) {
                objE = new C2512z(eVar);
                interfaceC3901q.w(objE);
            }
            C2512z c2512z = (C2512z) objE;
            Object objE2 = interfaceC3901q.E();
            if (objE2 == companion.a()) {
                objE2 = new C2498l();
                interfaceC3901q.w(objE2);
            }
            C2498l c2498l = (C2498l) objE2;
            Object objE3 = interfaceC3901q.E();
            if (objE3 == companion.a()) {
                objE3 = C3886n5.e(Boolean.FALSE, null, 2, null);
                interfaceC3901q.w(objE3);
            }
            InterfaceC3848i2 interfaceC3848i2 = (InterfaceC3848i2) objE3;
            Object objE4 = interfaceC3901q.E();
            if (objE4 == companion.a()) {
                objE4 = new C2502p(c2498l);
                interfaceC3901q.w(objE4);
            }
            C2502p c2502p = (C2502p) objE4;
            Object objE5 = interfaceC3901q.E();
            if (objE5 == companion.a()) {
                objE5 = C3837g5.i(j0.f45804a, C3837g5.k());
                interfaceC3901q.w(objE5);
            }
            InterfaceC3848i2 interfaceC3848i22 = (InterfaceC3848i2) objE5;
            boolean zG = interfaceC3901q.G(c2512z) | interfaceC3901q.d(257);
            Object objE6 = interfaceC3901q.E();
            if (zG || objE6 == companion.a()) {
                Object dVar = new d(interfaceC3848i22, c2512z, c2502p, 257, interfaceC3848i2);
                interfaceC3901q.w(dVar);
                objE6 = dVar;
            }
            InterfaceC2455v0 interfaceC2455v0 = (InterfaceC2455v0) objE6;
            Object objE7 = interfaceC3901q.E();
            if (objE7 == companion.a()) {
                objE7 = new e(interfaceC3848i2, c2502p);
                interfaceC3901q.w(objE7);
            }
            z30.a aVar = (z30.a) objE7;
            boolean zG2 = interfaceC3901q.G(c2512z);
            Object objE8 = interfaceC3901q.E();
            if (zG2 || objE8 == companion.a()) {
                objE8 = new f(c2512z);
                interfaceC3901q.w(objE8);
            }
            C2403i0.a(w.d(mVarP, false, (l) objE8, 1, null), h4.m.e(1200550679, true, new g(interfaceC3848i22, c2498l, aVar, i11, list, z11), interfaceC3901q, 54), interfaceC2455v0, interfaceC3901q, 48, 0);
            interfaceC3901q.R();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 s(m mVar, int i11, List list, boolean z11, float f11, float f12, float f13, float f14, float f15, z30.a aVar, int i12, int i13, InterfaceC3901q interfaceC3901q, int i14) {
        n(mVar, i11, list, z11, f11, f12, f13, f14, f15, aVar, interfaceC3901q, C3905q3.a(i12 | 1), i13);
        return j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:138:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0122  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void t(o4.m r24, final java.lang.String r25, java.lang.String r26, float r27, float r28, float r29, float r30, float r31, z30.a<l30.j0> r32, kotlin.InterfaceC3901q r33, final int r34, final int r35) {
        /*
            Method dump skipped, instruction units count: 507
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.eg.t(o4.m, java.lang.String, java.lang.String, float, float, float, float, float, z30.a, z3.q, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:148:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0119  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void u(o4.m r25, final java.lang.String r26, final boolean r27, float r28, float r29, float r30, float r31, float r32, long r33, final z30.a<l30.j0> r35, kotlin.InterfaceC3901q r36, final int r37, final int r38) {
        /*
            Method dump skipped, instruction units count: 579
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.eg.u(o4.m, java.lang.String, boolean, float, float, float, float, float, long, z30.a, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 v(m mVar, String str, boolean z11, float f11, float f12, float f13, float f14, float f15, long j11, z30.a aVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        u(mVar, str, z11, f11, f12, f13, f14, f15, j11, aVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 w(String str, m mVar, float f11, float f12, float f13, float f14, float f15, z30.a aVar, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1135313416, i11, -1, "nl.kruidvat.customer.app.ui.common.KVErrorToast.<anonymous> (KVToast.kt:265)");
            }
            t(mVar, str, null, f11, f12, f13, f14, f15, aVar, interfaceC3901q, 0, 4);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 x(m mVar, String str, boolean z11, float f11, float f12, float f13, float f14, float f15, long j11, z30.a aVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        u(mVar, str, z11, f11, f12, f13, f14, f15, j11, aVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 y(float f11, float f12, float f13, String str, String str2, t2.x KVMessageContainer, InterfaceC3901q interfaceC3901q, int i11) {
        s.i(KVMessageContainer, "$this$KVMessageContainer");
        if (interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1722576809, i11, -1, "nl.kruidvat.customer.app.ui.common.KVError.<anonymous> (KVToast.kt:298)");
            }
            m.Companion companion = m.INSTANCE;
            m mVarP = e3.p(e3.r(x3.h(companion, 0.0f, 1, null), 0.0f, f11, 0.0f, f12, 5, null), f13, 0.0f, 2, null);
            e.Companion companion2 = o4.e.INSTANCE;
            e.c cVarI = companion2.i();
            j jVar = j.f70622a;
            InterfaceC2455v0 interfaceC2455v0B = q3.b(jVar.j(), cVarI, interfaceC3901q, 48);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            m mVarE = k.e(interfaceC3901q, mVarP);
            g.Companion companion3 = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion3.b();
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0B, companion3.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion3.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion3.c());
            C3970z5.g(interfaceC3901qC, companion3.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion3.e());
            u3 u3Var = u3.f70811a;
            C3559x2.e(s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.ic_warning, interfaceC3901q, 6), null, e3.n(companion, i.j(16)), r1.INSTANCE.h(), interfaceC3901q, z4.c.f91912g | 3504, 0);
            InterfaceC2455v0 interfaceC2455v0A = f0.a(jVar.k(), companion2.k(), interfaceC3901q, 48);
            int iHashCode2 = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T2 = interfaceC3901q.t();
            m mVarE2 = k.e(interfaceC3901q, companion);
            z30.a<n5.g> aVarB2 = companion3.b();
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
            C3970z5.i(interfaceC3901qC2, interfaceC2455v0A, companion3.d());
            C3970z5.i(interfaceC3901qC2, interfaceC3888o0T2, companion3.f());
            C3970z5.d(interfaceC3901qC2, Integer.valueOf(iHashCode2), companion3.c());
            C3970z5.g(interfaceC3901qC2, companion3.a());
            C3970z5.i(interfaceC3901qC2, mVarE2, companion3.e());
            t2.j0 j0Var = t2.j0.f70646a;
            C3423nc.o(str, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), x.g(16), new FontWeight(700), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, x.g(20), null, null, null, 0, 0, null, 16646104, null), interfaceC3901q, 0, 0, 131070);
            if (str2 == null) {
                interfaceC3901q.Y(2075730041);
                interfaceC3901q.R();
            } else {
                interfaceC3901q.Y(2075730042);
                C3423nc.o(str2, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), x.g(13), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, x.g(16), null, null, null, 0, 0, null, 16646104, null), interfaceC3901q, 0, 0, 131070);
                interfaceC3901q.R();
            }
            interfaceC3901q.y();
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
    public static final j0 z(m mVar, String str, String str2, float f11, float f12, float f13, float f14, float f15, z30.a aVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        t(mVar, str, str2, f11, f12, f13, f14, f15, aVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }
}
