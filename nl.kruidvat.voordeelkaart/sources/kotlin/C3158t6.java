package kotlin;

import androidx.compose.ui.platform.c1;
import b6.FontWeight;
import ce0.c;
import com.adjust.sdk.Constants;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.C3423nc;
import kotlin.C3471r0;
import kotlin.C3543w0;
import kotlin.C3559x2;
import kotlin.C3804c0;
import kotlin.C3873m;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import l30.j0;
import l6.e;
import l6.i;
import l6.x;
import m20.a;
import n2.f0;
import n2.v2;
import n5.g;
import o4.e;
import o4.k;
import o4.m;
import s5.d;
import t2.a4;
import t2.c0;
import t2.d0;
import t2.j;
import t2.q3;
import t2.t3;
import t2.u3;
import t2.x3;
import t2.y;
import x4.Stroke;
import x4.f;
import x5.TextStyle;
import z30.l;
import z30.p;
import z30.q;

/* JADX INFO: renamed from: tb0.t6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: KVHeader.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a+\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a!\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a)\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a7\u0010\u0015\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00022\b\b\u0002\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001a+\u0010\u001b\u001a\u00020\t*\u00020\t2\u0006\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001a\u001a\u00020\u0013¢\u0006\u0004\b\u001b\u0010\u001c\u001a)\u0010\u001d\u001a\u00020\t*\u00020\t2\u0006\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0013¢\u0006\u0004\b\u001d\u0010\u001c\u001a!\u0010\u001e\u001a\u00020\t*\u00020\t2\u0006\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001e\u0010\u001f\u001aI\u0010%\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010 \u001a\u00020\u00002\u0006\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\"\u001a\u00020\u00042\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00060#H\u0007¢\u0006\u0004\b%\u0010&¨\u0006'"}, d2 = {"", OTUXParamsKeys.OT_UX_TITLE, "", "decorSize", "", "decorated", "Ll30/j0;", "B", "(Ljava/lang/String;IZLz3/q;II)V", "Lo4/m;", "modifier", "t", "(ILo4/m;Lz3/q;II)V", "decoration", "q", "(Ljava/lang/String;ILo4/m;Lz3/q;II)V", "", "rating", "stars", "Ll6/i;", "size", a.f49006c, "(Lo4/m;DIFLz3/q;II)V", "strokeWidth", "Lv4/r1;", "color", "cornerRadiusDp", "F", "(Lo4/m;FJF)Lo4/m;", "M", "J", "(Lo4/m;FJ)Lo4/m;", "content", "buttonText", "enableXButton", "Lkotlin/Function0;", "onDismiss", "v", "(Lo4/m;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLz30/a;Lz3/q;II)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3158t6 {
    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 A(m mVar, String str, String str2, String str3, boolean z11, z30.a aVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        v(mVar, str, str2, str3, z11, aVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:77:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void B(final java.lang.String r35, int r36, boolean r37, kotlin.InterfaceC3901q r38, final int r39, final int r40) {
        /*
            Method dump skipped, instruction units count: 491
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C3158t6.B(java.lang.String, int, boolean, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 C(String str, int i11, boolean z11, int i12, int i13, InterfaceC3901q interfaceC3901q, int i14) {
        B(str, i11, z11, interfaceC3901q, C3905q3.a(i12 | 1), i13);
        return j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:114:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void D(o4.m r22, double r23, int r25, float r26, kotlin.InterfaceC3901q r27, final int r28, final int r29) {
        /*
            Method dump skipped, instruction units count: 628
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C3158t6.D(o4.m, double, int, float, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 E(m mVar, double d11, int i11, float f11, int i12, int i13, InterfaceC3901q interfaceC3901q, int i14) {
        D(mVar, d11, i11, f11, interfaceC3901q, C3905q3.a(i12 | 1), i13);
        return j0.f45804a;
    }

    public static final m F(m bottomBorder, final float f11, final long j11, final float f12) {
        s.i(bottomBorder, "$this$bottomBorder");
        return bottomBorder.x(k.c(bottomBorder, null, new q() { // from class: tb0.g6
            @Override // z30.q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return C3158t6.H(j11, f11, f12, (m) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
            }
        }, 1, null));
    }

    public static /* synthetic */ m G(m mVar, float f11, long j11, float f12, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            f12 = i.j(0);
        }
        return F(mVar, f11, j11, f12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m H(final long j11, float f11, float f12, m composed, InterfaceC3901q interfaceC3901q, int i11) {
        s.i(composed, "$this$composed");
        interfaceC3901q.Y(-1976599173);
        if (C3804c0.m()) {
            C3804c0.q(-1976599173, i11, -1, "nl.kruidvat.customer.app.ui.common.bottomBorder.<anonymous> (KVHeader.kt:398)");
        }
        e eVar = (e) interfaceC3901q.Q(c1.h());
        final float fO1 = eVar.O1(f11);
        final float fO12 = eVar.O1(f12);
        m.Companion companion = m.INSTANCE;
        boolean zE = interfaceC3901q.e(j11) | interfaceC3901q.c(fO12) | interfaceC3901q.c(fO1);
        Object objE = interfaceC3901q.E();
        if (zE || objE == InterfaceC3901q.INSTANCE.a()) {
            objE = new l() { // from class: tb0.h6
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return C3158t6.I(j11, fO12, fO1, (f) obj);
                }
            };
            interfaceC3901q.w(objE);
        }
        m mVarB = s4.k.b(companion, (l) objE);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        interfaceC3901q.R();
        return mVarB;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 I(long j11, float f11, float f12, f drawBehind) {
        s.i(drawBehind, "$this$drawBehind");
        float fIntBitsToFloat = Float.intBitsToFloat((int) (drawBehind.a() >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (drawBehind.a() & 4294967295L));
        float f13 = fIntBitsToFloat2 - f11;
        f.c0(drawBehind, j11, u4.e.e((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L)), u4.e.e((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(f13)) & 4294967295L)), f12, 0, null, 0.0f, null, 0, 496, null);
        float f14 = f11 * 2;
        float f15 = fIntBitsToFloat2 - f14;
        f.H0(drawBehind, j11, 90.0f, 90.0f, false, u4.e.e((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(f15)) & 4294967295L)), u4.k.d((((long) Float.floatToRawIntBits(f14)) << 32) | (((long) Float.floatToRawIntBits(f14)) & 4294967295L)), 0.0f, new Stroke(f12, 0.0f, 0, 0, null, 30, null), null, 0, 832, null);
        f.c0(drawBehind, j11, u4.e.e((((long) Float.floatToRawIntBits(f11)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L)), u4.e.e((((long) Float.floatToRawIntBits(fIntBitsToFloat - f11)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L)), f12, 0, null, 0.0f, null, 0, 496, null);
        f.H0(drawBehind, j11, 0.0f, 90.0f, false, u4.e.e((((long) Float.floatToRawIntBits(fIntBitsToFloat - f14)) << 32) | (((long) Float.floatToRawIntBits(f15)) & 4294967295L)), u4.k.d((((long) Float.floatToRawIntBits(f14)) << 32) | (((long) Float.floatToRawIntBits(f14)) & 4294967295L)), 0.0f, new Stroke(f12, 0.0f, 0, 0, null, 30, null), null, 0, 832, null);
        f.c0(drawBehind, j11, u4.e.e((((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L)), u4.e.e((((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(f13)) & 4294967295L)), f12, 0, null, 0.0f, null, 0, 496, null);
        return j0.f45804a;
    }

    public static final m J(m sideBorder, final float f11, final long j11) {
        s.i(sideBorder, "$this$sideBorder");
        return sideBorder.x(k.c(sideBorder, null, new q() { // from class: tb0.k6
            @Override // z30.q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return C3158t6.K(j11, f11, (m) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
            }
        }, 1, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m K(final long j11, float f11, m composed, InterfaceC3901q interfaceC3901q, int i11) {
        s.i(composed, "$this$composed");
        interfaceC3901q.Y(1846094695);
        if (C3804c0.m()) {
            C3804c0.q(1846094695, i11, -1, "nl.kruidvat.customer.app.ui.common.sideBorder.<anonymous> (KVHeader.kt:512)");
        }
        final float fO1 = ((e) interfaceC3901q.Q(c1.h())).O1(f11);
        m.Companion companion = m.INSTANCE;
        boolean zE = interfaceC3901q.e(j11) | interfaceC3901q.c(fO1);
        Object objE = interfaceC3901q.E();
        if (zE || objE == InterfaceC3901q.INSTANCE.a()) {
            objE = new l() { // from class: tb0.l6
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return C3158t6.L(j11, fO1, (f) obj);
                }
            };
            interfaceC3901q.w(objE);
        }
        m mVarB = s4.k.b(companion, (l) objE);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        interfaceC3901q.R();
        return mVarB;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 L(long j11, float f11, f drawBehind) {
        s.i(drawBehind, "$this$drawBehind");
        float fIntBitsToFloat = Float.intBitsToFloat((int) (drawBehind.a() >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (drawBehind.a() & 4294967295L));
        f.c0(drawBehind, j11, u4.e.e((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L)), u4.e.e((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L)), f11, 0, null, 0.0f, null, 0, 496, null);
        f.c0(drawBehind, j11, u4.e.e((((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L)), u4.e.e((((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L)), f11, 0, null, 0.0f, null, 0, 496, null);
        return j0.f45804a;
    }

    public static final m M(m topBorder, final float f11, final long j11, final float f12) {
        s.i(topBorder, "$this$topBorder");
        return topBorder.x(k.c(topBorder, null, new q() { // from class: tb0.j6
            @Override // z30.q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return C3158t6.N(j11, f11, f12, (m) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
            }
        }, 1, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m N(final long j11, float f11, float f12, m composed, InterfaceC3901q interfaceC3901q, int i11) {
        s.i(composed, "$this$composed");
        interfaceC3901q.Y(2053199777);
        if (C3804c0.m()) {
            C3804c0.q(2053199777, i11, -1, "nl.kruidvat.customer.app.ui.common.topBorder.<anonymous> (KVHeader.kt:457)");
        }
        e eVar = (e) interfaceC3901q.Q(c1.h());
        final float fO1 = eVar.O1(f11);
        final float fO12 = eVar.O1(f12);
        m.Companion companion = m.INSTANCE;
        boolean zE = interfaceC3901q.e(j11) | interfaceC3901q.c(fO12) | interfaceC3901q.c(fO1);
        Object objE = interfaceC3901q.E();
        if (zE || objE == InterfaceC3901q.INSTANCE.a()) {
            objE = new l() { // from class: tb0.d6
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return C3158t6.O(j11, fO12, fO1, (f) obj);
                }
            };
            interfaceC3901q.w(objE);
        }
        m mVarB = s4.k.b(companion, (l) objE);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        interfaceC3901q.R();
        return mVarB;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 O(long j11, float f11, float f12, f drawBehind) {
        s.i(drawBehind, "$this$drawBehind");
        float fIntBitsToFloat = Float.intBitsToFloat((int) (drawBehind.a() >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (drawBehind.a() & 4294967295L));
        f.c0(drawBehind, j11, u4.e.e((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L)), u4.e.e((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(f11)) & 4294967295L)), f12, 0, null, 0.0f, null, 0, 496, null);
        float f13 = f11 * 2;
        f.H0(drawBehind, j11, 180.0f, 90.0f, false, u4.e.INSTANCE.c(), u4.k.d((((long) Float.floatToRawIntBits(f13)) << 32) | (((long) Float.floatToRawIntBits(f13)) & 4294967295L)), 0.0f, new Stroke(f12, 0.0f, 0, 0, null, 30, null), null, 0, 832, null);
        f.c0(drawBehind, j11, u4.e.e((((long) Float.floatToRawIntBits(f11)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L)), u4.e.e((((long) Float.floatToRawIntBits(fIntBitsToFloat - f11)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L)), f12, 0, null, 0.0f, null, 0, 496, null);
        f.H0(drawBehind, j11, 270.0f, 90.0f, false, u4.e.e((((long) Float.floatToRawIntBits(fIntBitsToFloat - f13)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L)), u4.k.d((((long) Float.floatToRawIntBits(f13)) << 32) | (((long) Float.floatToRawIntBits(f13)) & 4294967295L)), 0.0f, new Stroke(f12, 0.0f, 0, 0, null, 30, null), null, 0, 832, null);
        f.c0(drawBehind, j11, u4.e.e((((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L)), u4.e.e((((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(f11)) & 4294967295L)), f12, 0, null, 0.0f, null, 0, 496, null);
        return j0.f45804a;
    }

    public static final void q(final String decoration, final int i11, m mVar, InterfaceC3901q interfaceC3901q, final int i12, final int i13) {
        int i14;
        final m mVar2;
        s.i(decoration, "decoration");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(334150735);
        if ((i12 & 6) == 0) {
            i14 = (interfaceC3901qJ.X(decoration) ? 4 : 2) | i12;
        } else {
            i14 = i12;
        }
        if ((i12 & 48) == 0) {
            i14 |= interfaceC3901qJ.d(i11) ? 32 : 16;
        }
        int i15 = i13 & 4;
        if (i15 != 0) {
            i14 |= 384;
        } else if ((i12 & 384) == 0) {
            i14 |= interfaceC3901qJ.X(mVar) ? 256 : 128;
        }
        if (interfaceC3901qJ.q((i14 & 147) != 146, i14 & 1)) {
            if (i15 != 0) {
                mVar = m.INSTANCE;
            }
            if (C3804c0.m()) {
                C3804c0.q(334150735, i14, -1, "nl.kruidvat.customer.app.ui.common.Decoration (KVHeader.kt:132)");
            }
            m mVar3 = mVar;
            c0.d(mVar3, null, false, h4.m.e(1734718245, true, new q() { // from class: tb0.o6
                @Override // z30.q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return C3158t6.r(i11, decoration, (d0) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                }
            }, interfaceC3901qJ, 54), interfaceC3901qJ, ((i14 >> 6) & 14) | 3072, 6);
            if (C3804c0.m()) {
                C3804c0.p();
            }
            mVar2 = mVar3;
        } else {
            interfaceC3901qJ.N();
            mVar2 = mVar;
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new p() { // from class: tb0.p6
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return C3158t6.s(decoration, i11, mVar2, i12, i13, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 r(int i11, String str, d0 BoxWithConstraints, InterfaceC3901q interfaceC3901q, int i12) {
        int i13;
        InterfaceC3901q interfaceC3901q2 = interfaceC3901q;
        s.i(BoxWithConstraints, "$this$BoxWithConstraints");
        if ((i12 & 6) == 0) {
            i13 = i12 | (interfaceC3901q2.X(BoxWithConstraints) ? 4 : 2);
        } else {
            i13 = i12;
        }
        if (interfaceC3901q2.q((i13 & 19) != 18, i13 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1734718245, i13, -1, "nl.kruidvat.customer.app.ui.common.Decoration.<anonymous> (KVHeader.kt:136)");
            }
            int iE = ((int) BoxWithConstraints.e()) / i11;
            j.f fVarG = j.f70622a.g();
            m.Companion companion = m.INSTANCE;
            e.Companion companion2 = o4.e.INSTANCE;
            m mVarJ = BoxWithConstraints.j(companion, companion2.e());
            e.c cVarL = companion2.l();
            int i14 = 6;
            InterfaceC2455v0 interfaceC2455v0B = q3.b(fVarG, cVarL, interfaceC3901q2, 6);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q2, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q2.t();
            m mVarE = k.e(interfaceC3901q2, mVarJ);
            g.Companion companion3 = g.INSTANCE;
            z30.a<g> aVarB = companion3.b();
            if (interfaceC3901q2.l() == null) {
                C3873m.d();
            }
            interfaceC3901q2.J();
            if (interfaceC3901q2.getInserting()) {
                interfaceC3901q2.M(aVarB);
            } else {
                interfaceC3901q2.u();
            }
            InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901q2);
            C3970z5.i(interfaceC3901qC, interfaceC2455v0B, companion3.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion3.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion3.c());
            C3970z5.g(interfaceC3901qC, companion3.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion3.e());
            u3 u3Var = u3.f70811a;
            interfaceC3901q2.Y(-555331653);
            int i15 = 0;
            while (i15 < iE) {
                C3423nc.o(str, x3.w(m.INSTANCE, i.j(i11)), s5.a.a(nl.kruidvat.voordeelkaart.R.color.textColor, interfaceC3901q2, i14), null, x.g(i11), null, FontWeight.INSTANCE.b(), c.a(), 0L, null, i6.j.h(i6.j.INSTANCE.a()), 0L, 0, false, 0, 0, null, null, interfaceC3901q, 14155776, 0, 260904);
                i15++;
                interfaceC3901q2 = interfaceC3901q;
                iE = iE;
                i14 = i14;
            }
            interfaceC3901q.R();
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
    public static final j0 s(String str, int i11, m mVar, int i12, int i13, InterfaceC3901q interfaceC3901q, int i14) {
        q(str, i11, mVar, interfaceC3901q, C3905q3.a(i12 | 1), i13);
        return j0.f45804a;
    }

    public static final void t(int i11, final m mVar, InterfaceC3901q interfaceC3901q, final int i12, final int i13) {
        int i14;
        final int i15;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-430213727);
        if ((i12 & 6) == 0) {
            i14 = (interfaceC3901qJ.d(i11) ? 4 : 2) | i12;
        } else {
            i14 = i12;
        }
        int i16 = i13 & 2;
        if (i16 != 0) {
            i14 |= 48;
        } else if ((i12 & 48) == 0) {
            i14 |= interfaceC3901qJ.X(mVar) ? 32 : 16;
        }
        if (interfaceC3901qJ.q((i14 & 19) != 18, i14 & 1)) {
            if (i16 != 0) {
                mVar = m.INSTANCE;
            }
            m mVar2 = mVar;
            if (C3804c0.m()) {
                C3804c0.q(-430213727, i14, -1, "nl.kruidvat.customer.app.ui.common.KVDecoration (KVHeader.kt:119)");
            }
            int i17 = i14 << 3;
            i15 = i11;
            q("•", i15, mVar2, interfaceC3901qJ, (i17 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) | 6 | (i17 & 896), 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
            mVar = mVar2;
        } else {
            i15 = i11;
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new p() { // from class: tb0.n6
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return C3158t6.u(i15, mVar, i12, i13, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 u(int i11, m mVar, int i12, int i13, InterfaceC3901q interfaceC3901q, int i14) {
        t(i11, mVar, interfaceC3901q, C3905q3.a(i12 | 1), i13);
        return j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:79:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void v(o4.m r28, final java.lang.String r29, final java.lang.String r30, final java.lang.String r31, boolean r32, final z30.a<l30.j0> r33, kotlin.InterfaceC3901q r34, final int r35, final int r36) {
        /*
            Method dump skipped, instruction units count: 378
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C3158t6.v(o4.m, java.lang.String, java.lang.String, java.lang.String, boolean, z30.a, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 w(boolean z11, z30.a aVar, final String str, InterfaceC3901q interfaceC3901q, int i11) {
        InterfaceC3901q interfaceC3901q2 = interfaceC3901q;
        if (interfaceC3901q2.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-694249514, i11, -1, "nl.kruidvat.customer.app.ui.common.KVGenericSingleButtonDialog.<anonymous> (KVHeader.kt:594)");
            }
            if (z11) {
                interfaceC3901q2.Y(-2138943476);
            } else {
                interfaceC3901q2.Y(-2119675953);
                m mVarH = x3.h(m.INSTANCE, 0.0f, 1, null);
                InterfaceC2455v0 interfaceC2455v0I = t2.s.i(o4.e.INSTANCE.e(), false);
                int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q2, 0));
                InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q2.t();
                m mVarE = k.e(interfaceC3901q2, mVarH);
                g.Companion companion = g.INSTANCE;
                z30.a<g> aVarB = companion.b();
                if (interfaceC3901q2.l() == null) {
                    C3873m.d();
                }
                interfaceC3901q2.J();
                if (interfaceC3901q2.getInserting()) {
                    interfaceC3901q2.M(aVarB);
                } else {
                    interfaceC3901q2.u();
                }
                InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901q2);
                C3970z5.i(interfaceC3901qC, interfaceC2455v0I, companion.d());
                C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion.f());
                C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion.c());
                C3970z5.g(interfaceC3901qC, companion.a());
                C3970z5.i(interfaceC3901qC, mVarE, companion.e());
                y yVar = y.f70889a;
                C3543w0.d(aVar, null, false, null, C3471r0.f79157a.b(ce0.a.Y(), 0L, 0L, 0L, interfaceC3901q2, (C3471r0.f79174r << 12) | 6, 14), null, null, null, null, h4.m.e(1502976039, true, new q() { // from class: tb0.f6
                    @Override // z30.q
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return C3158t6.x(str, (t3) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                    }
                }, interfaceC3901q2, 54), interfaceC3901q2, 805306368, 494);
                interfaceC3901q2 = interfaceC3901q2;
                interfaceC3901q2.y();
            }
            interfaceC3901q2.R();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q2.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 x(String str, t3 Button, InterfaceC3901q interfaceC3901q, int i11) {
        s.i(Button, "$this$Button");
        if (interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1502976039, i11, -1, "nl.kruidvat.customer.app.ui.common.KVGenericSingleButtonDialog.<anonymous>.<anonymous>.<anonymous> (KVHeader.kt:603)");
            }
            long jQ = ce0.a.Q();
            long jG = x.g(21);
            long jG2 = x.g(24);
            C3423nc.o(str, null, jQ, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), jG, FontWeight.INSTANCE.h(), null, null, c.c(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, jG2, null, null, null, 0, 0, null, 16646104, null), interfaceC3901q, 384, 0, 131066);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 y(String str, boolean z11, r2.m mVar, z30.a aVar, InterfaceC3901q interfaceC3901q, int i11) {
        InterfaceC3901q interfaceC3901q2;
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(640514266, i11, -1, "nl.kruidvat.customer.app.ui.common.KVGenericSingleButtonDialog.<anonymous> (KVHeader.kt:551)");
            }
            j.f fVarH = j.f70622a.h();
            m.Companion companion = m.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0B = q3.b(fVarH, o4.e.INSTANCE.l(), interfaceC3901q, 6);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            m mVarE = k.e(interfaceC3901q, companion);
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0B, companion2.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion2.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion2.c());
            C3970z5.g(interfaceC3901qC, companion2.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion2.e());
            C3423nc.o(str, t3.e(u3.f70811a, companion, 1.0f, false, 2, null), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), x.g(21), new FontWeight(700), null, null, c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, x.g(24), null, null, null, 0, 0, null, 16646104, null), interfaceC3901q, 0, 0, 131068);
            if (z11) {
                interfaceC3901q.Y(84786492);
                a4.a(x3.w(companion, i.j(16)), interfaceC3901q, 6);
                interfaceC3901q2 = interfaceC3901q;
                C3559x2.e(d.c(nl.kruidvat.voordeelkaart.R.drawable.icon_toolbar_close, interfaceC3901q, 6), "", f0.l(companion, mVar, null, false, null, null, aVar, 28, null), 0L, interfaceC3901q2, z4.c.f91912g | 48, 8);
            } else {
                interfaceC3901q2 = interfaceC3901q;
                interfaceC3901q2.Y(66658436);
            }
            interfaceC3901q2.R();
            interfaceC3901q2.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 z(String str, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1173278437, i11, -1, "nl.kruidvat.customer.app.ui.common.KVGenericSingleButtonDialog.<anonymous> (KVHeader.kt:580)");
            }
            m mVarI = v2.i(m.INSTANCE, v2.d(0, interfaceC3901q, 0, 1), false, null, false, 14, null);
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(j.f70622a.k(), o4.e.INSTANCE.k(), interfaceC3901q, 0);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            m mVarE = k.e(interfaceC3901q, mVarI);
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion.c());
            C3970z5.g(interfaceC3901qC, companion.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion.e());
            t2.j0 j0Var = t2.j0.f70646a;
            long jG = x.g(16);
            long jG2 = x.g(20);
            C3423nc.o(str, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), jG, new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, c.c(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, jG2, null, null, null, 0, 0, null, 16646104, null), interfaceC3901q, 0, 0, 131070);
            interfaceC3901q.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }
}
