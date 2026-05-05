package cn;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: RetryStrategy.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\u0003J\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\u0003R\u0014\u0010\u000f\u001a\u00020\r8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\f\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010R\u0016\u0010\u0012\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000eR\u0016\u0010\u0013\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u000eR\u0016\u0010\u0015\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0010¨\u0006\u0016"}, d2 = {"Lcn/b;", "", "<init>", "()V", "", "b", "()J", "Ll30/j0;", "d", "", "c", "()Z", "a", "", "I", "DEFAULT_RETRIES", "J", "DEFAULT_WAIT_TIME_IN_MILLI", "numberOfRetries", "numberOfTriesLeft", "e", "timeToWait", "discovery-android-sdk_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final int DEFAULT_RETRIES = 3;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final long DEFAULT_WAIT_TIME_IN_MILLI = 1000;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private int numberOfRetries = 3;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private int numberOfTriesLeft = 3;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private long timeToWait = 1000;

    /* JADX INFO: renamed from: b, reason: from getter */
    private final long getTimeToWait() {
        return this.timeToWait;
    }

    private final void d() {
        try {
            Thread.sleep(getTimeToWait());
        } catch (InterruptedException unused) {
        }
    }

    public final void a() throws Exception {
        if (c()) {
            this.numberOfTriesLeft--;
            d();
            return;
        }
        throw new Exception("Retry Failed: Total " + this.numberOfRetries + " attempts made at interval " + getTimeToWait() + "ms");
    }

    public final boolean c() {
        return this.numberOfTriesLeft > 0;
    }
}
