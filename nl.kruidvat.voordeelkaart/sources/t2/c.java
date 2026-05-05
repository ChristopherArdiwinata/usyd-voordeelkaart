package t2;

import com.adyen.threeds2.R;
import kotlin.AbstractC2370a;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: AlignmentLine.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0010\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B3\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0096\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b#\u0010 \u001a\u0004\b$\u0010\"R#\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b8\u0006¢\u0006\f\n\u0004\b\u0011\u0010%\u001a\u0004\b&\u0010'¨\u0006("}, d2 = {"Lt2/c;", "Ln5/z0;", "Lt2/d;", "Ll5/a;", "alignmentLine", "Ll6/i;", "before", "after", "Lkotlin/Function1;", "Landroidx/compose/ui/platform/a2;", "Ll30/j0;", "inspectorInfo", "<init>", "(Ll5/a;FFLz30/l;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "c", "()Lt2/d;", "node", "g", "(Lt2/d;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "d", "Ll5/a;", "getAlignmentLine", "()Ll5/a;", "e", "F", "getBefore-D9Ej5fM", "()F", "f", "getAfter-D9Ej5fM", "Lz30/l;", "getInspectorInfo", "()Lz30/l;", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class c extends n5.z0<d> {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final AbstractC2370a alignmentLine;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final float before;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final float after;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final z30.l<androidx.compose.ui.platform.a2, l30.j0> inspectorInfo;

    public /* synthetic */ c(AbstractC2370a abstractC2370a, float f11, float f12, z30.l lVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(abstractC2370a, f11, f12, lVar);
    }

    @Override // n5.z0
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public d a() {
        return new d(this.alignmentLine, this.before, this.after, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        c cVar = other instanceof c ? (c) other : null;
        return cVar != null && kotlin.jvm.internal.s.e(this.alignmentLine, cVar.alignmentLine) && l6.i.l(this.before, cVar.before) && l6.i.l(this.after, cVar.after);
    }

    @Override // n5.z0
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public void b(d node) {
        node.a3(this.alignmentLine);
        node.b3(this.before);
        node.Z2(this.after);
    }

    public int hashCode() {
        return (((this.alignmentLine.hashCode() * 31) + l6.i.m(this.before)) * 31) + l6.i.m(this.after);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private c(AbstractC2370a abstractC2370a, float f11, float f12, z30.l<? super androidx.compose.ui.platform.a2, l30.j0> lVar) {
        this.alignmentLine = abstractC2370a;
        this.before = f11;
        this.after = f12;
        this.inspectorInfo = lVar;
        boolean z11 = true;
        boolean z12 = f11 >= 0.0f || Float.isNaN(f11);
        if (f12 < 0.0f && !Float.isNaN(f12)) {
            z11 = false;
        }
        if (!z12 || !z11) {
            u2.a.a("Padding from alignment line must be a non-negative number");
        }
    }
}
