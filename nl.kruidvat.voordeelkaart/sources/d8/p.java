package d8;

import com.adyen.threeds2.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Emittables.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010!\n\u0002\b\u0004\b'\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0004¢\u0006\u0004\b\t\u0010\nR\"\u0010\u0003\u001a\u00020\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00010\u00148\u0006¢\u0006\f\n\u0004\b\f\u0010\u0015\u001a\u0004\b\u0010\u0010\u0016¨\u0006\u0018"}, d2 = {"Ld8/p;", "Ld8/k;", "", "maxDepth", "", "resetsDepthForChildren", "<init>", "(IZ)V", "", "a", "()Ljava/lang/String;", "I", "c", "()I", "g", "(I)V", "b", "Z", "f", "()Z", "", "Ljava/util/List;", "()Ljava/util/List;", "children", "glance_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class p implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private int maxDepth;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final boolean resetsDepthForChildren;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final List<k> children;

    /* JADX WARN: Multi-variable type inference failed */
    public p() {
        this(0, 0 == true ? 1 : 0, 3, null);
    }

    protected final String a() {
        return x60.r.i(kotlin.collections.u.C0(this.children, ",\n", null, null, 0, null, null, 62, null), "  ");
    }

    public final List<k> b() {
        return this.children;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getMaxDepth() {
        return this.maxDepth;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final boolean getResetsDepthForChildren() {
        return this.resetsDepthForChildren;
    }

    public final void g(int i11) {
        this.maxDepth = i11;
    }

    public p(int i11, boolean z11) {
        this.maxDepth = i11;
        this.resetsDepthForChildren = z11;
        this.children = new ArrayList();
    }

    public /* synthetic */ p(int i11, boolean z11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? Integer.MAX_VALUE : i11, (i12 & 2) != 0 ? false : z11);
    }
}
