package m5;

import com.adyen.threeds2.R;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.u;
import n5.h1;
import n5.j0;
import n5.q1;
import o4.m;

/* JADX INFO: compiled from: ModifierLocalManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J1\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u0011J!\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u000b2\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\b¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u000b2\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\b¢\u0006\u0004\b\u0015\u0010\u0014J!\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u000b2\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\b¢\u0006\u0004\b\u0016\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001bR\u001e\u0010\u001d\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u001bR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u001bR\u001e\u0010 \u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001bR\u0016\u0010#\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\"¨\u0006$"}, d2 = {"Lm5/f;", "", "Ln5/q1;", "owner", "<init>", "(Ln5/q1;)V", "Lo4/m$c;", "node", "Lm5/c;", "key", "", "Ln5/c;", "set", "Ll30/j0;", "c", "(Lo4/m$c;Lm5/c;Ljava/util/Set;)V", "b", "()V", "e", "f", "(Ln5/c;Lm5/c;)V", "a", "d", "Ln5/q1;", "getOwner", "()Ln5/q1;", "Lb4/c;", "Lb4/c;", "inserted", "insertedLocal", "Ln5/j0;", "removed", "removedLocal", "", "Z", "invalidated", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final q1 owner;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final b4.c<n5.c> inserted = new b4.c<>(new n5.c[16], 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final b4.c<c<?>> insertedLocal = new b4.c<>(new c[16], 0);

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final b4.c<j0> removed = new b4.c<>(new j0[16], 0);

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final b4.c<c<?>> removedLocal = new b4.c<>(new c[16], 0);

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private boolean invalidated;

    /* JADX INFO: compiled from: ModifierLocalManager.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "()V"}, k = 3, mv = {2, 0, 0})
    static final class a extends u implements z30.a<l30.j0> {
        a() {
            super(0);
        }

        public final void a() {
            f.this.e();
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ l30.j0 invoke() {
            a();
            return l30.j0.f45804a;
        }
    }

    public f(q1 q1Var) {
        this.owner = q1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v8 */
    private final void c(m.c node, c<?> key, Set<n5.c> set) {
        int iA = h1.a(32);
        if (!node.getNode().getIsAttached()) {
            k5.a.c("visitSubtreeIf called on an unattached node");
        }
        b4.c cVar = new b4.c(new m.c[16], 0);
        m.c child = node.getNode().getChild();
        if (child == null) {
            n5.k.c(cVar, node.getNode(), false);
        } else {
            cVar.b(child);
        }
        while (cVar.getSize() != 0) {
            m.c cVar2 = (m.c) cVar.r(cVar.getSize() - 1);
            if ((cVar2.getAggregateChildKindSet() & iA) != 0) {
                for (m.c child2 = cVar2; child2 != null && child2.getIsAttached(); child2 = child2.getChild()) {
                    if ((child2.getKindSet() & iA) != 0) {
                        m.c cVarJ = child2;
                        b4.c cVar3 = null;
                        while (cVarJ != 0) {
                            if (cVarJ instanceof h) {
                                h hVar = (h) cVarJ;
                                if (hVar instanceof n5.c) {
                                    n5.c cVar4 = (n5.c) hVar;
                                    if ((cVar4.getElement() instanceof d) && cVar4.b3().contains(key)) {
                                        set.add(hVar);
                                    }
                                }
                                if (hVar.getProvidedValues().a(key)) {
                                    break;
                                }
                            } else if ((cVarJ.getKindSet() & iA) != 0 && (cVarJ instanceof n5.m)) {
                                m.c delegate = ((n5.m) cVarJ).getDelegate();
                                int i11 = 0;
                                cVarJ = cVarJ;
                                while (delegate != null) {
                                    if ((delegate.getKindSet() & iA) != 0) {
                                        i11++;
                                        if (i11 == 1) {
                                            cVarJ = delegate;
                                        } else {
                                            if (cVar3 == null) {
                                                cVar3 = new b4.c(new m.c[16], 0);
                                            }
                                            if (cVarJ != 0) {
                                                cVar3.b(cVarJ);
                                                cVarJ = 0;
                                            }
                                            cVar3.b(delegate);
                                        }
                                    }
                                    delegate = delegate.getChild();
                                    cVarJ = cVarJ;
                                }
                                if (i11 == 1) {
                                }
                            }
                            cVarJ = n5.k.j(cVar3);
                        }
                    }
                }
            }
            n5.k.c(cVar, cVar2, false);
        }
    }

    public final void a(n5.c node, c<?> key) {
        this.inserted.b(node);
        this.insertedLocal.b(key);
        b();
    }

    public final void b() {
        if (this.invalidated) {
            return;
        }
        this.invalidated = true;
        this.owner.t(new a());
    }

    public final void d(n5.c node, c<?> key) {
        this.removed.b(n5.k.q(node));
        this.removedLocal.b(key);
        b();
    }

    public final void e() {
        this.invalidated = false;
        HashSet hashSet = new HashSet();
        b4.c<j0> cVar = this.removed;
        j0[] j0VarArr = cVar.content;
        int size = cVar.getSize();
        for (int i11 = 0; i11 < size; i11++) {
            j0 j0Var = j0VarArr[i11];
            c<?> cVar2 = this.removedLocal.content[i11];
            if (j0Var.getNodes().getHead().getIsAttached()) {
                c(j0Var.getNodes().getHead(), cVar2, hashSet);
            }
        }
        this.removed.h();
        this.removedLocal.h();
        b4.c<n5.c> cVar3 = this.inserted;
        n5.c[] cVarArr = cVar3.content;
        int size2 = cVar3.getSize();
        for (int i12 = 0; i12 < size2; i12++) {
            n5.c cVar4 = cVarArr[i12];
            c<?> cVar5 = this.insertedLocal.content[i12];
            if (cVar4.getIsAttached()) {
                c(cVar4, cVar5, hashSet);
            }
        }
        this.inserted.h();
        this.insertedLocal.h();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((n5.c) it.next()).h3();
        }
    }

    public final void f(n5.c node, c<?> key) {
        this.inserted.b(node);
        this.insertedLocal.b(key);
        b();
    }
}
