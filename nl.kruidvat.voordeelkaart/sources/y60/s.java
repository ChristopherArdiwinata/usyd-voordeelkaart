package y60;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Duration.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0000\u0018\u0000 \u00102\u00020\u0001:\u0001\bB\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\tR\u0014\u0010\u000f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\t¨\u0006\u0011"}, d2 = {"Ly60/s;", "", "", "overflowLimit", "", "allowSign", "<init>", "(JZ)V", "a", "J", "b", "Z", "c", "overflowThreshold", "d", "lastDigitMax", "e", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class s {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final s f90087f = new s(4611686018427387903L, true);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final s f90088g = new s(Long.MAX_VALUE, false);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final long overflowLimit;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final boolean allowSign;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final long overflowThreshold;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final long lastDigitMax;

    /* JADX INFO: renamed from: y60.s$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Duration.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\b¨\u0006\u000b"}, d2 = {"Ly60/s$a;", "", "<init>", "()V", "Ly60/s;", "iso", "Ly60/s;", "b", "()Ly60/s;", "default", "a", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final s a() {
            return s.f90088g;
        }

        public final s b() {
            return s.f90087f;
        }

        private Companion() {
        }
    }

    private s(long j11, boolean z11) {
        this.overflowLimit = j11;
        this.allowSign = z11;
        long j12 = 10;
        this.overflowThreshold = j11 / j12;
        this.lastDigitMax = j11 % j12;
    }
}
