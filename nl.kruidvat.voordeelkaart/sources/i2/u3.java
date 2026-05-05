package i2;

import com.adyen.threeds2.R;
import i2.s;
import kotlin.Metadata;

/* JADX INFO: compiled from: VectorizedAnimationSpec.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0013\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0011\b\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0006\u0010\nJ/\u0010\u0010\u001a\u00028\u00002\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J/\u0010\u0012\u001a\u00028\u00002\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0012\u0010\u0011J'\u0010\u0013\u001a\u00028\u00002\u0006\u0010\r\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001b\u001a\u00028\u00008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001c\u001a\u00028\u00008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0015\u0010\u001aR\u0016\u0010\u001d\u001a\u00028\u00008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0013\u0010\u001a¨\u0006\u001e"}, d2 = {"Li2/u3;", "Li2/s;", "V", "Li2/t3;", "Li2/u;", "anims", "<init>", "(Li2/u;)V", "Li2/i0;", "anim", "(Li2/i0;)V", "", "playTimeNanos", "initialValue", "targetValue", "initialVelocity", "f", "(JLi2/s;Li2/s;Li2/s;)Li2/s;", "g", "d", "(Li2/s;Li2/s;Li2/s;)Li2/s;", "c", "(Li2/s;Li2/s;Li2/s;)J", "a", "Li2/u;", "b", "Li2/s;", "valueVector", "velocityVector", "endVelocityVector", "animation-core"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class u3<V extends s> implements t3<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final u anims;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private V valueVector;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private V velocityVector;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private V endVelocityVector;

    /* JADX INFO: compiled from: VectorizedAnimationSpec.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"i2/u3$a", "Li2/u;", "", "index", "Li2/i0;", "get", "(I)Li2/i0;", "animation-core"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements u {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ i0 f36395a;

        a(i0 i0Var) {
            this.f36395a = i0Var;
        }

        @Override // i2.u
        public i0 get(int index) {
            return this.f36395a;
        }
    }

    public u3(u uVar) {
        this.anims = uVar;
    }

    @Override // i2.p3
    public long c(V initialValue, V targetValue, V initialVelocity) {
        int size = initialValue.getSize();
        long jMax = 0;
        for (int i11 = 0; i11 < size; i11++) {
            jMax = Math.max(jMax, this.anims.get(i11).e(initialValue.a(i11), targetValue.a(i11), initialVelocity.a(i11)));
        }
        return jMax;
    }

    @Override // i2.p3
    public V d(V initialValue, V targetValue, V initialVelocity) {
        if (this.endVelocityVector == null) {
            this.endVelocityVector = (V) t.g(initialVelocity);
        }
        V v11 = this.endVelocityVector;
        if (v11 == null) {
            kotlin.jvm.internal.s.y("endVelocityVector");
            v11 = null;
        }
        int size = v11.getSize();
        for (int i11 = 0; i11 < size; i11++) {
            V v12 = this.endVelocityVector;
            if (v12 == null) {
                kotlin.jvm.internal.s.y("endVelocityVector");
                v12 = null;
            }
            v12.e(i11, this.anims.get(i11).b(initialValue.a(i11), targetValue.a(i11), initialVelocity.a(i11)));
        }
        V v13 = this.endVelocityVector;
        if (v13 != null) {
            return v13;
        }
        kotlin.jvm.internal.s.y("endVelocityVector");
        return null;
    }

    @Override // i2.p3
    public V f(long playTimeNanos, V initialValue, V targetValue, V initialVelocity) {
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
            v12.e(i11, this.anims.get(i11).c(playTimeNanos, initialValue.a(i11), targetValue.a(i11), initialVelocity.a(i11)));
        }
        V v13 = this.valueVector;
        if (v13 != null) {
            return v13;
        }
        kotlin.jvm.internal.s.y("valueVector");
        return null;
    }

    @Override // i2.p3
    public V g(long playTimeNanos, V initialValue, V targetValue, V initialVelocity) {
        if (this.velocityVector == null) {
            this.velocityVector = (V) t.g(initialVelocity);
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
            v12.e(i11, this.anims.get(i11).d(playTimeNanos, initialValue.a(i11), targetValue.a(i11), initialVelocity.a(i11)));
        }
        V v13 = this.velocityVector;
        if (v13 != null) {
            return v13;
        }
        kotlin.jvm.internal.s.y("velocityVector");
        return null;
    }

    public u3(i0 i0Var) {
        this(new a(i0Var));
    }
}
