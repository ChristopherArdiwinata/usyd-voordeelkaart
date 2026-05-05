package a5;

import com.adyen.threeds2.R;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.u;
import v4.BlendModeColorFilter;
import v4.c1;
import v4.h4;
import v4.i4;
import v4.r1;
import v4.s1;
import v4.s3;

/* JADX INFO: compiled from: Vector.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001b\u0010\u0003\u001a\u00020\u0002*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0013\u0010\u0005\u001a\u00020\u0000*\u00020\u0000H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0015\u0010\b\u001a\u00020\u0002*\u0004\u0018\u00010\u0007H\u0000¢\u0006\u0004\b\b\u0010\t\"\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0017\u0010\u0015\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014\"\u0017\u0010\u0018\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0017\u0010\u0014\"\u0017\u0010\u001b\u001a\u00020\u00198\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0013\u001a\u0004\b\u001a\u0010\u0014\"\u0017\u0010\u001f\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0017\u0010!\u001a\u00020 8\u0006¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\f\u0010\u0014¨\u0006\""}, d2 = {"Lv4/r1;", "other", "", "e", "(JJ)Z", "g", "(J)J", "Lv4/s1;", "f", "(Lv4/s1;)Z", "", "La5/h;", "a", "Ljava/util/List;", "d", "()Ljava/util/List;", "EmptyPath", "Lv4/h4;", "b", "I", "()I", "DefaultStrokeLineCap", "Lv4/i4;", "c", "DefaultStrokeLineJoin", "Lv4/c1;", "getDefaultTintBlendMode", "DefaultTintBlendMode", "J", "getDefaultTintColor", "()J", "DefaultTintColor", "Lv4/s3;", "DefaultFillType", "ui"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final List<h> f826a = u.n();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f827b = h4.INSTANCE.a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f828c = i4.INSTANCE.b();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f829d = c1.INSTANCE.z();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final long f830e = r1.INSTANCE.g();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f831f = s3.INSTANCE.b();

    public static final int a() {
        return f831f;
    }

    public static final int b() {
        return f827b;
    }

    public static final int c() {
        return f828c;
    }

    public static final List<h> d() {
        return f826a;
    }

    public static final boolean e(long j11, long j12) {
        return r1.u(j11) == r1.u(j12) && r1.t(j11) == r1.t(j12) && r1.r(j11) == r1.r(j12);
    }

    public static final boolean f(s1 s1Var) {
        if (!(s1Var instanceof BlendModeColorFilter)) {
            return s1Var == null;
        }
        BlendModeColorFilter blendModeColorFilter = (BlendModeColorFilter) s1Var;
        int blendMode = blendModeColorFilter.getBlendMode();
        c1.Companion companion = c1.INSTANCE;
        return c1.E(blendMode, companion.z()) || c1.E(blendModeColorFilter.getBlendMode(), companion.B());
    }

    public static final long g(long j11) {
        return r1.q(j11) == 1.0f ? j11 : r1.n(j11, 1.0f, 0.0f, 0.0f, 0.0f, 14, null);
    }
}
