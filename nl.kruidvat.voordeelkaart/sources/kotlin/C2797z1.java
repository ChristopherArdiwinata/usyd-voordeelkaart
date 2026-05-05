package kotlin;

import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.AbstractC3870l3;
import kotlin.C3804c0;
import kotlin.C3881n0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import l6.i;
import v4.r1;
import z30.a;

/* JADX INFO: renamed from: p3.z1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ElevationOverlay.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u001a\u001f\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u0004\u0010\u0005\"\u001f\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\u00068\u0006¢\u0006\f\n\u0004\b\r\u0010\t\u001a\u0004\b\u000e\u0010\u000b¨\u0006\u0010"}, d2 = {"Lv4/r1;", OTUXParamsKeys.OT_UX_BACKGROUND_COLOR, "Ll6/i;", "elevation", "f", "(JFLz3/q;I)J", "Lz3/l3;", "Lp3/w1;", "a", "Lz3/l3;", "h", "()Lz3/l3;", "LocalElevationOverlay", "b", "g", "LocalAbsoluteElevation", "material"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2797z1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final AbstractC3870l3<InterfaceC2779w1> f60809a = C3881n0.j(new a() { // from class: p3.x1
        @Override // z30.a
        public final Object invoke() {
            return C2797z1.d();
        }
    });

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final AbstractC3870l3<i> f60810b = C3881n0.h(null, new a() { // from class: p3.y1
        @Override // z30.a
        public final Object invoke() {
            return C2797z1.c();
        }
    }, 1, null);

    /* JADX INFO: Access modifiers changed from: private */
    public static final i c() {
        return i.d(i.j(0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC2779w1 d() {
        return C2720n0.f60588a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long f(long j11, float f11, InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(1613340891, i11, -1, "androidx.compose.material.calculateForegroundColor (ElevationOverlay.kt:85)");
        }
        long jN = r1.n(C2771v.d(j11, interfaceC3901q, i11 & 14), ((((float) Math.log(f11 + 1)) * 4.5f) + 2.0f) / 100.0f, 0.0f, 0.0f, 0.0f, 14, null);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return jN;
    }

    public static final AbstractC3870l3<i> g() {
        return f60810b;
    }

    public static final AbstractC3870l3<InterfaceC2779w1> h() {
        return f60809a;
    }
}
