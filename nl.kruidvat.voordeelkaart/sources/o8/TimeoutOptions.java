package o8;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import y60.b;

/* JADX INFO: renamed from: o8.o, reason: from toString */
/* JADX INFO: compiled from: SessionWorker.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0080\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0003\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001d\u0010\u0004\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0014\u0010\u0017R\u001d\u0010\u0005\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u0018\u0010\u0017R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001c"}, d2 = {"Lo8/o;", "", "Ly60/b;", "initialTimeout", "additionalTime", "idleTimeout", "Lo8/n;", "timeSource", "<init>", "(JJJLo8/n;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "c", "()J", "b", "d", "Lo8/n;", "()Lo8/n;", "glance_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class TimeoutOptions {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final long initialTimeout;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final long additionalTime;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final long idleTimeout;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final n timeSource;

    public /* synthetic */ TimeoutOptions(long j11, long j12, long j13, n nVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(j11, j12, j13, nVar);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getAdditionalTime() {
        return this.additionalTime;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getIdleTimeout() {
        return this.idleTimeout;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final long getInitialTimeout() {
        return this.initialTimeout;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final n getTimeSource() {
        return this.timeSource;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TimeoutOptions)) {
            return false;
        }
        TimeoutOptions timeoutOptions = (TimeoutOptions) other;
        return y60.b.q(this.initialTimeout, timeoutOptions.initialTimeout) && y60.b.q(this.additionalTime, timeoutOptions.additionalTime) && y60.b.q(this.idleTimeout, timeoutOptions.idleTimeout) && s.e(this.timeSource, timeoutOptions.timeSource);
    }

    public int hashCode() {
        return (((((y60.b.G(this.initialTimeout) * 31) + y60.b.G(this.additionalTime)) * 31) + y60.b.G(this.idleTimeout)) * 31) + this.timeSource.hashCode();
    }

    public String toString() {
        return "TimeoutOptions(initialTimeout=" + ((Object) y60.b.S(this.initialTimeout)) + ", additionalTime=" + ((Object) y60.b.S(this.additionalTime)) + ", idleTimeout=" + ((Object) y60.b.S(this.idleTimeout)) + ", timeSource=" + this.timeSource + ')';
    }

    private TimeoutOptions(long j11, long j12, long j13, n nVar) {
        this.initialTimeout = j11;
        this.additionalTime = j12;
        this.idleTimeout = j13;
        this.timeSource = nVar;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ TimeoutOptions(long j11, long j12, long j13, n nVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        long jC;
        long jC2;
        long jC3;
        if ((i11 & 1) != 0) {
            b.Companion companion = y60.b.INSTANCE;
            jC = y60.d.C(45, y60.e.SECONDS);
        } else {
            jC = j11;
        }
        if ((i11 & 2) != 0) {
            b.Companion companion2 = y60.b.INSTANCE;
            jC2 = y60.d.C(5, y60.e.SECONDS);
        } else {
            jC2 = j12;
        }
        if ((i11 & 4) != 0) {
            b.Companion companion3 = y60.b.INSTANCE;
            jC3 = y60.d.C(5, y60.e.SECONDS);
        } else {
            jC3 = j13;
        }
        this(jC, jC2, jC3, (i11 & 8) != 0 ? n.INSTANCE.c() : nVar, null);
    }
}
