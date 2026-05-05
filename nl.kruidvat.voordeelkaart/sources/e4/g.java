package e4;

import com.adyen.threeds2.R;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.u0;

/* JADX INFO: compiled from: PersistentHashMapBuilderContentIterators.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010)\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0011\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\u0004\b\u0002\u0010\u00032\b\u0012\u0004\u0012\u00028\u00020\u00042\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0005B;\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0006\u0012\u001e\u0010\n\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ7\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\r2\u000e\u0010\u0010\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u000f2\u0006\u0010\u0011\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0018\u0010\u0017J\u0010\u0010\u0019\u001a\u00028\u0002H\u0096\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u001b\u0010\u0017J\u001d\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00028\u00002\u0006\u0010\u001c\u001a\u00028\u0001¢\u0006\u0004\b\u001d\u0010\u001eR \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0018\u0010#\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010'\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010*\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006+"}, d2 = {"Le4/g;", "K", "V", "T", "", "Le4/e;", "Le4/f;", "builder", "", "Le4/u;", "path", "<init>", "(Le4/f;[Le4/u;)V", "", "keyHash", "Le4/t;", "node", "key", "pathIndex", "Ll30/j0;", "l", "(ILe4/t;Ljava/lang/Object;I)V", "j", "()V", "h", "next", "()Ljava/lang/Object;", "remove", "newValue", "m", "(Ljava/lang/Object;Ljava/lang/Object;)V", "d", "Le4/f;", "e", "Ljava/lang/Object;", "lastIteratedKey", "", "f", "Z", "nextWasInvoked", "g", "I", "expectedModCount", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public class g<K, V, T> extends e<K, V, T> implements Iterator<T>, a40.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final f<K, V> builder;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private K lastIteratedKey;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private boolean nextWasInvoked;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private int expectedModCount;

    public g(f<K, V> fVar, u<K, V, T>[] uVarArr) {
        super(fVar.h(), uVarArr);
        this.builder = fVar;
        this.expectedModCount = fVar.getModCount();
    }

    private final void h() {
        if (this.builder.getModCount() != this.expectedModCount) {
            throw new ConcurrentModificationException();
        }
    }

    private final void j() {
        if (!this.nextWasInvoked) {
            throw new IllegalStateException();
        }
    }

    private final void l(int keyHash, t<?, ?> node, K key, int pathIndex) {
        int i11 = pathIndex * 5;
        if (i11 > 30) {
            e()[pathIndex].m(node.getBuffer(), node.getBuffer().length, 0);
            while (!kotlin.jvm.internal.s.e(e()[pathIndex].b(), key)) {
                e()[pathIndex].h();
            }
            g(pathIndex);
            return;
        }
        int iF = 1 << x.f(keyHash, i11);
        if (node.q(iF)) {
            e()[pathIndex].m(node.getBuffer(), node.m() * 2, node.n(iF));
            g(pathIndex);
        } else {
            int iO = node.O(iF);
            t<?, ?> tVarN = node.N(iO);
            e()[pathIndex].m(node.getBuffer(), node.m() * 2, iO);
            l(keyHash, tVarN, key, pathIndex + 1);
        }
    }

    public final void m(K key, V newValue) {
        if (this.builder.containsKey(key)) {
            if (getHasNext()) {
                K kC = c();
                this.builder.put(key, newValue);
                l(kC != null ? kC.hashCode() : 0, this.builder.h(), kC, 0);
            } else {
                this.builder.put(key, newValue);
            }
            this.expectedModCount = this.builder.getModCount();
        }
    }

    @Override // e4.e, java.util.Iterator
    public T next() {
        h();
        this.lastIteratedKey = c();
        this.nextWasInvoked = true;
        return (T) super.next();
    }

    @Override // e4.e, java.util.Iterator
    public void remove() {
        j();
        if (getHasNext()) {
            K kC = c();
            u0.d(this.builder).remove(this.lastIteratedKey);
            l(kC != null ? kC.hashCode() : 0, this.builder.h(), kC, 0);
        } else {
            u0.d(this.builder).remove(this.lastIteratedKey);
        }
        this.lastIteratedKey = null;
        this.nextWasInvoked = false;
        this.expectedModCount = this.builder.getModCount();
    }
}
