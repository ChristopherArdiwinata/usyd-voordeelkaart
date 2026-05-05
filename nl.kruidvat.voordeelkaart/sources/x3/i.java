package x3;

import com.adyen.threeds2.R;
import kotlin.AbstractC2444s1;
import kotlin.C2250w;
import kotlin.C3294f3;
import kotlin.C3296f5;
import kotlin.C3342i6;
import kotlin.C3804c0;
import kotlin.C3905q3;
import kotlin.InterfaceC2451u0;
import kotlin.InterfaceC2458w0;
import kotlin.InterfaceC2461x0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import l30.j0;
import t2.x;
import t2.x3;
import v4.d3;
import v4.e4;
import v4.q1;
import w3.l1;
import x3.i;

/* JADX INFO: compiled from: PullToRefresh.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b!\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Je\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\n2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u0011H\u0007¢\u0006\u0004\b\u0015\u0010\u0016JG\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0017\u001a\u00020\u000e2\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\u0018\u0010\u0019R \u0010\r\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u0012\u0004\b\u001e\u0010\u0003\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010!\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001b\u001a\u0004\b \u0010\u001dR\u0017\u0010&\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010)\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b'\u0010#\u001a\u0004\b(\u0010%R\u0017\u0010,\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b*\u0010#\u001a\u0004\b+\u0010%R\u0017\u0010.\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0018\u0010#\u001a\u0004\b-\u0010%R\u0011\u00101\u001a\u00020\u000e8G¢\u0006\u0006\u001a\u0004\b/\u00100R\u0011\u00103\u001a\u00020\u000e8G¢\u0006\u0006\u001a\u0004\b2\u00100¨\u00064"}, d2 = {"Lx3/i;", "", "<init>", "()V", "Lx3/s;", "state", "", "isRefreshing", "Lo4/m;", "modifier", "Ll6/i;", "maxDistance", "Lv4/e4;", "shape", "Lv4/r1;", "containerColor", "elevation", "Lkotlin/Function1;", "Lt2/x;", "Ll30/j0;", "content", "h", "(Lx3/s;ZLo4/m;FLv4/e4;JFLz30/q;Lz3/q;II)V", "color", "g", "(Lx3/s;ZLo4/m;JJFLz3/q;II)V", "b", "Lv4/e4;", "getShape", "()Lv4/e4;", "getShape$annotations", "c", "getIndicatorShape", "indicatorShape", "d", "F", "q", "()F", "PositionalThreshold", "e", "getIndicatorMaxDistance-D9Ej5fM", "IndicatorMaxDistance", "f", "getElevation-D9Ej5fM", "Elevation", "getLoadingIndicatorElevation-D9Ej5fM", "LoadingIndicatorElevation", "p", "(Lz3/q;I)J", "indicatorContainerColor", "o", "indicatorColor", "material3"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f85708a = new i();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final e4 shape = b3.g.f();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static final e4 indicatorShape = b3.g.f();

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private static final float PositionalThreshold;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private static final float IndicatorMaxDistance;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private static final float Elevation;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private static final float LoadingIndicatorElevation;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f85715h = 0;

    /* JADX INFO: compiled from: PullToRefresh.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a implements z30.q<x, InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f85716a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f85717b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ s f85718c;

        /* JADX INFO: renamed from: x3.i$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: PullToRefresh.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class C1269a implements z30.q<Boolean, InterfaceC3901q, Integer, j0> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ long f85719a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ s f85720b;

            C1269a(long j11, s sVar) {
                this.f85719a = j11;
                this.f85720b = sVar;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final float c(s sVar) {
                return sVar.a();
            }

            public final void b(boolean z11, InterfaceC3901q interfaceC3901q, int i11) {
                if ((i11 & 6) == 0) {
                    i11 |= interfaceC3901q.b(z11) ? 4 : 2;
                }
                if (!interfaceC3901q.q((i11 & 19) != 18, i11 & 1)) {
                    interfaceC3901q.N();
                    return;
                }
                if (C3804c0.m()) {
                    C3804c0.q(-2064098104, i11, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.Indicator.<anonymous>.<anonymous> (PullToRefresh.kt:528)");
                }
                if (z11) {
                    interfaceC3901q.Y(-499784343);
                    C3342i6.k(x3.r(o4.m.INSTANCE, q.u()), this.f85719a, q.f85744a, 0L, 0, 0.0f, interfaceC3901q, 390, 56);
                    interfaceC3901q.R();
                } else {
                    interfaceC3901q.Y(-499540745);
                    boolean zX = interfaceC3901q.X(this.f85720b);
                    final s sVar = this.f85720b;
                    Object objE = interfaceC3901q.E();
                    if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                        objE = new l1() { // from class: x3.h
                            @Override // w3.l1
                            public final float invoke() {
                                return i.a.C1269a.c(sVar);
                            }
                        };
                        interfaceC3901q.w(objE);
                    }
                    q.h((l1) objE, this.f85719a, interfaceC3901q, 0);
                    interfaceC3901q.R();
                }
                if (C3804c0.m()) {
                    C3804c0.p();
                }
            }

            @Override // z30.q
            public /* bridge */ /* synthetic */ j0 invoke(Boolean bool, InterfaceC3901q interfaceC3901q, Integer num) {
                b(bool.booleanValue(), interfaceC3901q, num.intValue());
                return j0.f45804a;
            }
        }

        a(boolean z11, long j11, s sVar) {
            this.f85716a = z11;
            this.f85717b = j11;
            this.f85718c = sVar;
        }

        public final void a(x xVar, InterfaceC3901q interfaceC3901q, int i11) {
            if (!interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(298232649, i11, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.Indicator.<anonymous> (PullToRefresh.kt:524)");
            }
            C2250w.b(Boolean.valueOf(this.f85716a), null, C3296f5.b(y3.u.DefaultEffects, interfaceC3901q, 6), null, h4.m.e(-2064098104, true, new C1269a(this.f85717b, this.f85718c), interfaceC3901q, 54), interfaceC3901q, 24576, 10);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }

        @Override // z30.q
        public /* bridge */ /* synthetic */ j0 invoke(x xVar, InterfaceC3901q interfaceC3901q, Integer num) {
            a(xVar, interfaceC3901q, num.intValue());
            return j0.f45804a;
        }
    }

    static {
        float fJ = l6.i.j(80);
        PositionalThreshold = fJ;
        IndicatorMaxDistance = fJ;
        y3.n nVar = y3.n.f89200a;
        Elevation = nVar.c();
        LoadingIndicatorElevation = nVar.a();
    }

    private i() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 i(x4.c cVar) {
        int iB = q1.INSTANCE.b();
        x4.d drawContext = cVar.getDrawContext();
        long jA = drawContext.a();
        drawContext.e().q();
        try {
            drawContext.getTransform().c(-3.4028235E38f, 0.0f, Float.MAX_VALUE, Float.MAX_VALUE, iB);
            cVar.q2();
            drawContext.e().n();
            drawContext.g(jA);
            return j0.f45804a;
        } catch (Throwable th2) {
            drawContext.e().n();
            drawContext.g(jA);
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC2458w0 j(final s sVar, final boolean z11, final float f11, final float f12, final e4 e4Var, InterfaceC2461x0 interfaceC2461x0, InterfaceC2451u0 interfaceC2451u0, l6.c cVar) {
        final AbstractC2444s1 abstractC2444s1N0 = interfaceC2451u0.n0(cVar.getValue());
        return InterfaceC2461x0.U1(interfaceC2461x0, abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), null, new z30.l() { // from class: x3.f
            @Override // z30.l
            public final Object invoke(Object obj) {
                return i.k(abstractC2444s1N0, sVar, z11, f11, f12, e4Var, (AbstractC2444s1.a) obj);
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 k(AbstractC2444s1 abstractC2444s1, final s sVar, final boolean z11, final float f11, final float f12, final e4 e4Var, AbstractC2444s1.a aVar) {
        AbstractC2444s1.a.d0(aVar, abstractC2444s1, 0, 0, 0.0f, new z30.l() { // from class: x3.g
            @Override // z30.l
            public final Object invoke(Object obj) {
                return i.l(sVar, z11, f11, f12, e4Var, (d3) obj);
            }
        }, 4, null);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 l(s sVar, boolean z11, float f11, float f12, e4 e4Var, d3 d3Var) {
        boolean z12 = sVar.a() > 0.0f || z11;
        d3Var.i((sVar.a() * d3Var.O0(f11)) - Float.intBitsToFloat((int) (d3Var.getSize() & 4294967295L)));
        d3Var.z(z12 ? d3Var.O1(f12) : 0.0f);
        d3Var.r2(e4Var);
        d3Var.q(true);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 m(i iVar, s sVar, boolean z11, o4.m mVar, float f11, e4 e4Var, long j11, float f12, z30.q qVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        iVar.h(sVar, z11, mVar, f11, e4Var, j11, f12, qVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 n(i iVar, s sVar, boolean z11, o4.m mVar, long j11, long j12, float f11, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        iVar.g(sVar, z11, mVar, j11, j12, f11, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:124:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00d7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void g(final x3.s r18, final boolean r19, o4.m r20, long r21, long r23, float r25, kotlin.InterfaceC3901q r26, final int r27, final int r28) {
        /*
            Method dump skipped, instruction units count: 423
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: x3.i.g(x3.s, boolean, o4.m, long, long, float, z3.q, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:198:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h(final x3.s r23, final boolean r24, o4.m r25, float r26, v4.e4 r27, long r28, float r30, final z30.q<? super t2.x, ? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r31, kotlin.InterfaceC3901q r32, final int r33, final int r34) {
        /*
            Method dump skipped, instruction units count: 767
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: x3.i.h(x3.s, boolean, o4.m, float, v4.e4, long, float, z30.q, z3.q, int, int):void");
    }

    public final long o(InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(-1441334156, i11, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.<get-indicatorColor> (PullToRefresh.kt:413)");
        }
        long onSurfaceVariant = C3294f3.f77854a.a(interfaceC3901q, 6).getOnSurfaceVariant();
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return onSurfaceVariant;
    }

    public final long p(InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(-80510850, i11, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.<get-indicatorContainerColor> (PullToRefresh.kt:409)");
        }
        long surfaceContainerHigh = C3294f3.f77854a.a(interfaceC3901q, 6).getSurfaceContainerHigh();
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return surfaceContainerHigh;
    }

    public final float q() {
        return PositionalThreshold;
    }
}
