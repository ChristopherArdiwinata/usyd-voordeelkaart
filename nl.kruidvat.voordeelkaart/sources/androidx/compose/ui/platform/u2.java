package androidx.compose.ui.platform;

import com.adyen.threeds2.R;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: SemanticsUtils.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u000e\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0012\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\f\u0010\u0010\u001a\u0004\b\n\u0010\u0011¨\u0006\u0013"}, d2 = {"Landroidx/compose/ui/platform/u2;", "", "Lu5/x;", "semanticsNode", "Lf2/q;", "Lu5/z;", "currentSemanticsNodes", "<init>", "(Lu5/x;Lf2/q;)V", "Lu5/q;", "a", "Lu5/q;", "b", "()Lu5/q;", "unmergedConfig", "Lf2/k0;", "Lf2/k0;", "()Lf2/k0;", "children", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class u2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final u5.q unmergedConfig;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final f2.k0 children;

    public u2(u5.x xVar, f2.q<u5.z> qVar) {
        this.unmergedConfig = xVar.getUnmergedConfig();
        this.children = new f2.k0(xVar.v().size());
        List<u5.x> listV = xVar.v();
        int size = listV.size();
        for (int i11 = 0; i11 < size; i11++) {
            u5.x xVar2 = listV.get(i11);
            if (qVar.a(xVar2.getId())) {
                this.children.g(xVar2.getId());
            }
        }
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final f2.k0 getChildren() {
        return this.children;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final u5.q getUnmergedConfig() {
        return this.unmergedConfig;
    }
}
