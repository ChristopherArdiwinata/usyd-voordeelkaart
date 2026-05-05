package x5;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: TextLinkStyles.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0010\u0010\u0013R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0011\u001a\u0004\b\u0014\u0010\u0013R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0015\u0010\u0013¨\u0006\u0016"}, d2 = {"Lx5/t3;", "", "Lx5/g3;", "style", "focusedStyle", "hoveredStyle", "pressedStyle", "<init>", "(Lx5/g3;Lx5/g3;Lx5/g3;Lx5/g3;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "Lx5/g3;", "d", "()Lx5/g3;", "b", "c", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class t3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final SpanStyle style;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final SpanStyle focusedStyle;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final SpanStyle hoveredStyle;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final SpanStyle pressedStyle;

    public t3() {
        this(null, null, null, null, 15, null);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final SpanStyle getFocusedStyle() {
        return this.focusedStyle;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final SpanStyle getHoveredStyle() {
        return this.hoveredStyle;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final SpanStyle getPressedStyle() {
        return this.pressedStyle;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final SpanStyle getStyle() {
        return this.style;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || !(other instanceof t3)) {
            return false;
        }
        t3 t3Var = (t3) other;
        return kotlin.jvm.internal.s.e(this.style, t3Var.style) && kotlin.jvm.internal.s.e(this.focusedStyle, t3Var.focusedStyle) && kotlin.jvm.internal.s.e(this.hoveredStyle, t3Var.hoveredStyle) && kotlin.jvm.internal.s.e(this.pressedStyle, t3Var.pressedStyle);
    }

    public int hashCode() {
        SpanStyle g3Var = this.style;
        int iHashCode = (g3Var != null ? g3Var.hashCode() : 0) * 31;
        SpanStyle g3Var2 = this.focusedStyle;
        int iHashCode2 = (iHashCode + (g3Var2 != null ? g3Var2.hashCode() : 0)) * 31;
        SpanStyle g3Var3 = this.hoveredStyle;
        int iHashCode3 = (iHashCode2 + (g3Var3 != null ? g3Var3.hashCode() : 0)) * 31;
        SpanStyle g3Var4 = this.pressedStyle;
        return iHashCode3 + (g3Var4 != null ? g3Var4.hashCode() : 0);
    }

    public t3(SpanStyle g3Var, SpanStyle g3Var2, SpanStyle g3Var3, SpanStyle g3Var4) {
        this.style = g3Var;
        this.focusedStyle = g3Var2;
        this.hoveredStyle = g3Var3;
        this.pressedStyle = g3Var4;
    }

    public /* synthetic */ t3(SpanStyle g3Var, SpanStyle g3Var2, SpanStyle g3Var3, SpanStyle g3Var4, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : g3Var, (i11 & 2) != 0 ? null : g3Var2, (i11 & 4) != 0 ? null : g3Var3, (i11 & 8) != 0 ? null : g3Var4);
    }
}
