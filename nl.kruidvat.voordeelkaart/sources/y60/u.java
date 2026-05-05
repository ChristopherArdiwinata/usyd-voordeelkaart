package y60;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import y60.w;

/* JADX INFO: compiled from: MonoTimeSource.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\u0006J\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\n¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0014¨\u0006\u0016"}, d2 = {"Ly60/u;", "", "<init>", "()V", "", "e", "()J", "", "toString", "()Ljava/lang/String;", "Ly60/w$a$a;", "d", "timeMark", "Ly60/b;", "c", "(J)J", "one", "another", "b", "(JJ)J", "J", "zero", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class u implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u f90093a = new u();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final long zero = System.nanoTime();

    private u() {
    }

    private final long e() {
        return System.nanoTime() - zero;
    }

    @Override // y60.w
    public /* bridge */ /* synthetic */ v a() {
        return w.a.C1321a.b(d());
    }

    public final long b(long one, long another) {
        return t.d(one, another, e.NANOSECONDS);
    }

    public final long c(long timeMark) {
        return t.b(e(), timeMark, e.NANOSECONDS);
    }

    public long d() {
        return w.a.C1321a.d(e());
    }

    public String toString() {
        return "TimeSource(System.nanoTime())";
    }
}
