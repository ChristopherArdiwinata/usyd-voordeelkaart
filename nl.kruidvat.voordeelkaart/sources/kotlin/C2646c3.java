package kotlin;

import com.adyen.threeds2.R;
import kotlin.AbstractC3870l3;
import kotlin.C3881n0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import l6.i;
import n2.t1;
import u3.RippleAlpha;
import v4.r1;
import z30.a;

/* JADX INFO: renamed from: p3.c3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Ripple.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a-\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\"\u001f\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012\"\u0014\u0010\u0015\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0012\"\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018\"\u0014\u0010\u001b\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0018\"\u0014\u0010\u001c\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0018¨\u0006\u001d"}, d2 = {"", "bounded", "Ll6/i;", "radius", "Lv4/r1;", "color", "Ln2/t1;", "g", "(ZFJ)Ln2/t1;", "Lz3/l3;", "Lp3/z2;", "a", "Lz3/l3;", "f", "()Lz3/l3;", "LocalRippleConfiguration", "Lp3/d3;", "b", "Lp3/d3;", "DefaultBoundedRipple", "c", "DefaultUnboundedRipple", "Lu3/c;", "d", "Lu3/c;", "LightThemeHighContrastRippleAlpha", "e", "LightThemeLowContrastRippleAlpha", "DarkThemeRippleAlpha", "material"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2646c3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final AbstractC3870l3<RippleConfiguration> f60205a = C3881n0.h(null, new a() { // from class: p3.b3
        @Override // z30.a
        public final Object invoke() {
            return C2646c3.b();
        }
    }, 1, null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final C2653d3 f60206b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final C2653d3 f60207c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final RippleAlpha f60208d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final RippleAlpha f60209e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final RippleAlpha f60210f;

    static {
        i.Companion companion = i.INSTANCE;
        float fC = companion.c();
        r1.Companion companion2 = r1.INSTANCE;
        f60206b = new C2653d3(true, fC, companion2.h(), (DefaultConstructorMarker) null);
        f60207c = new C2653d3(false, companion.c(), companion2.h(), (DefaultConstructorMarker) null);
        f60208d = new RippleAlpha(0.16f, 0.24f, 0.08f, 0.24f);
        f60209e = new RippleAlpha(0.08f, 0.12f, 0.04f, 0.12f);
        f60210f = new RippleAlpha(0.08f, 0.12f, 0.04f, 0.1f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RippleConfiguration b() {
        return new RippleConfiguration(0L, null, 3, null);
    }

    public static final AbstractC3870l3<RippleConfiguration> f() {
        return f60205a;
    }

    public static final t1 g(boolean z11, float f11, long j11) {
        return (i.l(f11, i.INSTANCE.c()) && r1.p(j11, r1.INSTANCE.h())) ? z11 ? f60206b : f60207c : new C2653d3(z11, f11, j11, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ t1 h(boolean z11, float f11, long j11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = true;
        }
        if ((i11 & 2) != 0) {
            f11 = i.INSTANCE.c();
        }
        if ((i11 & 4) != 0) {
            j11 = r1.INSTANCE.h();
        }
        return g(z11, f11, j11);
    }
}
