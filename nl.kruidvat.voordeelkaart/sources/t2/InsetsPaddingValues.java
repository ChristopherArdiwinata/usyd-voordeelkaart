package t2;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: renamed from: t2.a2, reason: from toString */
/* JADX INFO: compiled from: WindowInsets.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0003\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\fJ\u000f\u0010\u0010\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0096\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001f¨\u0006 "}, d2 = {"Lt2/a2;", "Lt2/h3;", "Lt2/o4;", "insets", "Ll6/e;", "density", "<init>", "(Lt2/o4;Ll6/e;)V", "Ll6/u;", "layoutDirection", "Ll6/i;", "b", "(Ll6/u;)F", "d", "()F", "c", "a", "", "toString", "()Ljava/lang/String;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Lt2/o4;", "getInsets", "()Lt2/o4;", "Ll6/e;", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class InsetsPaddingValues implements h3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final o4 insets;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final l6.e density;

    public InsetsPaddingValues(o4 o4Var, l6.e eVar) {
        this.insets = o4Var;
        this.density = eVar;
    }

    @Override // t2.h3
    /* JADX INFO: renamed from: a */
    public float getBottom() {
        l6.e eVar = this.density;
        return eVar.I1(this.insets.b(eVar));
    }

    @Override // t2.h3
    public float b(l6.u layoutDirection) {
        l6.e eVar = this.density;
        return eVar.I1(this.insets.a(eVar, layoutDirection));
    }

    @Override // t2.h3
    public float c(l6.u layoutDirection) {
        l6.e eVar = this.density;
        return eVar.I1(this.insets.c(eVar, layoutDirection));
    }

    @Override // t2.h3
    /* JADX INFO: renamed from: d */
    public float getTop() {
        l6.e eVar = this.density;
        return eVar.I1(this.insets.d(eVar));
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InsetsPaddingValues)) {
            return false;
        }
        InsetsPaddingValues insetsPaddingValues = (InsetsPaddingValues) other;
        return kotlin.jvm.internal.s.e(this.insets, insetsPaddingValues.insets) && kotlin.jvm.internal.s.e(this.density, insetsPaddingValues.density);
    }

    public int hashCode() {
        return (this.insets.hashCode() * 31) + this.density.hashCode();
    }

    public String toString() {
        return "InsetsPaddingValues(insets=" + this.insets + ", density=" + this.density + ')';
    }
}
