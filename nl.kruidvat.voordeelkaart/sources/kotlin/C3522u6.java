package kotlin;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import l6.i;
import n2.t1;
import n5.j;
import r2.k;
import v4.r1;
import v4.u1;

/* JADX INFO: renamed from: v3.u6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Ripple.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\b\u0003\u0018\u00002\u00020\u0001B+\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bB!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00022\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0096\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lv3/u6;", "Ln2/t1;", "", "bounded", "Ll6/i;", "radius", "Lv4/u1;", "colorProducer", "Lv4/r1;", "color", "<init>", "(ZFLv4/u1;J)V", "(ZFJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Lr2/k;", "interactionSource", "Ln5/j;", "a", "(Lr2/k;)Ln5/j;", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Z", "b", "F", "c", "Lv4/u1;", "d", "J", "material3"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class C3522u6 implements t1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final boolean bounded;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final float radius;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final u1 colorProducer;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final long color;

    /* JADX INFO: renamed from: v3.u6$a */
    /* JADX INFO: compiled from: Ripple.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a implements u1 {
        a() {
        }

        @Override // v4.u1
        public final long a() {
            return C3522u6.this.color;
        }
    }

    public /* synthetic */ C3522u6(boolean z11, float f11, long j11, DefaultConstructorMarker defaultConstructorMarker) {
        this(z11, f11, j11);
    }

    @Override // n2.t1
    public j a(k interactionSource) {
        u1 aVar = this.colorProducer;
        if (aVar == null) {
            aVar = new a();
        }
        return new C3248c2(interactionSource, this.bounded, this.radius, aVar, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof C3522u6)) {
            return false;
        }
        C3522u6 c3522u6 = (C3522u6) other;
        if (this.bounded == c3522u6.bounded && i.l(this.radius, c3522u6.radius) && s.e(this.colorProducer, c3522u6.colorProducer)) {
            return r1.p(this.color, c3522u6.color);
        }
        return false;
    }

    @Override // n2.t1
    public int hashCode() {
        int iHashCode = ((Boolean.hashCode(this.bounded) * 31) + i.m(this.radius)) * 31;
        u1 u1Var = this.colorProducer;
        return ((iHashCode + (u1Var != null ? u1Var.hashCode() : 0)) * 31) + r1.v(this.color);
    }

    private C3522u6(boolean z11, float f11, u1 u1Var, long j11) {
        this.bounded = z11;
        this.radius = f11;
        this.colorProducer = u1Var;
        this.color = j11;
    }

    private C3522u6(boolean z11, float f11, long j11) {
        this(z11, f11, (u1) null, j11);
    }
}
