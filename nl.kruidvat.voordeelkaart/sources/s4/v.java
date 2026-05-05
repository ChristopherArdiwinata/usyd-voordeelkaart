package s4;

import com.adyen.threeds2.R;
import f2.b1;
import f2.q0;
import kotlin.Metadata;
import v4.a3;

/* JADX INFO: compiled from: DrawModifier.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\u0003R\u001e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\rR.\u0010\u0015\u001a\u0004\u0018\u00010\u00012\b\u0010\u000f\u001a\u0004\u0018\u00010\u00018\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Ls4/v;", "Lv4/a3;", "<init>", "()V", "Ly4/c;", "a", "()Ly4/c;", "layer", "Ll30/j0;", "b", "(Ly4/c;)V", "d", "Lf2/q0;", "Lf2/q0;", "allocatedGraphicsLayers", "value", "Lv4/a3;", "c", "()Lv4/a3;", "e", "(Lv4/a3;)V", "graphicsContext", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class v implements a3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private q0<y4.c> allocatedGraphicsLayers;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private a3 graphicsContext;

    @Override // v4.a3
    public y4.c a() {
        a3 a3Var = this.graphicsContext;
        if (!(a3Var != null)) {
            k5.a.c("GraphicsContext not provided");
        }
        y4.c cVarA = a3Var.a();
        q0<y4.c> q0Var = this.allocatedGraphicsLayers;
        if (q0Var == null) {
            this.allocatedGraphicsLayers = b1.g(cVarA);
            return cVarA;
        }
        q0Var.n(cVarA);
        return cVarA;
    }

    @Override // v4.a3
    public void b(y4.c layer) {
        a3 a3Var = this.graphicsContext;
        if (a3Var != null) {
            a3Var.b(layer);
        }
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final a3 getGraphicsContext() {
        return this.graphicsContext;
    }

    public final void d() {
        q0<y4.c> q0Var = this.allocatedGraphicsLayers;
        if (q0Var != null) {
            Object[] objArr = q0Var.content;
            int i11 = q0Var._size;
            for (int i12 = 0; i12 < i11; i12++) {
                b((y4.c) objArr[i12]);
            }
            q0Var.u();
        }
    }

    public final void e(a3 a3Var) {
        d();
        this.graphicsContext = a3Var;
    }
}
