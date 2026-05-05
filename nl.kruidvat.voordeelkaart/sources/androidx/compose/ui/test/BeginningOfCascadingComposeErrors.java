package androidx.compose.ui.test;

import com.adyen.threeds2.R;
import java.io.PrintStream;
import java.io.PrintWriter;
import kotlin.Metadata;

/* JADX INFO: compiled from: ComposeUiTest.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u0000 \t2\u00060\u0001j\u0002`\u0002:\u0001\tB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0000H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\u0004J\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\f\u0010\u000fJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\f\u0010\u0011¨\u0006\u0012"}, d2 = {"Landroidx/compose/ui/test/BeginningOfCascadingComposeErrors;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "<init>", "()V", "", "Ljava/lang/StackTraceElement;", "getStackTrace", "()[Ljava/lang/StackTraceElement;", "a", "()Landroidx/compose/ui/test/BeginningOfCascadingComposeErrors;", "Ll30/j0;", "printStackTrace", "Ljava/io/PrintStream;", "s", "(Ljava/io/PrintStream;)V", "Ljava/io/PrintWriter;", "(Ljava/io/PrintWriter;)V", "ui-test"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class BeginningOfCascadingComposeErrors extends RuntimeException {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f5015b = 8;

    public BeginningOfCascadingComposeErrors() {
        super("Beginning of cascading composition errors.\n\n               The following suppressed exceptions occurred when the test continued composition\n               or teardown after the first exception was thrown. Exceptions that follow this\n               message are likely not actionable or relevant for troubleshooting purposes.\n               They have been included for information purposes.\n               ");
    }

    @Override // java.lang.Throwable
    public StackTraceElement[] getStackTrace() {
        return new StackTraceElement[0];
    }

    @Override // java.lang.Throwable
    public void printStackTrace() {
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintStream s11) {
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintWriter s11) {
    }

    @Override // java.lang.Throwable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public BeginningOfCascadingComposeErrors fillInStackTrace() {
        return this;
    }
}
