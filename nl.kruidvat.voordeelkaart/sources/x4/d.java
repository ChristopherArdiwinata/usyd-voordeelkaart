package x4;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import l6.u;
import v4.l1;

/* JADX INFO: compiled from: DrawContext.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u00020\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0003\u0010\u0004\"\u0004\b\u0005\u0010\u0006R$\u0010\u000e\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u0014\u0010\u0012\u001a\u00020\u000f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R$\u0010\u0018\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\u00138V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R$\u0010\u001e\u001a\u00020\u00192\u0006\u0010\t\u001a\u00020\u00198V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR(\u0010$\u001a\u0004\u0018\u00010\u001f2\b\u0010\t\u001a\u0004\u0018\u00010\u001f8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006%À\u0006\u0001"}, d2 = {"Lx4/d;", "", "Lu4/k;", "a", "()J", "g", "(J)V", "size", "Lv4/l1;", "_", "e", "()Lv4/l1;", "i", "(Lv4/l1;)V", "canvas", "Lx4/h;", "d", "()Lx4/h;", "transform", "Ll6/u;", "getLayoutDirection", "()Ll6/u;", "c", "(Ll6/u;)V", "layoutDirection", "Ll6/e;", "getDensity", "()Ll6/e;", "b", "(Ll6/e;)V", "density", "Ly4/c;", "h", "()Ly4/c;", "f", "(Ly4/c;)V", "graphicsLayer", "ui-graphics"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface d {
    long a();

    /* JADX INFO: renamed from: d */
    h getTransform();

    default l1 e() {
        return i.f85797a;
    }

    void g(long j11);

    default l6.e getDensity() {
        return e.a();
    }

    default u getLayoutDirection() {
        return u.Ltr;
    }

    /* JADX INFO: renamed from: h */
    default y4.c getGraphicsLayer() {
        return null;
    }

    default void b(l6.e eVar) {
    }

    default void c(u uVar) {
    }

    default void f(y4.c cVar) {
    }

    default void i(l1 l1Var) {
    }
}
