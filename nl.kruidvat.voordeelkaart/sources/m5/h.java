package m5;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import n5.d1;
import n5.h1;
import n5.j0;
import o4.m;

/* JADX INFO: compiled from: ModifierLocalModifierNode.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u00012\u00020\u0002J+\u0010\b\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\u0006\u0010\u0006\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\r\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR$\u0010\u0010\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0003*\b\u0012\u0004\u0012\u00028\u00000\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0011À\u0006\u0001"}, d2 = {"Lm5/h;", "Lm5/k;", "Ln5/j;", "T", "Lm5/c;", "key", "value", "Ll30/j0;", "x1", "(Lm5/c;Ljava/lang/Object;)V", "Lm5/g;", "A0", "()Lm5/g;", "providedValues", "B1", "(Lm5/c;)Ljava/lang/Object;", "current", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface h extends k, n5.j {
    /* JADX INFO: renamed from: A0 */
    default g getProvidedValues() {
        return b.f49320a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10, types: [o4.m$c] */
    /* JADX WARN: Type inference failed for: r3v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7, types: [o4.m$c] */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [b4.c] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [b4.c] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v6 */
    default <T> T B1(c<T> cVar) {
        d1 nodes;
        if (!getNode().getIsAttached()) {
            k5.a.a("ModifierLocal accessed from an unattached node");
        }
        int iA = h1.a(32);
        if (!getNode().getIsAttached()) {
            k5.a.c("visitAncestors called on an unattached node");
        }
        m.c parent = getNode().getParent();
        j0 j0VarQ = n5.k.q(this);
        while (j0VarQ != null) {
            if ((j0VarQ.getNodes().getHead().getAggregateChildKindSet() & iA) != 0) {
                while (parent != null) {
                    if ((parent.getKindSet() & iA) != 0) {
                        ?? J = parent;
                        ?? cVar2 = 0;
                        while (J != 0) {
                            if (J instanceof h) {
                                h hVar = (h) J;
                                if (hVar.getProvidedValues().a(cVar)) {
                                    return (T) hVar.getProvidedValues().b(cVar);
                                }
                            } else if ((J.getKindSet() & iA) != 0 && (J instanceof n5.m)) {
                                m.c delegate = ((n5.m) J).getDelegate();
                                int i11 = 0;
                                J = J;
                                cVar2 = cVar2;
                                while (delegate != null) {
                                    if ((delegate.getKindSet() & iA) != 0) {
                                        i11++;
                                        cVar2 = cVar2;
                                        if (i11 == 1) {
                                            J = delegate;
                                        } else {
                                            if (cVar2 == 0) {
                                                cVar2 = new b4.c(new m.c[16], 0);
                                            }
                                            if (J != 0) {
                                                cVar2.b(J);
                                                J = 0;
                                            }
                                            cVar2.b(delegate);
                                        }
                                    }
                                    delegate = delegate.getChild();
                                    J = J;
                                    cVar2 = cVar2;
                                }
                                if (i11 == 1) {
                                }
                            }
                            J = n5.k.j(cVar2);
                        }
                    }
                    parent = parent.getParent();
                }
            }
            j0VarQ = j0VarQ.C0();
            parent = (j0VarQ == null || (nodes = j0VarQ.getNodes()) == null) ? null : nodes.getTail();
        }
        return cVar.a().invoke();
    }

    default <T> void x1(c<T> key, T value) {
        if (!(getProvidedValues() != b.f49320a)) {
            k5.a.a("In order to provide locals you must override providedValues: ModifierLocalMap");
        }
        if (!getProvidedValues().a(key)) {
            k5.a.a("Any provided key must be initially provided in the overridden providedValues: ModifierLocalMap property. Key " + key + " was not found.");
        }
        getProvidedValues().c(key, value);
    }
}
