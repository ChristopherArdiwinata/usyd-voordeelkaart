package c70;

import com.adyen.threeds2.R;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.u0;

/* JADX INFO: compiled from: PersistentHashMapBuilderContentIterators.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010)\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\u0004\b\u0002\u0010\u00032\b\u0012\u0004\u0012\u00028\u00020\u00042\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0005B;\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0006\u0012\u001e\u0010\n\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJK\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u000e\u001a\u00020\r2\u000e\u0010\u0010\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u000f2\u0006\u0010\u0011\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00020\r2\b\b\u0002\u0010\u0013\u001a\u00020\r2\b\b\u0002\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001b\u0010\u001aJ\u0010\u0010\u001c\u001a\u00028\u0002H\u0096\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001e\u0010\u001aJ\u001d\u0010 \u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00028\u00002\u0006\u0010\u001f\u001a\u00028\u0001¢\u0006\u0004\b \u0010!R \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0018\u0010&\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010)\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010,\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+¨\u0006-"}, d2 = {"Lc70/g;", "K", "V", "T", "", "Lc70/e;", "Lc70/f;", "builder", "", "Lc70/u;", "path", "<init>", "(Lc70/f;[Lc70/u;)V", "", "keyHash", "Lc70/t;", "node", "key", "pathIndex", "removedKeyHash", "", "afterRemove", "Ll30/j0;", "m", "(ILc70/t;Ljava/lang/Object;IIZ)V", "l", "()V", "j", "next", "()Ljava/lang/Object;", "remove", "newValue", "o", "(Ljava/lang/Object;Ljava/lang/Object;)V", "d", "Lc70/f;", "e", "Ljava/lang/Object;", "lastIteratedKey", "f", "Z", "nextWasInvoked", "g", "I", "expectedModCount", "kotlinx-collections-immutable"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public class g<K, V, T> extends e<K, V, T> implements Iterator<T>, a40.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final f<K, V> builder;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private K lastIteratedKey;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private boolean nextWasInvoked;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private int expectedModCount;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(f<K, V> builder, u<K, V, T>[] path) {
        super(builder.j(), path);
        kotlin.jvm.internal.s.i(builder, "builder");
        kotlin.jvm.internal.s.i(path, "path");
        this.builder = builder;
        this.expectedModCount = builder.getModCount();
    }

    private final void j() {
        if (this.builder.getModCount() != this.expectedModCount) {
            throw new ConcurrentModificationException();
        }
    }

    private final void l() {
        if (!this.nextWasInvoked) {
            throw new IllegalStateException();
        }
    }

    private final void m(int keyHash, t<?, ?> node, K key, int pathIndex, int removedKeyHash, boolean afterRemove) {
        int i11 = pathIndex * 5;
        if (i11 > 30) {
            e()[pathIndex].m(node.getBuffer(), node.getBuffer().length, 0);
            while (!kotlin.jvm.internal.s.e(e()[pathIndex].b(), key)) {
                e()[pathIndex].h();
            }
            h(pathIndex);
            return;
        }
        int iF = 1 << x.f(keyHash, i11);
        if (!node.n(iF)) {
            int I = node.I(iF);
            t<?, ?> tVarH = node.H(I);
            e()[pathIndex].m(node.getBuffer(), node.i() * 2, I);
            m(keyHash, tVarH, key, pathIndex + 1, removedKeyHash, afterRemove);
            return;
        }
        int iJ = node.j(iF);
        if (iF == (afterRemove ? 1 << x.f(removedKeyHash, i11) : 0) && pathIndex < getPathLastIndex()) {
            e()[getPathLastIndex()].l(new Object[]{node.getBuffer()[iJ], node.getBuffer()[iJ + 1]}, 2);
        } else {
            e()[pathIndex].m(node.getBuffer(), node.i() * 2, iJ);
            h(pathIndex);
        }
    }

    static /* synthetic */ void n(g gVar, int i11, t tVar, Object obj, int i12, int i13, boolean z11, int i14, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: resetPath");
        }
        if ((i14 & 16) != 0) {
            i13 = 0;
        }
        if ((i14 & 32) != 0) {
            z11 = false;
        }
        gVar.m(i11, tVar, obj, i12, i13, z11);
    }

    @Override // c70.e, java.util.Iterator
    public T next() {
        j();
        this.lastIteratedKey = c();
        this.nextWasInvoked = true;
        return (T) super.next();
    }

    public final void o(K key, V newValue) {
        g<K, V, T> gVar;
        if (this.builder.containsKey(key)) {
            if (getHasNext()) {
                K kC = c();
                this.builder.put(key, newValue);
                gVar = this;
                n(gVar, kC != null ? kC.hashCode() : 0, this.builder.j(), kC, 0, 0, false, 48, null);
            } else {
                gVar = this;
                gVar.builder.put(key, newValue);
            }
            gVar.expectedModCount = gVar.builder.getModCount();
        }
    }

    @Override // c70.e, java.util.Iterator
    public void remove() {
        g<K, V, T> gVar;
        l();
        if (getHasNext()) {
            K kC = c();
            u0.d(this.builder).remove(this.lastIteratedKey);
            int iHashCode = kC != null ? kC.hashCode() : 0;
            t<?, ?> tVarJ = this.builder.j();
            K k11 = this.lastIteratedKey;
            gVar = this;
            gVar.m(iHashCode, tVarJ, kC, 0, k11 != null ? k11.hashCode() : 0, true);
        } else {
            gVar = this;
            u0.d(gVar.builder).remove(gVar.lastIteratedKey);
        }
        gVar.lastIteratedKey = null;
        gVar.nextWasInvoked = false;
        gVar.expectedModCount = gVar.builder.getModCount();
    }
}
