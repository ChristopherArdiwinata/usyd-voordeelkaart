package y70;

import com.adyen.threeds2.R;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: TreeJsonDecoder.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\fH\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\f0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\"\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010$\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010!¨\u0006%"}, d2 = {"Ly70/f0;", "Ly70/d0;", "Lx70/b;", "json", "Lx70/b0;", "value", "<init>", "(Lx70/b;Lx70/b0;)V", "Lu70/f;", "descriptor", "", "index", "", "g0", "(Lu70/f;I)Ljava/lang/String;", "C", "(Lu70/f;)I", "tag", "Lx70/h;", "m0", "(Ljava/lang/String;)Lx70/h;", "Ll30/j0;", "a", "(Lu70/f;)V", "l", "Lx70/b0;", "E0", "()Lx70/b0;", "", "m", "Ljava/util/List;", "keys", "n", "I", "size", "o", "position", "kotlinx-serialization-json"}, k = 1, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class f0 extends d0 {

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final x70.b0 value;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final List<String> keys;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final int size;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private int position;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(x70.b json, x70.b0 value) {
        super(json, value, null, null, 12, null);
        kotlin.jvm.internal.s.i(json, "json");
        kotlin.jvm.internal.s.i(value, "value");
        this.value = value;
        List<String> listK1 = kotlin.collections.u.k1(A0().keySet());
        this.keys = listK1;
        this.size = listK1.size() * 2;
        this.position = -1;
    }

    @Override // y70.d0, v70.c
    public int C(u70.f descriptor) {
        kotlin.jvm.internal.s.i(descriptor, "descriptor");
        int i11 = this.position;
        if (i11 >= this.size - 1) {
            return -1;
        }
        int i12 = i11 + 1;
        this.position = i12;
        return i12;
    }

    @Override // y70.d0, y70.c
    /* JADX INFO: renamed from: E0, reason: from getter and merged with bridge method [inline-methods] */
    public x70.b0 getValue() {
        return this.value;
    }

    @Override // y70.d0, y70.c, v70.c
    public void a(u70.f descriptor) {
        kotlin.jvm.internal.s.i(descriptor, "descriptor");
    }

    @Override // y70.d0, w70.n1
    protected String g0(u70.f descriptor, int index) {
        kotlin.jvm.internal.s.i(descriptor, "descriptor");
        return this.keys.get(index / 2);
    }

    @Override // y70.d0, y70.c
    protected x70.h m0(String tag) {
        kotlin.jvm.internal.s.i(tag, "tag");
        return this.position % 2 == 0 ? x70.j.a(tag) : (x70.h) kotlin.collections.r0.j(A0(), tag);
    }
}
