package y70;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: Composers.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\nJ\u000f\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\nJ\u000f\u0010\u000e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\nR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000fR\u0016\u0010\u0012\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0011¨\u0006\u0013"}, d2 = {"Ly70/p;", "Ly70/h;", "Ly70/t;", "writer", "Lx70/b;", "json", "<init>", "(Ly70/t;Lx70/b;)V", "Ll30/j0;", "b", "()V", "q", "c", "d", "p", "Lx70/b;", "", "I", "level", "kotlinx-serialization-json"}, k = 1, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class p extends h {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final x70.b json;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private int level;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(t writer, x70.b json) {
        super(writer);
        kotlin.jvm.internal.s.i(writer, "writer");
        kotlin.jvm.internal.s.i(json, "json");
        this.json = json;
    }

    @Override // y70.h
    public void b() {
        o(true);
        this.level++;
    }

    @Override // y70.h
    public void c() {
        o(false);
        k("\n");
        int i11 = this.level;
        for (int i12 = 0; i12 < i11; i12++) {
            k(this.json.getConfiguration().getPrettyPrintIndent());
        }
    }

    @Override // y70.h
    public void d() {
        if (getWritingFirst()) {
            o(false);
        } else {
            c();
        }
    }

    @Override // y70.h
    public void p() {
        f(' ');
    }

    @Override // y70.h
    public void q() {
        this.level--;
    }
}
