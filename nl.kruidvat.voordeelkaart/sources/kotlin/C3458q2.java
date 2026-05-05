package kotlin;

import com.adyen.threeds2.R;
import kotlin.C3804c0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import l6.i;
import l6.j;
import v4.e4;
import v4.r1;
import y3.i0;
import y3.k0;
import y30.b;

/* JADX INFO: renamed from: v3.q2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: IconButtonDefaults.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\nB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\n\u001a\u00020\u0004*\u00020\u00072\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\r\u001a\u00020\fH\u0000¢\u0006\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0014\u001a\u00020\u00118G¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lv3/q2;", "", "<init>", "()V", "Lv3/p2;", "c", "(Lz3/q;I)Lv3/p2;", "Lv3/c1;", "Lv4/r1;", "localContentColor", "a", "(Lv3/c1;J)Lv3/p2;", "Lv3/q2$a;", "widthOption", "Ll6/l;", "d", "(I)J", "Lv4/e4;", "b", "(Lz3/q;I)Lv4/e4;", "standardShape", "material3"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3458q2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C3458q2 f79094a = new C3458q2();

    private C3458q2() {
    }

    public static /* synthetic */ long e(C3458q2 c3458q2, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = a.INSTANCE.b();
        }
        return c3458q2.d(i11);
    }

    public final C3443p2 a(ColorScheme colorScheme, long j11) {
        C3443p2 defaultIconButtonColorsCached = colorScheme.getDefaultIconButtonColorsCached();
        if (defaultIconButtonColorsCached != null) {
            return defaultIconButtonColorsCached;
        }
        r1.Companion companion = r1.INSTANCE;
        C3443p2 c3443p2 = new C3443p2(companion.g(), j11, companion.g(), r1.n(j11, k0.f89121a.a(), 0.0f, 0.0f, 0.0f, 14, null), null);
        colorScheme.j0(c3443p2);
        return c3443p2;
    }

    public final e4 b(InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(-377108005, i11, -1, "androidx.compose.material3.IconButtonDefaults.<get-standardShape> (IconButtonDefaults.kt:849)");
        }
        e4 e4VarG = C3328h7.g(i0.f89062a.b(), interfaceC3901q, 6);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return e4VarG;
    }

    public final C3443p2 c(InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(-1037266503, i11, -1, "androidx.compose.material3.IconButtonDefaults.iconButtonColors (IconButtonDefaults.kt:42)");
        }
        long value = ((r1) interfaceC3901q.Q(C3412n1.a())).getValue();
        C3443p2 c3443p2A = a(C3294f3.f77854a.a(interfaceC3901q, 6), value);
        if (!r1.p(c3443p2A.getContentColor(), value)) {
            c3443p2A = C3443p2.d(c3443p2A, 0L, value, 0L, r1.n(value, k0.f89121a.a(), 0.0f, 0.0f, 0.0f, 14, null), 5, null);
        }
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return c3443p2A;
    }

    public final long d(int widthOption) {
        float fJ;
        a.Companion companion = a.INSTANCE;
        if (a.e(widthOption, companion.a())) {
            i0 i0Var = i0.f89062a;
            fJ = i.j(i0Var.e() + i0Var.f());
        } else if (a.e(widthOption, companion.b())) {
            i0 i0Var2 = i0.f89062a;
            fJ = i.j(i0Var2.c() + i0Var2.c());
        } else if (a.e(widthOption, companion.c())) {
            i0 i0Var3 = i0.f89062a;
            fJ = i.j(i0Var3.g() + i0Var3.h());
        } else {
            fJ = i.j(0);
        }
        i0 i0Var4 = i0.f89062a;
        return j.a(i.j(i0Var4.d() + fJ), i0Var4.a());
    }

    /* JADX INFO: renamed from: v3.q2$a */
    /* JADX INFO: compiled from: IconButtonDefaults.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0087@\u0018\u0000 \u00062\u00020\u0001:\u0001\u0006B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0007"}, d2 = {"Lv3/q2$a;", "", "", "value", "d", "(I)I", "a", "material3"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    @b
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final int f79096b = d(0);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final int f79097c = d(1);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final int f79098d = d(2);

        /* JADX INFO: renamed from: v3.q2$a$a, reason: collision with other inner class name and from kotlin metadata */
        /* JADX INFO: compiled from: IconButtonDefaults.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\b¨\u0006\r"}, d2 = {"Lv3/q2$a$a;", "", "<init>", "()V", "Lv3/q2$a;", "Narrow", "I", "a", "()I", "Uniform", "b", "Wide", "c", "material3"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final int a() {
                return a.f79096b;
            }

            public final int b() {
                return a.f79097c;
            }

            public final int c() {
                return a.f79098d;
            }

            private Companion() {
            }
        }

        public static final boolean e(int i11, int i12) {
            return i11 == i12;
        }

        private static int d(int i11) {
            return i11;
        }
    }
}
