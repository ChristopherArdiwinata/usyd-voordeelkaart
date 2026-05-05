package kotlin;

import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import kotlin.AbstractC3870l3;
import kotlin.C3804c0;
import kotlin.C3881n0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import v4.r1;
import v4.t1;
import z30.a;

/* JADX INFO: renamed from: p3.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Colors.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0085\u0001\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\f\u001a\u00020\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0019\u0010\u0011\u001a\u00020\u0000*\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0017\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0013\u0010\u0014\" \u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\r0\u00158\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lv4/r1;", "primary", "primaryVariant", "secondary", "secondaryVariant", "background", "surface", "error", "onPrimary", "onSecondary", "onBackground", "onSurface", "onError", "Lp3/t;", "f", "(JJJJJJJJJJJJ)Lp3/t;", OTUXParamsKeys.OT_UX_BACKGROUND_COLOR, "c", "(Lp3/t;J)J", "d", "(JLz3/q;I)J", "Lz3/l3;", "a", "Lz3/l3;", "e", "()Lz3/l3;", "LocalColors", "material"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2771v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final AbstractC3870l3<Colors> f60758a = C3881n0.j(new a() { // from class: p3.u
        @Override // z30.a
        public final Object invoke() {
            return C2771v.b();
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Colors b() {
        return g(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 4095, null);
    }

    public static final long c(Colors colors, long j11) {
        return r1.p(j11, colors.h()) ? colors.e() : r1.p(j11, colors.i()) ? colors.e() : r1.p(j11, colors.j()) ? colors.f() : r1.p(j11, colors.k()) ? colors.f() : r1.p(j11, colors.a()) ? colors.c() : r1.p(j11, colors.l()) ? colors.g() : r1.p(j11, colors.b()) ? colors.d() : r1.INSTANCE.h();
    }

    public static final long d(long j11, InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(441849991, i11, -1, "androidx.compose.material.contentColorFor (Colors.kt:310)");
        }
        interfaceC3901q.Y(-583917585);
        long jC = c(C2762t2.f60738a.a(interfaceC3901q, 6), j11);
        if (jC == 16) {
            jC = ((r1) interfaceC3901q.Q(C2699k0.a())).getValue();
        }
        interfaceC3901q.R();
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return jC;
    }

    public static final AbstractC3870l3<Colors> e() {
        return f60758a;
    }

    public static final Colors f(long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j21, long j22, long j23) {
        return new Colors(j11, j12, j13, j14, j15, j16, j17, j18, j19, j21, j22, j23, true, null);
    }

    public static /* synthetic */ Colors g(long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j21, long j22, long j23, int i11, Object obj) {
        long jD = (i11 & 1) != 0 ? t1.d(4284612846L) : j11;
        long jD2 = (i11 & 2) != 0 ? t1.d(4281794739L) : j12;
        long jD3 = (i11 & 4) != 0 ? t1.d(4278442694L) : j13;
        long jD4 = (i11 & 8) != 0 ? t1.d(4278290310L) : j14;
        long jI = (i11 & 16) != 0 ? r1.INSTANCE.i() : j15;
        long jI2 = (i11 & 32) != 0 ? r1.INSTANCE.i() : j16;
        long jD5 = (i11 & 64) != 0 ? t1.d(4289724448L) : j17;
        long jI3 = (i11 & 128) != 0 ? r1.INSTANCE.i() : j18;
        long j24 = jD;
        long jA = (i11 & 256) != 0 ? r1.INSTANCE.a() : j19;
        long jA2 = (i11 & 512) != 0 ? r1.INSTANCE.a() : j21;
        long jA3 = (i11 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? r1.INSTANCE.a() : j22;
        if ((i11 & 2048) != 0) {
            j23 = r1.INSTANCE.i();
        }
        return f(j24, jD2, jD3, jD4, jI, jI2, jD5, jI3, jA, jA2, jA3, j23);
    }
}
