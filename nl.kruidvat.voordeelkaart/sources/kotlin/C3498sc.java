package kotlin;

import com.adyen.threeds2.R;
import kotlin.InterfaceC3848i2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import l6.e;
import l6.u;
import v4.e4;
import v4.k3;
import v4.m3;
import v4.q3;
import v4.u3;
import v4.x0;

/* JADX INFO: renamed from: v3.sc, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Tooltip.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\b\u0002\u0018\u00002\u00020\u0001B%\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0001\u0012\u0006\u0010\u0006\u001a\u00020\u0001¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0006\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0014R\u0017\u0010\u001b\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u001e\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u001d\u0010\u001aR\u0017\u0010!\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0018\u001a\u0004\b \u0010\u001a¨\u0006\""}, d2 = {"Lv3/sc;", "Lv4/e4;", "Lz3/i2;", "Lv4/k3;", "transformationMatrix", "tooltipShape", "caretShape", "<init>", "(Lz3/i2;Lv4/e4;Lv4/e4;)V", "Lu4/k;", "size", "Ll6/u;", "layoutDirection", "Ll6/e;", "density", "Lv4/m3;", "a", "(JLl6/u;Ll6/e;)Lv4/m3;", "Lz3/i2;", "b", "Lv4/e4;", "c", "Lv4/q3;", "d", "Lv4/q3;", "getTooltipPath", "()Lv4/q3;", "tooltipPath", "e", "getCombinedPath", "combinedPath", "f", "getCaretPath", "caretPath", "material3"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class C3498sc implements e4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2<k3> transformationMatrix;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final e4 tooltipShape;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final e4 caretShape;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final q3 tooltipPath = x0.a();

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final q3 combinedPath = x0.a();

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final q3 caretPath = x0.a();

    public C3498sc(InterfaceC3848i2<k3> interfaceC3848i2, e4 e4Var, e4 e4Var2) {
        this.transformationMatrix = interfaceC3848i2;
        this.tooltipShape = e4Var;
        this.caretShape = e4Var2;
    }

    @Override // v4.e4
    public m3 a(long size, u layoutDirection, e density) {
        this.tooltipPath.reset();
        this.combinedPath.reset();
        this.caretPath.reset();
        m3 m3VarA = this.tooltipShape.a(size, layoutDirection, density);
        m3 m3VarA2 = this.caretShape.a(size, layoutDirection, density);
        if (m3VarA instanceof m3.a) {
            q3.w(this.tooltipPath, ((m3.a) m3VarA).getPath(), 0L, 2, null);
        } else if (m3VarA instanceof m3.c) {
            q3.q(this.tooltipPath, ((m3.c) m3VarA).getRoundRect(), null, 2, null);
        } else {
            if (!(m3VarA instanceof m3.b)) {
                throw new NoWhenBranchMatchedException();
            }
            q3.x(this.tooltipPath, ((m3.b) m3VarA).b(), null, 2, null);
        }
        if (m3VarA2 instanceof m3.a) {
            q3.w(this.caretPath, ((m3.a) m3VarA2).getPath(), 0L, 2, null);
        } else if (m3VarA2 instanceof m3.c) {
            q3.q(this.caretPath, ((m3.c) m3VarA2).getRoundRect(), null, 2, null);
        } else {
            if (!(m3VarA2 instanceof m3.b)) {
                throw new NoWhenBranchMatchedException();
            }
            q3.x(this.caretPath, ((m3.b) m3VarA2).b(), null, 2, null);
        }
        this.caretPath.b(this.transformationMatrix.getValue().getValues());
        this.combinedPath.s(this.tooltipPath, this.caretPath, u3.INSTANCE.d());
        return new m3.a(this.combinedPath);
    }
}
