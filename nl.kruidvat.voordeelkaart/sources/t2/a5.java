package t2;

import com.adyen.threeds2.R;
import kotlin.InterfaceC2464y0;
import kotlin.Metadata;
import t2.v3;

/* JADX INFO: compiled from: RowColumnImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001b\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0096\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R#\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00038\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lt2/a5;", "Ln5/z0;", "Lt2/v3$a;", "Lkotlin/Function1;", "Ll5/y0;", "", "block", "<init>", "(Lz30/l;)V", "c", "()Lt2/v3$a;", "node", "Ll30/j0;", "g", "(Lt2/v3$a;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "d", "Lz30/l;", "getBlock", "()Lz30/l;", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a5 extends n5.z0<v3.a> {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final z30.l<InterfaceC2464y0, Integer> block;

    /* JADX WARN: Multi-variable type inference failed */
    public a5(z30.l<? super InterfaceC2464y0, Integer> lVar) {
        this.block = lVar;
    }

    @Override // n5.z0
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public v3.a a() {
        return new v3.a(this.block);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        a5 a5Var = other instanceof a5 ? (a5) other : null;
        return a5Var != null && this.block == a5Var.block;
    }

    @Override // n5.z0
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public void b(v3.a node) {
        node.Z2(this.block);
    }

    public int hashCode() {
        return this.block.hashCode();
    }
}
