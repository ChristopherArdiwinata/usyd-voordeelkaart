package kotlin;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import y30.b;

/* JADX INFO: renamed from: z3.o4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Composer.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087@\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u00038\u0000X\u0081\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u0012\u0004\b\u0013\u0010\u0014\u0088\u0001\u0004\u0092\u0001\u00020\u0003¨\u0006\u0015"}, d2 = {"Lz3/o4;", "T", "", "Lz3/q;", "composer", "b", "(Lz3/q;)Lz3/q;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lz3/q;", "getComposer$annotations", "()V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
@b
public final class C3892o4<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3901q composer;

    private /* synthetic */ C3892o4(InterfaceC3901q interfaceC3901q) {
        this.composer = interfaceC3901q;
    }

    public static final /* synthetic */ C3892o4 a(InterfaceC3901q interfaceC3901q) {
        return new C3892o4(interfaceC3901q);
    }

    public static boolean c(InterfaceC3901q interfaceC3901q, Object obj) {
        return (obj instanceof C3892o4) && s.e(interfaceC3901q, ((C3892o4) obj).getComposer());
    }

    public static int d(InterfaceC3901q interfaceC3901q) {
        return interfaceC3901q.hashCode();
    }

    public static String e(InterfaceC3901q interfaceC3901q) {
        return "SkippableUpdater(composer=" + interfaceC3901q + ')';
    }

    public boolean equals(Object other) {
        return c(this.composer, other);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final /* synthetic */ InterfaceC3901q getComposer() {
        return this.composer;
    }

    public int hashCode() {
        return d(this.composer);
    }

    public String toString() {
        return e(this.composer);
    }

    public static <T> InterfaceC3901q b(InterfaceC3901q interfaceC3901q) {
        return interfaceC3901q;
    }
}
