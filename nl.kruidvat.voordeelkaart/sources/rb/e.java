package rb;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: RetryManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001B\u001e\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR \u0010\u0005\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\f\n\u0004\b\n\u0010\f\u001a\u0004\b\b\u0010\r\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u000e"}, d2 = {"Lrb/e;", "", "", "maxRetries", "Ly60/b;", "initialDuration", "<init>", "(IJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "a", "I", "b", "()I", "J", "()J", "core_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final int maxRetries;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final long initialDuration;

    public /* synthetic */ e(int i11, long j11, DefaultConstructorMarker defaultConstructorMarker) {
        this(i11, j11);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getInitialDuration() {
        return this.initialDuration;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getMaxRetries() {
        return this.maxRetries;
    }

    private e(int i11, long j11) {
        this.maxRetries = i11;
        this.initialDuration = j11;
    }

    public /* synthetic */ e(int i11, long j11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? 4 : i11, (i12 & 2) != 0 ? y60.d.B(1.5d, y60.e.SECONDS) : j11, null);
    }
}
