package n5;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: OnPositionedDispatcher.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\b\u0001\u0018\u0000 \n2\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\bJ\u0015\u0010\u000e\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\bJ\u0015\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\bJ\r\u0010\u0011\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u0003R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0013R \u0010\u0017\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0016¨\u0006\u0018"}, d2 = {"Ln5/n1;", "", "<init>", "()V", "Ln5/j0;", "layoutNode", "Ll30/j0;", "b", "(Ln5/j0;)V", "", "c", "()Z", "node", "d", "f", "rootNode", "e", "a", "Lb4/c;", "Lb4/c;", "layoutNodes", "", "[Ln5/j0;", "cachedNodes", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class n1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f51294d = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final b4.c<j0> layoutNodes = new b4.c<>(new j0[16], 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private j0[] cachedNodes;

    private final void b(j0 layoutNode) {
        if (layoutNode.getGloballyPositionedObservers() > 0) {
            layoutNode.I();
            layoutNode.Z1(false);
            b4.c<j0> cVarK0 = layoutNode.K0();
            j0[] j0VarArr = cVarK0.content;
            int size = cVarK0.getSize();
            for (int i11 = 0; i11 < size; i11++) {
                b(j0VarArr[i11]);
            }
        }
    }

    public final void a() {
        this.layoutNodes.z(Companion.C0776a.f51297a);
        int size = this.layoutNodes.getSize();
        j0[] j0VarArr = this.cachedNodes;
        if (j0VarArr == null || j0VarArr.length < size) {
            j0VarArr = new j0[Math.max(16, this.layoutNodes.getSize())];
        }
        this.cachedNodes = null;
        for (int i11 = 0; i11 < size; i11++) {
            j0VarArr[i11] = this.layoutNodes.content[i11];
        }
        this.layoutNodes.h();
        while (true) {
            size--;
            if (-1 >= size) {
                this.cachedNodes = j0VarArr;
                return;
            }
            j0 j0Var = j0VarArr[size];
            kotlin.jvm.internal.s.f(j0Var);
            if (j0Var.getNeedsOnGloballyPositionedDispatch()) {
                b(j0Var);
            }
            j0VarArr[size] = null;
        }
    }

    public final boolean c() {
        return this.layoutNodes.getSize() != 0;
    }

    public final void d(j0 node) {
        if (node.getGloballyPositionedObservers() > 0) {
            this.layoutNodes.b(node);
            node.Z1(true);
        }
    }

    public final void e(j0 rootNode) {
        if (rootNode.getGloballyPositionedObservers() > 0) {
            this.layoutNodes.h();
            this.layoutNodes.b(rootNode);
            rootNode.Z1(true);
        }
    }

    public final void f(j0 node) {
        this.layoutNodes.p(node);
    }
}
