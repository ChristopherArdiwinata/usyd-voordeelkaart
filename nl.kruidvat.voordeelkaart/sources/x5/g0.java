package x5;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Placeholder.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0087@\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\b\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\n"}, d2 = {"Lx5/g0;", "", "", "value", "h", "(I)I", "", "k", "(I)Ljava/lang/String;", "a", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
@y30.b
public final class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f85867b = h(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f85868c = h(2);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f85869d = h(3);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f85870e = h(4);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f85871f = h(5);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f85872g = h(6);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f85873h = h(7);

    /* JADX INFO: renamed from: x5.g0$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Placeholder.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\bR\u0017\u0010\r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u0017\u0010\u000f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0006\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0011\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0006\u001a\u0004\b\u0012\u0010\bR\u0017\u0010\u0013\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0006\u001a\u0004\b\u0014\u0010\b¨\u0006\u0015"}, d2 = {"Lx5/g0$a;", "", "<init>", "()V", "Lx5/g0;", "AboveBaseline", "I", "a", "()I", "Top", "g", "Bottom", "b", "Center", "c", "TextTop", "f", "TextBottom", "d", "TextCenter", "e", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int a() {
            return g0.f85867b;
        }

        public final int b() {
            return g0.f85869d;
        }

        public final int c() {
            return g0.f85870e;
        }

        public final int d() {
            return g0.f85872g;
        }

        public final int e() {
            return g0.f85873h;
        }

        public final int f() {
            return g0.f85871f;
        }

        public final int g() {
            return g0.f85868c;
        }

        private Companion() {
        }
    }

    public static final boolean i(int i11, int i12) {
        return i11 == i12;
    }

    public static int j(int i11) {
        return Integer.hashCode(i11);
    }

    public static String k(int i11) {
        return i(i11, f85867b) ? "AboveBaseline" : i(i11, f85868c) ? "Top" : i(i11, f85869d) ? "Bottom" : i(i11, f85870e) ? "Center" : i(i11, f85871f) ? "TextTop" : i(i11, f85872g) ? "TextBottom" : i(i11, f85873h) ? "TextCenter" : "Invalid";
    }

    public static int h(int i11) {
        return i11;
    }
}
