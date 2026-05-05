package rb;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: RetryManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\n\u001a\u00020\tH\u0016ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0012R\u001f\u0010\u0014\u001a\u00020\t8\u0002@\u0002X\u0082\u000eø\u0001\u0002ø\u0001\u0001ø\u0001\u0000¢\u0006\u0006\n\u0004\b\r\u0010\u0013R\u0016\u0010\u0016\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0015\u0082\u0002\u000f\n\u0002\b!\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006\u0017"}, d2 = {"Lrb/d;", "Lrb/c;", "Lrb/e;", "retryManagerOptions", "<init>", "(Lrb/e;)V", "", "c", "()Z", "Ly60/b;", "a", "()J", "Ll30/j0;", "b", "()V", "", "d", "()I", "Lrb/e;", "J", "durationTillNextRetry", "I", "retryCount", "core_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final e retryManagerOptions;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private long durationTillNextRetry;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private int retryCount;

    public d(e retryManagerOptions) {
        s.i(retryManagerOptions, "retryManagerOptions");
        this.retryManagerOptions = retryManagerOptions;
        this.durationTillNextRetry = retryManagerOptions.getInitialDuration();
    }

    @Override // rb.c
    /* JADX INFO: renamed from: a, reason: from getter */
    public long getDurationTillNextRetry() {
        return this.durationTillNextRetry;
    }

    @Override // rb.c
    public void b() {
        this.retryCount++;
        this.durationTillNextRetry = y60.b.P(this.durationTillNextRetry, 2);
    }

    @Override // rb.c
    public boolean c() {
        return this.retryCount <= this.retryManagerOptions.getMaxRetries();
    }

    @Override // rb.c
    /* JADX INFO: renamed from: d, reason: from getter */
    public int getRetryCount() {
        return this.retryCount;
    }
}
