package n2;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import v4.q3;

/* JADX INFO: renamed from: n2.m, reason: from toString */
/* JADX INFO: compiled from: Border.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0082\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\b¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0018\u0010\t\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Ln2/m;", "", "Lv4/f3;", "imageBitmap", "Lv4/l1;", "canvas", "Lx4/a;", "canvasDrawScope", "Lv4/q3;", "borderPath", "<init>", "(Lv4/f3;Lv4/l1;Lx4/a;Lv4/q3;)V", "g", "()Lv4/q3;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lv4/f3;", "b", "Lv4/l1;", "c", "Lx4/a;", "d", "Lv4/q3;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final /* data */ class BorderCache {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private v4.f3 imageBitmap;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private v4.l1 canvas;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private x4.a canvasDrawScope;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private q3 borderPath;

    public BorderCache(v4.f3 f3Var, v4.l1 l1Var, x4.a aVar, q3 q3Var) {
        this.imageBitmap = f3Var;
        this.canvas = l1Var;
        this.canvasDrawScope = aVar;
        this.borderPath = q3Var;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BorderCache)) {
            return false;
        }
        BorderCache borderCache = (BorderCache) other;
        return kotlin.jvm.internal.s.e(this.imageBitmap, borderCache.imageBitmap) && kotlin.jvm.internal.s.e(this.canvas, borderCache.canvas) && kotlin.jvm.internal.s.e(this.canvasDrawScope, borderCache.canvasDrawScope) && kotlin.jvm.internal.s.e(this.borderPath, borderCache.borderPath);
    }

    public final q3 g() {
        q3 q3Var = this.borderPath;
        if (q3Var != null) {
            return q3Var;
        }
        q3 q3VarA = v4.x0.a();
        this.borderPath = q3VarA;
        return q3VarA;
    }

    public int hashCode() {
        v4.f3 f3Var = this.imageBitmap;
        int iHashCode = (f3Var == null ? 0 : f3Var.hashCode()) * 31;
        v4.l1 l1Var = this.canvas;
        int iHashCode2 = (iHashCode + (l1Var == null ? 0 : l1Var.hashCode())) * 31;
        x4.a aVar = this.canvasDrawScope;
        int iHashCode3 = (iHashCode2 + (aVar == null ? 0 : aVar.hashCode())) * 31;
        q3 q3Var = this.borderPath;
        return iHashCode3 + (q3Var != null ? q3Var.hashCode() : 0);
    }

    public String toString() {
        return "BorderCache(imageBitmap=" + this.imageBitmap + ", canvas=" + this.canvas + ", canvasDrawScope=" + this.canvasDrawScope + ", borderPath=" + this.borderPath + ')';
    }

    public /* synthetic */ BorderCache(v4.f3 f3Var, v4.l1 l1Var, x4.a aVar, q3 q3Var, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : f3Var, (i11 & 2) != 0 ? null : l1Var, (i11 & 4) != 0 ? null : aVar, (i11 & 8) != 0 ? null : q3Var);
    }
}
