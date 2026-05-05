package i2;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: AnimationSpec.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B)\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ3\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00010\u000f\"\b\b\u0001\u0010\f*\u00020\u000b2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0096\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$¨\u0006%"}, d2 = {"Li2/o0;", "T", "Li2/k;", "Li2/d0;", "animation", "Li2/e1;", "repeatMode", "Li2/p1;", "initialStartOffset", "<init>", "(Li2/d0;Li2/e1;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Li2/s;", "V", "Li2/u2;", "converter", "Li2/p3;", "a", "(Li2/u2;)Li2/p3;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Li2/d0;", "getAnimation", "()Li2/d0;", "b", "Li2/e1;", "getRepeatMode", "()Li2/e1;", "c", "J", "getInitialStartOffset-Rmkjzm4", "()J", "animation-core"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class o0<T> implements k<T> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f36279d = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final d0<T> animation;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final e1 repeatMode;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final long initialStartOffset;

    public /* synthetic */ o0(d0 d0Var, e1 e1Var, long j11, DefaultConstructorMarker defaultConstructorMarker) {
        this(d0Var, e1Var, j11);
    }

    @Override // i2.k
    public <V extends s> p3<V> a(u2<T, V> converter) {
        return new w3(this.animation.a((u2) converter), this.repeatMode, this.initialStartOffset, null);
    }

    public boolean equals(Object other) {
        if (other instanceof o0) {
            o0 o0Var = (o0) other;
            if (kotlin.jvm.internal.s.e(o0Var.animation, this.animation) && o0Var.repeatMode == this.repeatMode && p1.d(o0Var.initialStartOffset, this.initialStartOffset)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (((this.animation.hashCode() * 31) + this.repeatMode.hashCode()) * 31) + p1.e(this.initialStartOffset);
    }

    private o0(d0<T> d0Var, e1 e1Var, long j11) {
        this.animation = d0Var;
        this.repeatMode = e1Var;
        this.initialStartOffset = j11;
    }
}
