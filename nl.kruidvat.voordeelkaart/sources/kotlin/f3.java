package kotlin;

import androidx.compose.ui.platform.x2;
import c6.t;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import l30.j0;
import t4.g;
import t4.o;
import z30.l;

/* JADX INFO: compiled from: KeyboardActionRunner.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\nR\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\fR\"\u0010\u0014\u001a\u00020\r8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\"\u0010\u001a\u001a\u00020\u00158\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0010\u0010\u0016\u001a\u0004\b\u000e\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lc3/f3;", "Lc3/g3;", "Landroidx/compose/ui/platform/x2;", "keyboardController", "<init>", "(Landroidx/compose/ui/platform/x2;)V", "Lc6/t;", "imeAction", "", "a", "(I)Z", "d", "Landroidx/compose/ui/platform/x2;", "Lc3/h3;", "b", "Lc3/h3;", "c", "()Lc3/h3;", "f", "(Lc3/h3;)V", "keyboardActions", "Lt4/o;", "Lt4/o;", "()Lt4/o;", "e", "(Lt4/o;)V", "focusManager", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class f3 implements g3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final x2 keyboardController;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public h3 keyboardActions;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public o focusManager;

    public f3(x2 x2Var) {
        this.keyboardController = x2Var;
    }

    private final boolean a(int imeAction) {
        x2 x2Var;
        t.Companion companion = t.INSTANCE;
        if (t.m(imeAction, companion.d())) {
            b().j(g.INSTANCE.e());
            return true;
        }
        if (t.m(imeAction, companion.f())) {
            b().j(g.INSTANCE.f());
            return true;
        }
        if (!t.m(imeAction, companion.b()) || (x2Var = this.keyboardController) == null) {
            return false;
        }
        x2Var.hide();
        return true;
    }

    public final o b() {
        o oVar = this.focusManager;
        if (oVar != null) {
            return oVar;
        }
        s.y("focusManager");
        return null;
    }

    public final h3 c() {
        h3 h3Var = this.keyboardActions;
        if (h3Var != null) {
            return h3Var;
        }
        s.y("keyboardActions");
        return null;
    }

    public final boolean d(int imeAction) {
        l<g3, j0> lVarG;
        t.Companion companion = t.INSTANCE;
        if (t.m(imeAction, companion.b())) {
            lVarG = c().b();
        } else if (t.m(imeAction, companion.c())) {
            lVarG = c().c();
        } else if (t.m(imeAction, companion.d())) {
            lVarG = c().d();
        } else if (t.m(imeAction, companion.f())) {
            lVarG = c().e();
        } else if (t.m(imeAction, companion.g())) {
            lVarG = c().f();
        } else if (t.m(imeAction, companion.h())) {
            lVarG = c().g();
        } else {
            if (!t.m(imeAction, companion.a()) && !t.m(imeAction, companion.e())) {
                throw new IllegalStateException("invalid ImeAction");
            }
            lVarG = null;
        }
        if (lVarG == null) {
            return a(imeAction);
        }
        lVarG.invoke(this);
        return true;
    }

    public final void e(o oVar) {
        this.focusManager = oVar;
    }

    public final void f(h3 h3Var) {
        this.keyboardActions = h3Var;
    }
}
