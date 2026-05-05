package m8;

import android.content.res.Resources;
import com.adyen.threeds2.R;
import d8.t;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: renamed from: m8.n, reason: from toString */
/* JADX INFO: compiled from: Padding.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\f\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0000H\u0086\u0002¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u001d\u001a\u0004\b \u0010\u001fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u001d\u001a\u0004\b\"\u0010\u001fR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b#\u0010\u001d\u001a\u0004\b$\u0010\u001fR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010\u001d\u001a\u0004\b&\u0010\u001fR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b'\u0010\u001d\u001a\u0004\b(\u0010\u001f¨\u0006)"}, d2 = {"Lm8/n;", "Ld8/t$b;", "Lm8/k;", "left", "start", "top", "right", "end", "bottom", "<init>", "(Lm8/k;Lm8/k;Lm8/k;Lm8/k;Lm8/k;Lm8/k;)V", "other", "b", "(Lm8/n;)Lm8/n;", "Landroid/content/res/Resources;", "resources", "Lm8/l;", "c", "(Landroid/content/res/Resources;)Lm8/l;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "", "equals", "(Ljava/lang/Object;)Z", "Lm8/k;", "getLeft", "()Lm8/k;", "getStart", "d", "getTop", "e", "getRight", "f", "getEnd", "g", "getBottom", "glance_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class PaddingModifier implements t.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final PaddingDimension left;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final PaddingDimension start;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final PaddingDimension top;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final PaddingDimension right;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private final PaddingDimension end;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    private final PaddingDimension bottom;

    public PaddingModifier() {
        this(null, null, null, null, null, null, 63, null);
    }

    public final PaddingModifier b(PaddingModifier other) {
        return new PaddingModifier(this.left.c(other.left), this.start.c(other.start), this.top.c(other.top), this.right.c(other.right), this.end.c(other.end), this.bottom.c(other.bottom));
    }

    public final PaddingInDp c(Resources resources) {
        return new PaddingInDp(l6.i.j(this.left.getDp() + m.d(this.left.b(), resources)), l6.i.j(this.start.getDp() + m.d(this.start.b(), resources)), l6.i.j(this.top.getDp() + m.d(this.top.b(), resources)), l6.i.j(this.right.getDp() + m.d(this.right.b(), resources)), l6.i.j(this.end.getDp() + m.d(this.end.b(), resources)), l6.i.j(this.bottom.getDp() + m.d(this.bottom.b(), resources)), null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaddingModifier)) {
            return false;
        }
        PaddingModifier paddingModifier = (PaddingModifier) other;
        return s.e(this.left, paddingModifier.left) && s.e(this.start, paddingModifier.start) && s.e(this.top, paddingModifier.top) && s.e(this.right, paddingModifier.right) && s.e(this.end, paddingModifier.end) && s.e(this.bottom, paddingModifier.bottom);
    }

    public int hashCode() {
        return (((((((((this.left.hashCode() * 31) + this.start.hashCode()) * 31) + this.top.hashCode()) * 31) + this.right.hashCode()) * 31) + this.end.hashCode()) * 31) + this.bottom.hashCode();
    }

    public String toString() {
        return "PaddingModifier(left=" + this.left + ", start=" + this.start + ", top=" + this.top + ", right=" + this.right + ", end=" + this.end + ", bottom=" + this.bottom + ')';
    }

    public PaddingModifier(PaddingDimension paddingDimension, PaddingDimension paddingDimension2, PaddingDimension paddingDimension3, PaddingDimension paddingDimension4, PaddingDimension paddingDimension5, PaddingDimension paddingDimension6) {
        this.left = paddingDimension;
        this.start = paddingDimension2;
        this.top = paddingDimension3;
        this.right = paddingDimension4;
        this.end = paddingDimension5;
        this.bottom = paddingDimension6;
    }

    public /* synthetic */ PaddingModifier(PaddingDimension paddingDimension, PaddingDimension paddingDimension2, PaddingDimension paddingDimension3, PaddingDimension paddingDimension4, PaddingDimension paddingDimension5, PaddingDimension paddingDimension6, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? new PaddingDimension(0.0f, null, 3, null) : paddingDimension, (i11 & 2) != 0 ? new PaddingDimension(0.0f, null, 3, null) : paddingDimension2, (i11 & 4) != 0 ? new PaddingDimension(0.0f, null, 3, null) : paddingDimension3, (i11 & 8) != 0 ? new PaddingDimension(0.0f, null, 3, null) : paddingDimension4, (i11 & 16) != 0 ? new PaddingDimension(0.0f, null, 3, null) : paddingDimension5, (i11 & 32) != 0 ? new PaddingDimension(0.0f, null, 3, null) : paddingDimension6);
    }
}
