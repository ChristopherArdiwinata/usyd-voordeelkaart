package kotlin;

import com.adyen.threeds2.R;
import i2.h0;
import i2.l;
import i2.m1;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import y3.l0;

/* JADX INFO: renamed from: v3.e5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MotionScheme.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\ba\u0018\u0000 \u00062\u00020\u0001:\u0002\u0006\bJ\u001b\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u0004\b\u0000\u0010\u0002H&¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u0004\b\u0000\u0010\u0002H&¢\u0006\u0004\b\u0006\u0010\u0005J\u001b\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u0004\b\u0000\u0010\u0002H&¢\u0006\u0004\b\u0007\u0010\u0005J\u001b\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u0004\b\u0000\u0010\u0002H&¢\u0006\u0004\b\b\u0010\u0005J\u001b\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u0004\b\u0000\u0010\u0002H&¢\u0006\u0004\b\t\u0010\u0005J\u001b\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u0004\b\u0000\u0010\u0002H&¢\u0006\u0004\b\n\u0010\u0005ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000bÀ\u0006\u0001"}, d2 = {"Lv3/e5;", "", "T", "Li2/h0;", "f", "()Li2/h0;", "a", "c", "b", "e", "d", "material3"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface InterfaceC3281e5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = Companion.f77765a;

    /* JADX INFO: renamed from: v3.e5$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: MotionScheme.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lv3/e5$a;", "", "<init>", "()V", "Lv3/e5;", "a", "()Lv3/e5;", "material3"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Companion f77765a = new Companion();

        private Companion() {
        }

        public final InterfaceC3281e5 a() {
            return b.f77766b;
        }
    }

    /* JADX INFO: renamed from: v3.e5$b */
    /* JADX INFO: compiled from: MotionScheme.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\n\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\u0004\b\u0000\u0010\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\u0004\b\u0000\u0010\u0004H\u0016¢\u0006\u0004\b\b\u0010\u0007J\u001b\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\u0004\b\u0000\u0010\u0004H\u0016¢\u0006\u0004\b\t\u0010\u0007J\u001b\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\u0004\b\u0000\u0010\u0004H\u0016¢\u0006\u0004\b\n\u0010\u0007J\u001b\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\u0004\b\u0000\u0010\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\u0007J\u001b\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\u0004\b\u0000\u0010\u0004H\u0016¢\u0006\u0004\b\f\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000fR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000fR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u000fR\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u000fR\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u000fR\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u000f¨\u0006\u0018"}, d2 = {"Lv3/e5$b;", "Lv3/e5;", "<init>", "()V", "T", "Li2/h0;", "f", "()Li2/h0;", "a", "c", "b", "e", "d", "Li2/m1;", "", "Li2/m1;", "defaultSpatialSpec", "fastSpatialSpec", "slowSpatialSpec", "defaultEffectsSpec", "g", "fastEffectsSpec", "h", "slowEffectsSpec", "material3"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private static final class b implements InterfaceC3281e5 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f77766b = new b();

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private static final m1<Object> defaultSpatialSpec;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private static final m1<Object> fastSpatialSpec;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private static final m1<Object> slowSpatialSpec;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        private static final m1<Object> defaultEffectsSpec;

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
        private static final m1<Object> fastEffectsSpec;

        /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
        private static final m1<Object> slowEffectsSpec;

        static {
            l0 l0Var = l0.f89151a;
            defaultSpatialSpec = l.j(l0Var.c(), l0Var.d(), null, 4, null);
            fastSpatialSpec = l.j(l0Var.g(), l0Var.h(), null, 4, null);
            slowSpatialSpec = l.j(l0Var.k(), l0Var.l(), null, 4, null);
            defaultEffectsSpec = l.j(l0Var.a(), l0Var.b(), null, 4, null);
            fastEffectsSpec = l.j(l0Var.e(), l0Var.f(), null, 4, null);
            slowEffectsSpec = l.j(l0Var.i(), l0Var.j(), null, 4, null);
        }

        private b() {
        }

        @Override // kotlin.InterfaceC3281e5
        public <T> h0<T> a() {
            m1<Object> m1Var = fastSpatialSpec;
            s.g(m1Var, "null cannot be cast to non-null type androidx.compose.animation.core.FiniteAnimationSpec<T of androidx.compose.material3.MotionScheme.StandardMotionSchemeImpl.fastSpatialSpec>");
            return m1Var;
        }

        @Override // kotlin.InterfaceC3281e5
        public <T> h0<T> b() {
            m1<Object> m1Var = defaultEffectsSpec;
            s.g(m1Var, "null cannot be cast to non-null type androidx.compose.animation.core.FiniteAnimationSpec<T of androidx.compose.material3.MotionScheme.StandardMotionSchemeImpl.defaultEffectsSpec>");
            return m1Var;
        }

        @Override // kotlin.InterfaceC3281e5
        public <T> h0<T> c() {
            m1<Object> m1Var = slowSpatialSpec;
            s.g(m1Var, "null cannot be cast to non-null type androidx.compose.animation.core.FiniteAnimationSpec<T of androidx.compose.material3.MotionScheme.StandardMotionSchemeImpl.slowSpatialSpec>");
            return m1Var;
        }

        @Override // kotlin.InterfaceC3281e5
        public <T> h0<T> d() {
            m1<Object> m1Var = slowEffectsSpec;
            s.g(m1Var, "null cannot be cast to non-null type androidx.compose.animation.core.FiniteAnimationSpec<T of androidx.compose.material3.MotionScheme.StandardMotionSchemeImpl.slowEffectsSpec>");
            return m1Var;
        }

        @Override // kotlin.InterfaceC3281e5
        public <T> h0<T> e() {
            m1<Object> m1Var = fastEffectsSpec;
            s.g(m1Var, "null cannot be cast to non-null type androidx.compose.animation.core.FiniteAnimationSpec<T of androidx.compose.material3.MotionScheme.StandardMotionSchemeImpl.fastEffectsSpec>");
            return m1Var;
        }

        @Override // kotlin.InterfaceC3281e5
        public <T> h0<T> f() {
            m1<Object> m1Var = defaultSpatialSpec;
            s.g(m1Var, "null cannot be cast to non-null type androidx.compose.animation.core.FiniteAnimationSpec<T of androidx.compose.material3.MotionScheme.StandardMotionSchemeImpl.defaultSpatialSpec>");
            return m1Var;
        }
    }

    <T> h0<T> a();

    <T> h0<T> b();

    <T> h0<T> c();

    <T> h0<T> d();

    <T> h0<T> e();

    <T> h0<T> f();
}
