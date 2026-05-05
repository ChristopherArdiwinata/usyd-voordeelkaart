package t2;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: t2.e0, reason: from toString */
/* JADX INFO: compiled from: BoxWithConstraints.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0082\b\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u001c\u0010\u0017\u001a\u00020\u0014*\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0015H\u0097\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0014\u0010\u0019\u001a\u00020\u0014*\u00020\u0014H\u0097\u0001¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0014\u0010$\u001a\u00020!8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#R\u0014\u0010&\u001a\u00020!8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b%\u0010#¨\u0006'"}, d2 = {"Lt2/e0;", "Lt2/d0;", "Lt2/x;", "Ll6/e;", "density", "Ll6/c;", "constraints", "<init>", "(Ll6/e;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lo4/m;", "Lo4/e;", "alignment", "j", "(Lo4/m;Lo4/e;)Lo4/m;", "g", "(Lo4/m;)Lo4/m;", "b", "Ll6/e;", "c", "J", "d", "()J", "Ll6/i;", "e", "()F", "maxWidth", "i", "maxHeight", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final /* data */ class BoxWithConstraintsScopeImpl implements d0, x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ y f70539a;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final l6.e density;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final long constraints;

    public /* synthetic */ BoxWithConstraintsScopeImpl(l6.e eVar, long j11, DefaultConstructorMarker defaultConstructorMarker) {
        this(eVar, j11);
    }

    @Override // t2.d0
    /* JADX INFO: renamed from: d, reason: from getter */
    public long getConstraints() {
        return this.constraints;
    }

    @Override // t2.d0
    public float e() {
        return l6.c.h(getConstraints()) ? this.density.I1(l6.c.l(getConstraints())) : l6.i.INSTANCE.b();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BoxWithConstraintsScopeImpl)) {
            return false;
        }
        BoxWithConstraintsScopeImpl boxWithConstraintsScopeImpl = (BoxWithConstraintsScopeImpl) other;
        return kotlin.jvm.internal.s.e(this.density, boxWithConstraintsScopeImpl.density) && l6.c.f(this.constraints, boxWithConstraintsScopeImpl.constraints);
    }

    @Override // t2.x
    public o4.m g(o4.m mVar) {
        return this.f70539a.g(mVar);
    }

    public int hashCode() {
        return (this.density.hashCode() * 31) + l6.c.o(this.constraints);
    }

    @Override // t2.d0
    public float i() {
        return l6.c.g(getConstraints()) ? this.density.I1(l6.c.k(getConstraints())) : l6.i.INSTANCE.b();
    }

    @Override // t2.x
    public o4.m j(o4.m mVar, o4.e eVar) {
        return this.f70539a.j(mVar, eVar);
    }

    public String toString() {
        return "BoxWithConstraintsScopeImpl(density=" + this.density + ", constraints=" + ((Object) l6.c.q(this.constraints)) + ')';
    }

    private BoxWithConstraintsScopeImpl(l6.e eVar, long j11) {
        this.f70539a = y.f70889a;
        this.density = eVar;
        this.constraints = j11;
    }
}
