package kotlin;

import com.adyen.threeds2.R;
import kotlin.AbstractC3870l3;
import kotlin.C3881n0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import l6.i;
import n2.t1;
import v4.r1;
import z30.a;

/* JADX INFO: renamed from: v3.t6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Ripple.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a-\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\"\u001f\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012\"\u0014\u0010\u0014\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0012¨\u0006\u0015"}, d2 = {"", "bounded", "Ll6/i;", "radius", "Lv4/r1;", "color", "Ln2/t1;", "d", "(ZFJ)Ln2/t1;", "Lz3/l3;", "Lv3/q6;", "a", "Lz3/l3;", "c", "()Lz3/l3;", "LocalRippleConfiguration", "Lv3/u6;", "b", "Lv3/u6;", "DefaultBoundedRipple", "DefaultUnboundedRipple", "material3"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3507t6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final AbstractC3870l3<RippleConfiguration> f79397a = C3881n0.h(null, new a() { // from class: v3.s6
        @Override // z30.a
        public final Object invoke() {
            return C3507t6.b();
        }
    }, 1, null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final C3522u6 f79398b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final C3522u6 f79399c;

    static {
        i.Companion companion = i.INSTANCE;
        float fC = companion.c();
        r1.Companion companion2 = r1.INSTANCE;
        f79398b = new C3522u6(true, fC, companion2.h(), (DefaultConstructorMarker) null);
        f79399c = new C3522u6(false, companion.c(), companion2.h(), (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RippleConfiguration b() {
        return new RippleConfiguration(0L, null, 3, null);
    }

    public static final AbstractC3870l3<RippleConfiguration> c() {
        return f79397a;
    }

    public static final t1 d(boolean z11, float f11, long j11) {
        return (i.l(f11, i.INSTANCE.c()) && r1.p(j11, r1.INSTANCE.h())) ? z11 ? f79398b : f79399c : new C3522u6(z11, f11, j11, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ t1 e(boolean z11, float f11, long j11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = true;
        }
        if ((i11 & 2) != 0) {
            f11 = i.INSTANCE.c();
        }
        if ((i11 & 4) != 0) {
            j11 = r1.INSTANCE.h();
        }
        return d(z11, f11, j11);
    }
}
