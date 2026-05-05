package i2;

import com.adyen.threeds2.R;
import i2.s;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: VectorizedAnimationSpec.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B)\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ/\u0010\u0013\u001a\u00028\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J/\u0010\u0018\u001a\u00028\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00028\u00002\u0006\u0010\u0016\u001a\u00028\u00002\u0006\u0010\u0017\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0018\u0010\u0014J/\u0010\u0019\u001a\u00028\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00028\u00002\u0006\u0010\u0016\u001a\u00028\u00002\u0006\u0010\u0017\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0019\u0010\u0014J'\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00028\u00002\u0006\u0010\u0016\u001a\u00028\u00002\u0006\u0010\u0017\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001a\u0010#\u001a\u00020\f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001a\u0010 \u001a\u0004\b!\u0010\"R\u0014\u0010%\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010 R\u0014\u0010(\u001a\u00020&8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010'¨\u0006)"}, d2 = {"Li2/w3;", "Li2/s;", "V", "Li2/p3;", "Li2/s3;", "animation", "Li2/e1;", "repeatMode", "Li2/p1;", "initialStartOffset", "<init>", "(Li2/s3;Li2/e1;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "playTimeNanos", "h", "(J)J", "start", "startVelocity", "end", "i", "(JLi2/s;Li2/s;Li2/s;)Li2/s;", "initialValue", "targetValue", "initialVelocity", "f", "g", "c", "(Li2/s;Li2/s;Li2/s;)J", "a", "Li2/s3;", "b", "Li2/e1;", "J", "getDurationNanos$animation_core", "()J", "durationNanos", "d", "initialOffsetNanos", "", "()Z", "isInfinite", "animation-core"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class w3<V extends s> implements p3<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final s3<V> animation;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final e1 repeatMode;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final long durationNanos;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final long initialOffsetNanos;

    public /* synthetic */ w3(s3 s3Var, e1 e1Var, long j11, DefaultConstructorMarker defaultConstructorMarker) {
        this(s3Var, e1Var, j11);
    }

    private final long h(long playTimeNanos) {
        long j11 = this.initialOffsetNanos;
        if (playTimeNanos + j11 <= 0) {
            return 0L;
        }
        long j12 = playTimeNanos + j11;
        long j13 = this.durationNanos;
        long j14 = j12 / j13;
        return (this.repeatMode == e1.Restart || j14 % ((long) 2) == 0) ? j12 - (j14 * j13) : ((j14 + 1) * j13) - j12;
    }

    private final V i(long playTimeNanos, V start, V startVelocity, V end) {
        long j11 = this.initialOffsetNanos;
        long j12 = playTimeNanos + j11;
        long j13 = this.durationNanos;
        return j12 > j13 ? this.animation.g(j13 - j11, start, end, startVelocity) : startVelocity;
    }

    @Override // i2.p3
    public boolean a() {
        return true;
    }

    @Override // i2.p3
    public long c(V initialValue, V targetValue, V initialVelocity) {
        return Long.MAX_VALUE;
    }

    @Override // i2.p3
    public V f(long playTimeNanos, V initialValue, V targetValue, V initialVelocity) {
        return this.animation.f(h(playTimeNanos), initialValue, targetValue, i(playTimeNanos, initialValue, initialVelocity, targetValue));
    }

    @Override // i2.p3
    public V g(long playTimeNanos, V initialValue, V targetValue, V initialVelocity) {
        return this.animation.g(h(playTimeNanos), initialValue, targetValue, i(playTimeNanos, initialValue, initialVelocity, targetValue));
    }

    private w3(s3<V> s3Var, e1 e1Var, long j11) {
        this.animation = s3Var;
        this.repeatMode = e1Var;
        this.durationNanos = ((long) (s3Var.getDelayMillis() + s3Var.b())) * 1000000;
        this.initialOffsetNanos = j11 * 1000000;
    }
}
