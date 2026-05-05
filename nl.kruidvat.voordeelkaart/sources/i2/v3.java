package i2;

import com.adyen.threeds2.R;
import i2.s;
import kotlin.Metadata;

/* JADX INFO: compiled from: DecayAnimationSpec.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0012\n\u0002\u0010\u0007\n\u0002\b\u0004\b\u0002\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\f\u001a\u00028\u00002\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000e\u001a\u00020\b2\u0006\u0010\n\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0010\u001a\u00028\u00002\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0010\u0010\rJ\u001f\u0010\u0011\u001a\u00028\u00002\u0006\u0010\n\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0018\u001a\u00028\u00008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0010\u0010\u0017R\u0016\u0010\u0019\u001a\u00028\u00008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0011\u0010\u0017R\u0016\u0010\u001a\u001a\u00028\u00008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000e\u0010\u0017R\u001a\u0010\u001e\u001a\u00020\u001b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\u001c\u001a\u0004\b\u0013\u0010\u001d¨\u0006\u001f"}, d2 = {"Li2/v3;", "Li2/s;", "V", "Li2/r3;", "Li2/j0;", "floatDecaySpec", "<init>", "(Li2/j0;)V", "", "playTimeNanos", "initialValue", "initialVelocity", "e", "(JLi2/s;Li2/s;)Li2/s;", "d", "(Li2/s;Li2/s;)J", "b", "c", "(Li2/s;Li2/s;)Li2/s;", "a", "Li2/j0;", "getFloatDecaySpec", "()Li2/j0;", "Li2/s;", "valueVector", "velocityVector", "targetVector", "", "F", "()F", "absVelocityThreshold", "animation-core"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class v3<V extends s> implements r3<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final j0 floatDecaySpec;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private V valueVector;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private V velocityVector;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private V targetVector;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final float absVelocityThreshold;

    public v3(j0 j0Var) {
        this.floatDecaySpec = j0Var;
        this.absVelocityThreshold = j0Var.getAbsVelocityThreshold();
    }

    @Override // i2.r3
    /* JADX INFO: renamed from: a, reason: from getter */
    public float getAbsVelocityThreshold() {
        return this.absVelocityThreshold;
    }

    @Override // i2.r3
    public V b(long playTimeNanos, V initialValue, V initialVelocity) {
        if (this.velocityVector == null) {
            this.velocityVector = (V) t.g(initialValue);
        }
        V v11 = this.velocityVector;
        if (v11 == null) {
            kotlin.jvm.internal.s.y("velocityVector");
            v11 = null;
        }
        int size = v11.getSize();
        for (int i11 = 0; i11 < size; i11++) {
            V v12 = this.velocityVector;
            if (v12 == null) {
                kotlin.jvm.internal.s.y("velocityVector");
                v12 = null;
            }
            v12.e(i11, this.floatDecaySpec.b(playTimeNanos, initialValue.a(i11), initialVelocity.a(i11)));
        }
        V v13 = this.velocityVector;
        if (v13 != null) {
            return v13;
        }
        kotlin.jvm.internal.s.y("velocityVector");
        return null;
    }

    @Override // i2.r3
    public V c(V initialValue, V initialVelocity) {
        if (this.targetVector == null) {
            this.targetVector = (V) t.g(initialValue);
        }
        V v11 = this.targetVector;
        if (v11 == null) {
            kotlin.jvm.internal.s.y("targetVector");
            v11 = null;
        }
        int size = v11.getSize();
        for (int i11 = 0; i11 < size; i11++) {
            V v12 = this.targetVector;
            if (v12 == null) {
                kotlin.jvm.internal.s.y("targetVector");
                v12 = null;
            }
            v12.e(i11, this.floatDecaySpec.d(initialValue.a(i11), initialVelocity.a(i11)));
        }
        V v13 = this.targetVector;
        if (v13 != null) {
            return v13;
        }
        kotlin.jvm.internal.s.y("targetVector");
        return null;
    }

    @Override // i2.r3
    public long d(V initialValue, V initialVelocity) {
        if (this.velocityVector == null) {
            this.velocityVector = (V) t.g(initialValue);
        }
        V v11 = this.velocityVector;
        if (v11 == null) {
            kotlin.jvm.internal.s.y("velocityVector");
            v11 = null;
        }
        int size = v11.getSize();
        long jMax = 0;
        for (int i11 = 0; i11 < size; i11++) {
            jMax = Math.max(jMax, this.floatDecaySpec.c(initialValue.a(i11), initialVelocity.a(i11)));
        }
        return jMax;
    }

    @Override // i2.r3
    public V e(long playTimeNanos, V initialValue, V initialVelocity) {
        if (this.valueVector == null) {
            this.valueVector = (V) t.g(initialValue);
        }
        V v11 = this.valueVector;
        if (v11 == null) {
            kotlin.jvm.internal.s.y("valueVector");
            v11 = null;
        }
        int size = v11.getSize();
        for (int i11 = 0; i11 < size; i11++) {
            V v12 = this.valueVector;
            if (v12 == null) {
                kotlin.jvm.internal.s.y("valueVector");
                v12 = null;
            }
            v12.e(i11, this.floatDecaySpec.e(playTimeNanos, initialValue.a(i11), initialVelocity.a(i11)));
        }
        V v13 = this.valueVector;
        if (v13 != null) {
            return v13;
        }
        kotlin.jvm.internal.s.y("valueVector");
        return null;
    }
}
