package i2;

import com.adyen.threeds2.R;
import i2.s;
import kotlin.Metadata;

/* JADX INFO: compiled from: VectorizedAnimationSpec.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B!\b\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nB)\b\u0016\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\t\u0010\fJ0\u0010\u0012\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00028\u00002\u0006\u0010\u0010\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00028\u0000H\u0096\u0001¢\u0006\u0004\b\u0012\u0010\u0013J0\u0010\u0014\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00028\u00002\u0006\u0010\u0010\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00028\u0000H\u0096\u0001¢\u0006\u0004\b\u0014\u0010\u0013J(\u0010\u0015\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00028\u00002\u0006\u0010\u0010\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00028\u0000H\u0096\u0001¢\u0006\u0004\b\u0015\u0010\u0016J(\u0010\u0017\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00028\u00002\u0006\u0010\u0010\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00028\u0000H\u0096\u0001¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u001a\u001a\u0004\b\u001d\u0010\u001cR\u0014\u0010!\u001a\u00020\u001e8VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"Li2/a4;", "Li2/s;", "V", "Li2/t3;", "", "dampingRatio", "stiffness", "Li2/u;", "anims", "<init>", "(FFLi2/u;)V", "visibilityThreshold", "(FFLi2/s;)V", "", "playTimeNanos", "initialValue", "targetValue", "initialVelocity", "f", "(JLi2/s;Li2/s;Li2/s;)Li2/s;", "g", "c", "(Li2/s;Li2/s;Li2/s;)J", "d", "(Li2/s;Li2/s;Li2/s;)Li2/s;", "b", "F", "getDampingRatio", "()F", "getStiffness", "", "a", "()Z", "isInfinite", "animation-core"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a4<V extends s> implements t3<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ u3<V> f36014a;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final float dampingRatio;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final float stiffness;

    private a4(float f11, float f12, u uVar) {
        this.f36014a = new u3<>(uVar);
        this.dampingRatio = f11;
        this.stiffness = f12;
    }

    @Override // i2.t3, i2.p3
    public boolean a() {
        return this.f36014a.a();
    }

    @Override // i2.p3
    public long c(V initialValue, V targetValue, V initialVelocity) {
        return this.f36014a.c(initialValue, targetValue, initialVelocity);
    }

    @Override // i2.p3
    public V d(V initialValue, V targetValue, V initialVelocity) {
        return (V) this.f36014a.d(initialValue, targetValue, initialVelocity);
    }

    @Override // i2.p3
    public V f(long playTimeNanos, V initialValue, V targetValue, V initialVelocity) {
        return (V) this.f36014a.f(playTimeNanos, initialValue, targetValue, initialVelocity);
    }

    @Override // i2.p3
    public V g(long playTimeNanos, V initialValue, V targetValue, V initialVelocity) {
        return (V) this.f36014a.g(playTimeNanos, initialValue, targetValue, initialVelocity);
    }

    public a4(float f11, float f12, V v11) {
        this(f11, f12, q3.f(v11, f11, f12));
    }
}
