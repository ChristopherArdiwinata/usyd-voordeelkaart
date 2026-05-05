package s4;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import n5.z0;

/* JADX INFO: compiled from: DrawModifier.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001b\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0096\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R#\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00038\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Ls4/m;", "Ln5/z0;", "Ls4/d;", "Lkotlin/Function1;", "Ls4/e;", "Ls4/l;", "onBuildDrawCache", "<init>", "(Lz30/l;)V", "c", "()Ls4/d;", "node", "Ll30/j0;", "g", "(Ls4/d;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "d", "Lz30/l;", "getOnBuildDrawCache", "()Lz30/l;", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class m extends z0<d> {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final z30.l<e, l> onBuildDrawCache;

    /* JADX WARN: Multi-variable type inference failed */
    public m(z30.l<? super e, l> lVar) {
        this.onBuildDrawCache = lVar;
    }

    @Override // n5.z0
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public d a() {
        return new d(new e(), this.onBuildDrawCache);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof m) && this.onBuildDrawCache == ((m) other).onBuildDrawCache;
    }

    @Override // n5.z0
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public void b(d node) {
        node.c3(this.onBuildDrawCache);
    }

    public int hashCode() {
        return this.onBuildDrawCache.hashCode();
    }
}
