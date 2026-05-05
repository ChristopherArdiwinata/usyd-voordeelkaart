package kotlin;

import com.adyen.threeds2.R;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import h4.m;
import kotlin.AbstractC2444s1;
import kotlin.C2387e0;
import kotlin.C3375k9;
import kotlin.C3804c0;
import kotlin.C3873m;
import kotlin.C3877m3;
import kotlin.C3881n0;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import l30.j0;
import l6.i;
import n5.g;
import o4.e;
import o4.k;
import o4.m;
import t2.e3;
import t2.f0;
import t2.j;
import t2.q3;
import t2.t3;
import t2.u3;
import t2.x3;
import t2.y;
import v4.e4;
import v4.r1;
import x5.TextStyle;
import z30.p;
import z30.q;

/* JADX INFO: renamed from: v3.k9, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Snackbar.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\u001a\u0087\u0001\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\n2\b\b\u0002\u0010\u000e\u001a\u00020\n2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001ag\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\u0014\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\n2\b\b\u0002\u0010\u000e\u001a\u00020\nH\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001aS\u0010\u001a\u001a\u00020\u00032\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\nH\u0003¢\u0006\u0004\b\u001a\u0010\u001b\u001aU\u0010\u001e\u001a\u00020\u00032\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\nH\u0003¢\u0006\u0004\b\u001e\u0010\u001b\"\u0014\u0010\"\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!\"\u0014\u0010$\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010!\"\u0014\u0010&\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010!\"\u0014\u0010(\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010!\"\u0014\u0010)\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010!\"\u0014\u0010+\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010!\"\u0014\u0010,\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010!\"\u0014\u0010.\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010!¨\u0006/"}, d2 = {"Lo4/m;", "modifier", "Lkotlin/Function0;", "Ll30/j0;", "action", "dismissAction", "", "actionOnNewLine", "Lv4/e4;", "shape", "Lv4/r1;", "containerColor", "contentColor", "actionContentColor", "dismissActionContentColor", "content", "i", "(Lo4/m;Lz30/p;Lz30/p;ZLv4/e4;JJJJLz30/p;Lz3/q;II)V", "Lv3/t8;", "snackbarData", "actionColor", "j", "(Lv3/t8;Lo4/m;ZLv4/e4;JJJJJLz3/q;II)V", "text", "Lx5/b4;", "actionTextStyle", "e", "(Lz30/p;Lz30/p;Lz30/p;Lx5/b4;JJLz3/q;I)V", "actionTextColor", "dismissActionColor", "g", "Ll6/i;", "a", "F", "ContainerMaxWidth", "b", "HeightToFirstLine", "c", "HorizontalSpacing", "d", "HorizontalSpacingButtonSide", "SeparateButtonExtraY", "f", "SnackbarVerticalPadding", "TextEndExtraSpacing", "h", "LongButtonVerticalOffset", "material3"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3375k9 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f78448d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final float f78451g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f78445a = i.j(600);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f78446b = i.j(30);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f78447c = i.j(16);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final float f78449e = i.j(2);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final float f78450f = i.j(6);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final float f78452h = i.j(12);

    /* JADX INFO: renamed from: v3.k9$a */
    /* JADX INFO: compiled from: Snackbar.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a implements InterfaceC2455v0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f78453a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f78454b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f78455c;

        a(String str, String str2, String str3) {
            this.f78453a = str;
            this.f78454b = str2;
            this.f78455c = str3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final j0 c(AbstractC2444s1 abstractC2444s1, int i11, AbstractC2444s1 abstractC2444s12, int i12, int i13, AbstractC2444s1 abstractC2444s13, int i14, int i15, AbstractC2444s1.a aVar) {
            AbstractC2444s1.a.M(aVar, abstractC2444s1, 0, i11, 0.0f, 4, null);
            if (abstractC2444s12 != null) {
                AbstractC2444s1.a.M(aVar, abstractC2444s12, i12, i13, 0.0f, 4, null);
            }
            if (abstractC2444s13 != null) {
                AbstractC2444s1.a.M(aVar, abstractC2444s13, i14, i15, 0.0f, 4, null);
            }
            return j0.f45804a;
        }

        /* JADX WARN: Removed duplicated region for block: B:60:0x0125 A[PHI: r0 r4
          0x0125: PHI (r0v12 int) = (r0v11 int), (r0v18 int), (r0v18 int) binds: [B:63:0x0148, B:56:0x0116, B:58:0x0120] A[DONT_GENERATE, DONT_INLINE]
          0x0125: PHI (r4v4 int) = (r4v3 int), (r4v12 int), (r4v12 int) binds: [B:63:0x0148, B:56:0x0116, B:58:0x0120] A[DONT_GENERATE, DONT_INLINE]] */
        @Override // kotlin.InterfaceC2455v0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final kotlin.InterfaceC2458w0 f(kotlin.InterfaceC2461x0 r22, java.util.List<? extends kotlin.InterfaceC2451u0> r23, long r24) {
            /*
                Method dump skipped, instruction units count: 398
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.C3375k9.a.f(l5.x0, java.util.List, long):l5.w0");
        }
    }

    /* JADX INFO: renamed from: v3.k9$b */
    /* JADX INFO: compiled from: Snackbar.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b implements p<InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f78456a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ p<InterfaceC3901q, Integer, j0> f78457b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ p<InterfaceC3901q, Integer, j0> f78458c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ p<InterfaceC3901q, Integer, j0> f78459d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ long f78460e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ long f78461f;

        /* JADX INFO: renamed from: v3.k9$b$a */
        /* JADX INFO: compiled from: Snackbar.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class a implements p<InterfaceC3901q, Integer, j0> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ boolean f78462a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ p<InterfaceC3901q, Integer, j0> f78463b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ p<InterfaceC3901q, Integer, j0> f78464c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ p<InterfaceC3901q, Integer, j0> f78465d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ TextStyle f78466e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ long f78467f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ long f78468g;

            /* JADX WARN: Multi-variable type inference failed */
            a(boolean z11, p<? super InterfaceC3901q, ? super Integer, j0> pVar, p<? super InterfaceC3901q, ? super Integer, j0> pVar2, p<? super InterfaceC3901q, ? super Integer, j0> pVar3, TextStyle textStyle, long j11, long j12) {
                this.f78462a = z11;
                this.f78463b = pVar;
                this.f78464c = pVar2;
                this.f78465d = pVar3;
                this.f78466e = textStyle;
                this.f78467f = j11;
                this.f78468g = j12;
            }

            public final void a(InterfaceC3901q interfaceC3901q, int i11) {
                if (!interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
                    interfaceC3901q.N();
                    return;
                }
                if (C3804c0.m()) {
                    C3804c0.q(969655473, i11, -1, "androidx.compose.material3.Snackbar.<anonymous>.<anonymous> (Snackbar.kt:121)");
                }
                if (!this.f78462a || this.f78463b == null) {
                    interfaceC3901q.Y(-168976609);
                    C3375k9.g(this.f78464c, this.f78463b, this.f78465d, this.f78466e, this.f78467f, this.f78468g, interfaceC3901q, 0);
                    interfaceC3901q.R();
                } else {
                    interfaceC3901q.Y(-168990288);
                    C3375k9.e(this.f78464c, this.f78463b, this.f78465d, this.f78466e, this.f78467f, this.f78468g, interfaceC3901q, 0);
                    interfaceC3901q.R();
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

        /* JADX WARN: Multi-variable type inference failed */
        b(boolean z11, p<? super InterfaceC3901q, ? super Integer, j0> pVar, p<? super InterfaceC3901q, ? super Integer, j0> pVar2, p<? super InterfaceC3901q, ? super Integer, j0> pVar3, long j11, long j12) {
            this.f78456a = z11;
            this.f78457b = pVar;
            this.f78458c = pVar2;
            this.f78459d = pVar3;
            this.f78460e = j11;
            this.f78461f = j12;
        }

        public final void a(InterfaceC3901q interfaceC3901q, int i11) {
            if (!interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(-1343524879, i11, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:118)");
            }
            y3.j0 j0Var = y3.j0.f89103a;
            C3881n0.c(C3423nc.y().d(C3514td.e(j0Var.i(), interfaceC3901q, 6)), m.e(969655473, true, new a(this.f78456a, this.f78457b, this.f78458c, this.f78459d, C3514td.e(j0Var.b(), interfaceC3901q, 6), this.f78460e, this.f78461f), interfaceC3901q, 54), interfaceC3901q, C3877m3.f91614i | 48);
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

    /* JADX INFO: renamed from: v3.k9$c */
    /* JADX INFO: compiled from: Snackbar.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class c implements p<InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC3509t8 f78469a;

        c(InterfaceC3509t8 interfaceC3509t8) {
            this.f78469a = interfaceC3509t8;
        }

        public final void a(InterfaceC3901q interfaceC3901q, int i11) {
            if (!interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(-1266389126, i11, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:246)");
            }
            C3423nc.o(this.f78469a.getVisuals().getMessage(), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC3901q, 0, 0, 262142);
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

    /* JADX INFO: renamed from: v3.k9$d */
    /* JADX INFO: compiled from: Snackbar.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class d implements p<InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f78470a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC3509t8 f78471b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f78472c;

        /* JADX INFO: renamed from: v3.k9$d$a */
        /* JADX INFO: compiled from: Snackbar.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class a implements q<t3, InterfaceC3901q, Integer, j0> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f78473a;

            a(String str) {
                this.f78473a = str;
            }

            public final void a(t3 t3Var, InterfaceC3901q interfaceC3901q, int i11) {
                if (!interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
                    interfaceC3901q.N();
                    return;
                }
                if (C3804c0.m()) {
                    C3804c0.q(521110564, i11, -1, "androidx.compose.material3.Snackbar.<anonymous>.<anonymous> (Snackbar.kt:214)");
                }
                C3423nc.o(this.f78473a, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC3901q, 0, 0, 262142);
                if (C3804c0.m()) {
                    C3804c0.p();
                }
            }

            @Override // z30.q
            public /* bridge */ /* synthetic */ j0 invoke(t3 t3Var, InterfaceC3901q interfaceC3901q, Integer num) {
                a(t3Var, interfaceC3901q, num.intValue());
                return j0.f45804a;
            }
        }

        d(long j11, InterfaceC3509t8 interfaceC3509t8, String str) {
            this.f78470a = j11;
            this.f78471b = interfaceC3509t8;
            this.f78472c = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final j0 c(InterfaceC3509t8 interfaceC3509t8) {
            interfaceC3509t8.b();
            return j0.f45804a;
        }

        public final void b(InterfaceC3901q interfaceC3901q, int i11) {
            if (!interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(-1378313599, i11, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:211)");
            }
            C3456q0 c3456q0M = C3471r0.f79157a.m(0L, this.f78470a, 0L, 0L, interfaceC3901q, 24576, 13);
            boolean zX = interfaceC3901q.X(this.f78471b);
            final InterfaceC3509t8 interfaceC3509t8 = this.f78471b;
            Object objE = interfaceC3901q.E();
            if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: v3.l9
                    @Override // z30.a
                    public final Object invoke() {
                        return C3375k9.d.c(interfaceC3509t8);
                    }
                };
                interfaceC3901q.w(objE);
            }
            C3543w0.g((z30.a) objE, null, false, null, c3456q0M, null, null, null, null, m.e(521110564, true, new a(this.f78472c), interfaceC3901q, 54), interfaceC3901q, 805306368, 494);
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

    /* JADX INFO: renamed from: v3.k9$e */
    /* JADX INFO: compiled from: Snackbar.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class e implements p<InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC3509t8 f78474a;

        e(InterfaceC3509t8 interfaceC3509t8) {
            this.f78474a = interfaceC3509t8;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final j0 c(InterfaceC3509t8 interfaceC3509t8) {
            interfaceC3509t8.dismiss();
            return j0.f45804a;
        }

        public final void b(InterfaceC3901q interfaceC3901q, int i11) {
            if (!interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(-1812633777, i11, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:223)");
            }
            boolean zX = interfaceC3901q.X(this.f78474a);
            final InterfaceC3509t8 interfaceC3509t8 = this.f78474a;
            Object objE = interfaceC3901q.E();
            if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: v3.m9
                    @Override // z30.a
                    public final Object invoke() {
                        return C3375k9.e.c(interfaceC3509t8);
                    }
                };
                interfaceC3901q.w(objE);
            }
            C3503t2.c((z30.a) objE, null, false, null, null, null, C3382l1.f78536a.a(), interfaceC3901q, 1572864, 62);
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

    static {
        float f11 = 8;
        f78448d = i.j(f11);
        f78451g = i.j(f11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v19, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r7v31 */
    public static final void e(final p<? super InterfaceC3901q, ? super Integer, j0> pVar, final p<? super InterfaceC3901q, ? super Integer, j0> pVar2, final p<? super InterfaceC3901q, ? super Integer, j0> pVar3, final TextStyle textStyle, final long j11, final long j12, InterfaceC3901q interfaceC3901q, final int i11) {
        int i12;
        ?? r72;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-264666338);
        if ((i11 & 6) == 0) {
            i12 = (interfaceC3901qJ.G(pVar) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901qJ.G(pVar2) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i12 |= interfaceC3901qJ.G(pVar3) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i12 |= interfaceC3901qJ.X(textStyle) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if ((i11 & 24576) == 0) {
            i12 |= interfaceC3901qJ.e(j11) ? 16384 : 8192;
        }
        if ((196608 & i11) == 0) {
            i12 |= interfaceC3901qJ.e(j12) ? WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT : WXMediaMessage.THUMB_LENGTH_LIMIT;
        }
        if (interfaceC3901qJ.q((74899 & i12) != 74898, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-264666338, i12, -1, "androidx.compose.material3.NewLineButtonSnackbar (Snackbar.kt:258)");
            }
            m.Companion companion = o4.m.INSTANCE;
            o4.m mVarR = e3.r(x3.h(x3.y(companion, 0.0f, f78445a, 1, null), 0.0f, 1, null), f78447c, 0.0f, 0.0f, f78449e, 6, null);
            j jVar = j.f70622a;
            j.m mVarK = jVar.k();
            e.Companion companion2 = o4.e.INSTANCE;
            int i13 = i12;
            InterfaceC2455v0 interfaceC2455v0A = f0.a(mVarK, companion2.k(), interfaceC3901qJ, 0);
            int iA = C3873m.a(interfaceC3901qJ, 0);
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = k.e(interfaceC3901qJ, mVarR);
            g.Companion companion3 = g.INSTANCE;
            z30.a<g> aVarB = companion3.b();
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
            p<g, Integer, j0> pVarC = companion3.c();
            if (interfaceC3901qC.getInserting() || !s.e(interfaceC3901qC.E(), Integer.valueOf(iA))) {
                interfaceC3901qC.w(Integer.valueOf(iA));
                interfaceC3901qC.f(Integer.valueOf(iA), pVarC);
            }
            C3970z5.i(interfaceC3901qC, mVarE, companion3.e());
            t2.j0 j0Var = t2.j0.f70646a;
            o4.m mVarH = t2.b.h(companion, f78446b, f78452h);
            float fJ = f78448d;
            o4.m mVarR2 = e3.r(mVarH, 0.0f, 0.0f, fJ, 0.0f, 11, null);
            InterfaceC2455v0 interfaceC2455v0I = t2.s.i(companion2.o(), false);
            int iA2 = C3873m.a(interfaceC3901qJ, 0);
            InterfaceC3888o0 interfaceC3888o0T2 = interfaceC3901qJ.t();
            o4.m mVarE2 = k.e(interfaceC3901qJ, mVarR2);
            z30.a<g> aVarB2 = companion3.b();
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
            C3970z5.i(interfaceC3901qC2, interfaceC2455v0I, companion3.d());
            C3970z5.i(interfaceC3901qC2, interfaceC3888o0T2, companion3.f());
            p<g, Integer, j0> pVarC2 = companion3.c();
            if (interfaceC3901qC2.getInserting() || !s.e(interfaceC3901qC2.E(), Integer.valueOf(iA2))) {
                interfaceC3901qC2.w(Integer.valueOf(iA2));
                interfaceC3901qC2.f(Integer.valueOf(iA2), pVarC2);
            }
            C3970z5.i(interfaceC3901qC2, mVarE2, companion3.e());
            y yVar = y.f70889a;
            pVar.invoke(interfaceC3901qJ, Integer.valueOf(i13 & 14));
            interfaceC3901qJ.y();
            o4.m mVarC = j0Var.c(companion, companion2.j());
            if (pVar3 == null) {
                r72 = 0;
            } else {
                r72 = 0;
                fJ = i.j(0);
            }
            o4.m mVarR3 = e3.r(mVarC, 0.0f, 0.0f, fJ, 0.0f, 11, null);
            InterfaceC2455v0 interfaceC2455v0I2 = t2.s.i(companion2.o(), r72);
            int iA3 = C3873m.a(interfaceC3901qJ, r72);
            InterfaceC3888o0 interfaceC3888o0T3 = interfaceC3901qJ.t();
            o4.m mVarE3 = k.e(interfaceC3901qJ, mVarR3);
            z30.a<g> aVarB3 = companion3.b();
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
            C3970z5.i(interfaceC3901qC3, interfaceC2455v0I2, companion3.d());
            C3970z5.i(interfaceC3901qC3, interfaceC3888o0T3, companion3.f());
            p<g, Integer, j0> pVarC3 = companion3.c();
            if (interfaceC3901qC3.getInserting() || !s.e(interfaceC3901qC3.E(), Integer.valueOf(iA3))) {
                interfaceC3901qC3.w(Integer.valueOf(iA3));
                interfaceC3901qC3.f(Integer.valueOf(iA3), pVarC3);
            }
            C3970z5.i(interfaceC3901qC3, mVarE3, companion3.e());
            InterfaceC2455v0 interfaceC2455v0B = q3.b(jVar.j(), companion2.l(), interfaceC3901qJ, 0);
            int iA4 = C3873m.a(interfaceC3901qJ, 0);
            InterfaceC3888o0 interfaceC3888o0T4 = interfaceC3901qJ.t();
            o4.m mVarE4 = k.e(interfaceC3901qJ, companion);
            z30.a<g> aVarB4 = companion3.b();
            if (interfaceC3901qJ.l() == null) {
                C3873m.d();
            }
            interfaceC3901qJ.J();
            if (interfaceC3901qJ.getInserting()) {
                interfaceC3901qJ.M(aVarB4);
            } else {
                interfaceC3901qJ.u();
            }
            InterfaceC3901q interfaceC3901qC4 = C3970z5.c(interfaceC3901qJ);
            C3970z5.i(interfaceC3901qC4, interfaceC2455v0B, companion3.d());
            C3970z5.i(interfaceC3901qC4, interfaceC3888o0T4, companion3.f());
            p<g, Integer, j0> pVarC4 = companion3.c();
            if (interfaceC3901qC4.getInserting() || !s.e(interfaceC3901qC4.E(), Integer.valueOf(iA4))) {
                interfaceC3901qC4.w(Integer.valueOf(iA4));
                interfaceC3901qC4.f(Integer.valueOf(iA4), pVarC4);
            }
            C3970z5.i(interfaceC3901qC4, mVarE4, companion3.e());
            u3 u3Var = u3.f70811a;
            C3877m3[] c3877m3Arr = {C3412n1.a().d(r1.j(j11)), C3423nc.y().d(textStyle)};
            int i14 = C3877m3.f91614i;
            C3881n0.d(c3877m3Arr, pVar2, interfaceC3901qJ, (i13 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) | i14);
            if (pVar3 != null) {
                interfaceC3901qJ.Y(916269829);
                C3881n0.c(C3412n1.a().d(r1.j(j12)), pVar3, interfaceC3901qJ, i14 | ((i13 >> 3) & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle));
                interfaceC3901qJ.R();
            } else {
                interfaceC3901qJ.Y(916475483);
                interfaceC3901qJ.R();
            }
            interfaceC3901qJ.y();
            interfaceC3901qJ.y();
            interfaceC3901qJ.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new p() { // from class: v3.i9
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return C3375k9.f(pVar, pVar2, pVar3, textStyle, j11, j12, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 f(p pVar, p pVar2, p pVar3, TextStyle textStyle, long j11, long j12, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        e(pVar, pVar2, pVar3, textStyle, j11, j12, interfaceC3901q, C3905q3.a(i11 | 1));
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(final p<? super InterfaceC3901q, ? super Integer, j0> pVar, final p<? super InterfaceC3901q, ? super Integer, j0> pVar2, final p<? super InterfaceC3901q, ? super Integer, j0> pVar3, final TextStyle textStyle, final long j11, final long j12, InterfaceC3901q interfaceC3901q, final int i11) {
        int i12;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-931325388);
        if ((i11 & 6) == 0) {
            i12 = (interfaceC3901qJ.G(pVar) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901qJ.G(pVar2) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i12 |= interfaceC3901qJ.G(pVar3) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i12 |= interfaceC3901qJ.X(textStyle) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if ((i11 & 24576) == 0) {
            i12 |= interfaceC3901qJ.e(j11) ? 16384 : 8192;
        }
        if ((196608 & i11) == 0) {
            i12 |= interfaceC3901qJ.e(j12) ? WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT : WXMediaMessage.THUMB_LENGTH_LIMIT;
        }
        if (interfaceC3901qJ.q((74899 & i12) != 74898, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-931325388, i12, -1, "androidx.compose.material3.OneRowSnackbar (Snackbar.kt:303)");
            }
            m.Companion companion = o4.m.INSTANCE;
            o4.m mVarR = e3.r(companion, f78447c, 0.0f, pVar3 == null ? f78448d : i.j(0), 0.0f, 10, null);
            Object objE = interfaceC3901qJ.E();
            int i13 = i12;
            if (objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new a("action", "dismissAction", "text");
                interfaceC3901qJ.w(objE);
            }
            InterfaceC2455v0 interfaceC2455v0 = (InterfaceC2455v0) objE;
            int iA = C3873m.a(interfaceC3901qJ, 0);
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = k.e(interfaceC3901qJ, mVarR);
            g.Companion companion2 = g.INSTANCE;
            z30.a<g> aVarB = companion2.b();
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0, companion2.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion2.f());
            p<g, Integer, j0> pVarC = companion2.c();
            if (interfaceC3901qC.getInserting() || !s.e(interfaceC3901qC.E(), Integer.valueOf(iA))) {
                interfaceC3901qC.w(Integer.valueOf(iA));
                interfaceC3901qC.f(Integer.valueOf(iA), pVarC);
            }
            C3970z5.i(interfaceC3901qC, mVarE, companion2.e());
            o4.m mVarP = e3.p(C2387e0.b(companion, "text"), 0.0f, f78450f, 1, null);
            e.Companion companion3 = o4.e.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0I = t2.s.i(companion3.o(), false);
            int iA2 = C3873m.a(interfaceC3901qJ, 0);
            InterfaceC3888o0 interfaceC3888o0T2 = interfaceC3901qJ.t();
            o4.m mVarE2 = k.e(interfaceC3901qJ, mVarP);
            z30.a<g> aVarB2 = companion2.b();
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
            C3970z5.i(interfaceC3901qC2, interfaceC2455v0I, companion2.d());
            C3970z5.i(interfaceC3901qC2, interfaceC3888o0T2, companion2.f());
            p<g, Integer, j0> pVarC2 = companion2.c();
            if (interfaceC3901qC2.getInserting() || !s.e(interfaceC3901qC2.E(), Integer.valueOf(iA2))) {
                interfaceC3901qC2.w(Integer.valueOf(iA2));
                interfaceC3901qC2.f(Integer.valueOf(iA2), pVarC2);
            }
            C3970z5.i(interfaceC3901qC2, mVarE2, companion2.e());
            y yVar = y.f70889a;
            pVar.invoke(interfaceC3901qJ, Integer.valueOf(i13 & 14));
            interfaceC3901qJ.y();
            if (pVar2 != null) {
                interfaceC3901qJ.Y(-1014168049);
                o4.m mVarB = C2387e0.b(companion, "action");
                InterfaceC2455v0 interfaceC2455v0I2 = t2.s.i(companion3.o(), false);
                int iA3 = C3873m.a(interfaceC3901qJ, 0);
                InterfaceC3888o0 interfaceC3888o0T3 = interfaceC3901qJ.t();
                o4.m mVarE3 = k.e(interfaceC3901qJ, mVarB);
                z30.a<g> aVarB3 = companion2.b();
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
                p<g, Integer, j0> pVarC3 = companion2.c();
                if (interfaceC3901qC3.getInserting() || !s.e(interfaceC3901qC3.E(), Integer.valueOf(iA3))) {
                    interfaceC3901qC3.w(Integer.valueOf(iA3));
                    interfaceC3901qC3.f(Integer.valueOf(iA3), pVarC3);
                }
                C3970z5.i(interfaceC3901qC3, mVarE3, companion2.e());
                C3881n0.d(new C3877m3[]{C3412n1.a().d(r1.j(j11)), C3423nc.y().d(textStyle)}, pVar2, interfaceC3901qJ, C3877m3.f91614i | (i13 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle));
                interfaceC3901qJ.y();
                interfaceC3901qJ.R();
            } else {
                interfaceC3901qJ.Y(-1013852841);
                interfaceC3901qJ.R();
            }
            if (pVar3 != null) {
                interfaceC3901qJ.Y(-1013804481);
                o4.m mVarB2 = C2387e0.b(companion, "dismissAction");
                InterfaceC2455v0 interfaceC2455v0I3 = t2.s.i(companion3.o(), false);
                int iA4 = C3873m.a(interfaceC3901qJ, 0);
                InterfaceC3888o0 interfaceC3888o0T4 = interfaceC3901qJ.t();
                o4.m mVarE4 = k.e(interfaceC3901qJ, mVarB2);
                z30.a<g> aVarB4 = companion2.b();
                if (interfaceC3901qJ.l() == null) {
                    C3873m.d();
                }
                interfaceC3901qJ.J();
                if (interfaceC3901qJ.getInserting()) {
                    interfaceC3901qJ.M(aVarB4);
                } else {
                    interfaceC3901qJ.u();
                }
                InterfaceC3901q interfaceC3901qC4 = C3970z5.c(interfaceC3901qJ);
                C3970z5.i(interfaceC3901qC4, interfaceC2455v0I3, companion2.d());
                C3970z5.i(interfaceC3901qC4, interfaceC3888o0T4, companion2.f());
                p<g, Integer, j0> pVarC4 = companion2.c();
                if (interfaceC3901qC4.getInserting() || !s.e(interfaceC3901qC4.E(), Integer.valueOf(iA4))) {
                    interfaceC3901qC4.w(Integer.valueOf(iA4));
                    interfaceC3901qC4.f(Integer.valueOf(iA4), pVarC4);
                }
                C3970z5.i(interfaceC3901qC4, mVarE4, companion2.e());
                C3881n0.c(C3412n1.a().d(r1.j(j12)), pVar3, interfaceC3901qJ, C3877m3.f91614i | ((i13 >> 3) & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle));
                interfaceC3901qJ.y();
                interfaceC3901qJ.R();
            } else {
                interfaceC3901qJ.Y(-1013535401);
                interfaceC3901qJ.R();
            }
            interfaceC3901qJ.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new p() { // from class: v3.h9
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return C3375k9.h(pVar, pVar2, pVar3, textStyle, j11, j12, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 h(p pVar, p pVar2, p pVar3, TextStyle textStyle, long j11, long j12, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        g(pVar, pVar2, pVar3, textStyle, j11, j12, interfaceC3901q, C3905q3.a(i11 | 1));
        return j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:180:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0107  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void i(o4.m r24, z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r25, z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r26, boolean r27, v4.e4 r28, long r29, long r31, long r33, long r35, final z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r37, kotlin.InterfaceC3901q r38, final int r39, final int r40) {
        /*
            Method dump skipped, instruction units count: 658
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C3375k9.i(o4.m, z30.p, z30.p, boolean, v4.e4, long, long, long, long, z30.p, z3.q, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:181:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0107  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void j(final kotlin.InterfaceC3509t8 r34, o4.m r35, boolean r36, v4.e4 r37, long r38, long r40, long r42, long r44, long r46, kotlin.InterfaceC3901q r48, final int r49, final int r50) {
        /*
            Method dump skipped, instruction units count: 727
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C3375k9.j(v3.t8, o4.m, boolean, v4.e4, long, long, long, long, long, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 k(o4.m mVar, p pVar, p pVar2, boolean z11, e4 e4Var, long j11, long j12, long j13, long j14, p pVar3, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        i(mVar, pVar, pVar2, z11, e4Var, j11, j12, j13, j14, pVar3, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 l(InterfaceC3509t8 interfaceC3509t8, o4.m mVar, boolean z11, e4 e4Var, long j11, long j12, long j13, long j14, long j15, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        j(interfaceC3509t8, mVar, z11, e4Var, j11, j12, j13, j14, j15, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }
}
