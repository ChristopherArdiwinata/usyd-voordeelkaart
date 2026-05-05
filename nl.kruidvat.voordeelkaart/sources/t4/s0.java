package t4;

import androidx.compose.ui.platform.c1;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Focusability.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087@\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\t\u0010\n\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\f"}, d2 = {"Lt4/s0;", "", "", "value", "e", "(I)I", "Ln5/h;", "node", "", "d", "(ILn5/h;)Z", "a", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
@y30.b
public final class s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f70979b = e(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f70980c = e(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f70981d = e(2);

    /* JADX INFO: renamed from: t4.s0$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Focusability.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\b¨\u0006\r"}, d2 = {"Lt4/s0$a;", "", "<init>", "()V", "Lt4/s0;", "Always", "I", "a", "()I", "SystemDefined", "c", "Never", "b", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int a() {
            return s0.f70979b;
        }

        public final int b() {
            return s0.f70981d;
        }

        public final int c() {
            return s0.f70980c;
        }

        private Companion() {
        }
    }

    public static final boolean d(int i11, n5.h hVar) {
        if (f(i11, f70979b)) {
            return true;
        }
        if (f(i11, f70980c)) {
            return !d5.a.f(((d5.b) n5.i.a(hVar, c1.m())).a(), d5.a.INSTANCE.b());
        }
        if (f(i11, f70981d)) {
            return false;
        }
        throw new IllegalStateException("Unknown Focusability");
    }

    public static final boolean f(int i11, int i12) {
        return i11 == i12;
    }

    private static int e(int i11) {
        return i11;
    }
}
