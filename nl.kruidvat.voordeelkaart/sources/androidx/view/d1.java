package androidx.view;

import a9.g;
import com.adyen.threeds2.R;
import f70.o0;
import java.io.Closeable;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import l30.e;

/* JADX INFO: compiled from: ViewModel.jvm.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006B%\b\u0016\u0012\u001a\u0010\n\u001a\u000e\u0012\n\b\u0001\u0012\u00060\bj\u0002`\t0\u0007\"\u00060\bj\u0002`\t¢\u0006\u0004\b\u0002\u0010\u000bB-\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u001a\u0010\n\u001a\u000e\u0012\n\b\u0001\u0012\u00060\bj\u0002`\t0\u0007\"\u00060\bj\u0002`\t¢\u0006\u0004\b\u0002\u0010\fB\u001d\b\u0017\u0012\u0012\u0010\n\u001a\n\u0012\u0006\b\u0001\u0012\u00020\r0\u0007\"\u00020\r¢\u0006\u0004\b\u0002\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u0010\u0010\u0003J\u000f\u0010\u0011\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0011\u0010\u0003J!\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00122\n\u0010\u0014\u001a\u00060\bj\u0002`\t¢\u0006\u0004\b\u0015\u0010\u0016J\u001b\u0010\u0017\u001a\u00020\u000f2\n\u0010\u0014\u001a\u00060\bj\u0002`\tH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J%\u0010\u001a\u001a\u0004\u0018\u00018\u0000\"\f\b\u0000\u0010\u0019*\u00060\bj\u0002`\t2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001f\u001a\u0004\u0018\u00010\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Landroidx/lifecycle/d1;", "", "<init>", "()V", "Lf70/o0;", "viewModelScope", "(Lf70/o0;)V", "", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "closeables", "([Ljava/lang/AutoCloseable;)V", "(Lf70/o0;[Ljava/lang/AutoCloseable;)V", "Ljava/io/Closeable;", "([Ljava/io/Closeable;)V", "Ll30/j0;", "s", "m", "", "key", "closeable", "l", "(Ljava/lang/String;Ljava/lang/AutoCloseable;)V", "i", "(Ljava/lang/AutoCloseable;)V", "T", "n", "(Ljava/lang/String;)Ljava/lang/AutoCloseable;", "La9/g;", "a", "La9/g;", "impl", "lifecycle-viewmodel"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class d1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final g impl;

    public d1() {
        this.impl = new g();
    }

    public void i(AutoCloseable closeable) {
        s.i(closeable, "closeable");
        g gVar = this.impl;
        if (gVar != null) {
            gVar.d(closeable);
        }
    }

    public final void l(String key, AutoCloseable closeable) {
        s.i(key, "key");
        s.i(closeable, "closeable");
        g gVar = this.impl;
        if (gVar != null) {
            gVar.e(key, closeable);
        }
    }

    public final void m() {
        g gVar = this.impl;
        if (gVar != null) {
            gVar.f();
        }
        s();
    }

    public final <T extends AutoCloseable> T n(String key) {
        s.i(key, "key");
        g gVar = this.impl;
        if (gVar != null) {
            return (T) gVar.h(key);
        }
        return null;
    }

    public d1(o0 viewModelScope) {
        s.i(viewModelScope, "viewModelScope");
        this.impl = new g(viewModelScope);
    }

    public d1(AutoCloseable... closeables) {
        s.i(closeables, "closeables");
        this.impl = new g((AutoCloseable[]) Arrays.copyOf(closeables, closeables.length));
    }

    public d1(o0 viewModelScope, AutoCloseable... closeables) {
        s.i(viewModelScope, "viewModelScope");
        s.i(closeables, "closeables");
        this.impl = new g(viewModelScope, (AutoCloseable[]) Arrays.copyOf(closeables, closeables.length));
    }

    @e
    public /* synthetic */ d1(Closeable... closeables) {
        s.i(closeables, "closeables");
        this.impl = new g((AutoCloseable[]) Arrays.copyOf(closeables, closeables.length));
    }

    protected void s() {
    }
}
