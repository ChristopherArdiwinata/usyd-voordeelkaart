package i2;

import com.adyen.threeds2.R;
import i2.s;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Animation.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b \n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u0001*\b\b\u0001\u0010\u0003*\u00020\u00022\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004BG\b\u0000\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007\u0012\u0006\u0010\t\u001a\u00028\u0000\u0012\u0006\u0010\n\u001a\u00028\u0000\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00018\u0001¢\u0006\u0004\b\f\u0010\rBG\b\u0016\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007\u0012\u0006\u0010\t\u001a\u00028\u0000\u0012\u0006\u0010\n\u001a\u00028\u0000\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00018\u0001¢\u0006\u0004\b\f\u0010\u000fJ\u0017\u0010\u0012\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00028\u00012\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR&\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR*\u0010'\u001a\u00028\u00002\u0006\u0010 \u001a\u00028\u00008\u0000@@X\u0080\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R*\u0010+\u001a\u00028\u00002\u0006\u0010 \u001a\u00028\u00008\u0000@@X\u0080\u000e¢\u0006\u0012\n\u0004\b(\u0010\"\u001a\u0004\b)\u0010$\"\u0004\b*\u0010&R\u0016\u0010-\u001a\u00028\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010,R\u0016\u0010.\u001a\u00028\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010,R\u0014\u0010\u000b\u001a\u00028\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010,R\u0016\u00102\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0018\u00104\u001a\u0004\u0018\u00018\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010,R\u0014\u00106\u001a\u00028\u00018BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b0\u00105R\u0011\u0010\t\u001a\u00028\u00008F¢\u0006\u0006\u001a\u0004\b3\u0010$R\u0014\u0010\n\u001a\u00028\u00008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b/\u0010$R\u0014\u00109\u001a\u0002078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u00108R\u0014\u0010;\u001a\u00020\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b(\u0010:¨\u0006<"}, d2 = {"Li2/b2;", "T", "Li2/s;", "V", "Li2/f;", "Li2/p3;", "animationSpec", "Li2/u2;", "typeConverter", "initialValue", "targetValue", "initialVelocityVector", "<init>", "(Li2/p3;Li2/u2;Ljava/lang/Object;Ljava/lang/Object;Li2/s;)V", "Li2/k;", "(Li2/k;Li2/u2;Ljava/lang/Object;Ljava/lang/Object;Li2/s;)V", "", "playTimeNanos", "f", "(J)Ljava/lang/Object;", "b", "(J)Li2/s;", "", "toString", "()Ljava/lang/String;", "a", "Li2/p3;", "getAnimationSpec$animation_core", "()Li2/p3;", "Li2/u2;", "e", "()Li2/u2;", "value", "c", "Ljava/lang/Object;", "getMutableTargetValue$animation_core", "()Ljava/lang/Object;", "k", "(Ljava/lang/Object;)V", "mutableTargetValue", "d", "getMutableInitialValue$animation_core", "j", "mutableInitialValue", "Li2/s;", "initialValueVector", "targetValueVector", "g", "h", "J", "_durationNanos", "i", "_endVelocity", "()Li2/s;", "endVelocity", "", "()Z", "isInfinite", "()J", "durationNanos", "animation-core"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b2<T, V extends s> implements f<T, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final p3<V> animationSpec;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final u2<T, V> typeConverter;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private T mutableTargetValue;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private T mutableInitialValue;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private V initialValueVector;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private V targetValueVector;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final V initialVelocityVector;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private long _durationNanos;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private V _endVelocity;

    public b2(p3<V> p3Var, u2<T, V> u2Var, T t11, T t12, V v11) {
        V v12;
        this.animationSpec = p3Var;
        this.typeConverter = u2Var;
        this.mutableTargetValue = t12;
        this.mutableInitialValue = t11;
        this.initialValueVector = e().a().invoke(t11);
        this.targetValueVector = e().a().invoke(t12);
        this.initialVelocityVector = (v11 == null || (v12 = (V) t.e(v11)) == null) ? (V) t.g(e().a().invoke(t11)) : v12;
        this._durationNanos = -1L;
    }

    private final V h() {
        V v11 = this._endVelocity;
        if (v11 != null) {
            return v11;
        }
        V v12 = (V) this.animationSpec.d(this.initialValueVector, this.targetValueVector, this.initialVelocityVector);
        this._endVelocity = v12;
        return v12;
    }

    @Override // i2.f
    public boolean a() {
        return this.animationSpec.a();
    }

    @Override // i2.f
    public V b(long playTimeNanos) {
        return !c(playTimeNanos) ? (V) this.animationSpec.g(playTimeNanos, this.initialValueVector, this.targetValueVector, this.initialVelocityVector) : (V) h();
    }

    @Override // i2.f
    public long d() {
        if (this._durationNanos < 0) {
            this._durationNanos = this.animationSpec.c(this.initialValueVector, this.targetValueVector, this.initialVelocityVector);
        }
        return this._durationNanos;
    }

    @Override // i2.f
    public u2<T, V> e() {
        return this.typeConverter;
    }

    @Override // i2.f
    public T f(long playTimeNanos) {
        if (c(playTimeNanos)) {
            return g();
        }
        s sVarF = this.animationSpec.f(playTimeNanos, this.initialValueVector, this.targetValueVector, this.initialVelocityVector);
        int size = sVarF.getSize();
        for (int i11 = 0; i11 < size; i11++) {
            if (Float.isNaN(sVarF.a(i11))) {
                d1.b("AnimationVector cannot contain a NaN. " + sVarF + ". Animation: " + this + ", playTimeNanos: " + playTimeNanos);
            }
        }
        return (T) e().b().invoke(sVarF);
    }

    @Override // i2.f
    public T g() {
        return this.mutableTargetValue;
    }

    public final T i() {
        return this.mutableInitialValue;
    }

    public final void j(T t11) {
        if (kotlin.jvm.internal.s.e(t11, this.mutableInitialValue)) {
            return;
        }
        this.mutableInitialValue = t11;
        this.initialValueVector = e().a().invoke(t11);
        this._endVelocity = null;
        this._durationNanos = -1L;
    }

    public final void k(T t11) {
        if (kotlin.jvm.internal.s.e(this.mutableTargetValue, t11)) {
            return;
        }
        this.mutableTargetValue = t11;
        this.targetValueVector = e().a().invoke(t11);
        this._endVelocity = null;
        this._durationNanos = -1L;
    }

    public String toString() {
        return "TargetBasedAnimation: " + i() + " -> " + g() + ",initial velocity: " + this.initialVelocityVector + ", duration: " + h.b(this) + " ms,animationSpec: " + this.animationSpec;
    }

    public /* synthetic */ b2(k kVar, u2 u2Var, Object obj, Object obj2, s sVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((k<Object>) kVar, (u2<Object, s>) u2Var, obj, obj2, (i11 & 16) != 0 ? null : sVar);
    }

    public b2(k<T> kVar, u2<T, V> u2Var, T t11, T t12, V v11) {
        this(kVar.a(u2Var), u2Var, t11, t12, v11);
    }
}
