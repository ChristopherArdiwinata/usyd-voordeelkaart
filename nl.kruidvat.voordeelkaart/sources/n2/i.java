package n2;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import v4.e4;

/* JADX INFO: compiled from: Background.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BA\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0096\u0002¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010$R \u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006'"}, d2 = {"Ln2/i;", "Ln5/z0;", "Ln2/l;", "Lv4/r1;", "color", "Lv4/j1;", "brush", "", "alpha", "Lv4/e4;", "shape", "Lkotlin/Function1;", "Landroidx/compose/ui/platform/a2;", "Ll30/j0;", "inspectorInfo", "<init>", "(JLv4/j1;FLv4/e4;Lz30/l;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "c", "()Ln2/l;", "node", "g", "(Ln2/l;)V", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "J", "e", "Lv4/j1;", "f", "F", "Lv4/e4;", "h", "Lz30/l;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class i extends n5.z0<l> {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final long color;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final v4.j1 brush;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final float alpha;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final e4 shape;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final z30.l<androidx.compose.ui.platform.a2, l30.j0> inspectorInfo;

    public /* synthetic */ i(long j11, v4.j1 j1Var, float f11, e4 e4Var, z30.l lVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(j11, j1Var, f11, e4Var, lVar);
    }

    @Override // n5.z0
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public l a() {
        return new l(this.color, this.brush, this.alpha, this.shape, null);
    }

    public boolean equals(Object other) {
        i iVar = other instanceof i ? (i) other : null;
        return iVar != null && v4.r1.p(this.color, iVar.color) && kotlin.jvm.internal.s.e(this.brush, iVar.brush) && this.alpha == iVar.alpha && kotlin.jvm.internal.s.e(this.shape, iVar.shape);
    }

    @Override // n5.z0
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public void b(l node) {
        node.g3(this.color);
        node.f3(this.brush);
        node.g(this.alpha);
        if (!kotlin.jvm.internal.s.e(node.getShape(), this.shape)) {
            node.r2(this.shape);
            n5.b2.b(node);
        }
        n5.u.a(node);
    }

    public int hashCode() {
        int iV = v4.r1.v(this.color) * 31;
        v4.j1 j1Var = this.brush;
        return ((((iV + (j1Var != null ? j1Var.hashCode() : 0)) * 31) + Float.hashCode(this.alpha)) * 31) + this.shape.hashCode();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private i(long j11, v4.j1 j1Var, float f11, e4 e4Var, z30.l<? super androidx.compose.ui.platform.a2, l30.j0> lVar) {
        this.color = j11;
        this.brush = j1Var;
        this.alpha = f11;
        this.shape = e4Var;
        this.inspectorInfo = lVar;
    }

    public /* synthetic */ i(long j11, v4.j1 j1Var, float f11, e4 e4Var, z30.l lVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? v4.r1.INSTANCE.h() : j11, (i11 & 2) != 0 ? null : j1Var, f11, e4Var, lVar, null);
    }
}
