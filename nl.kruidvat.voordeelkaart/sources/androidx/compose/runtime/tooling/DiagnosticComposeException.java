package androidx.compose.runtime.tooling;

import com.adyen.threeds2.R;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import n4.ComposeStackTraceFrame;
import n4.a;
import n4.e;

/* JADX INFO: compiled from: DiagnosticComposeException.jvm.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0001\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0016\u0010\u000f\u001a\u0004\u0018\u00010\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Landroidx/compose/runtime/tooling/DiagnosticComposeException;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "Ln4/a;", "trace", "<init>", "(Ln4/a;)V", "", "fillInStackTrace", "()Ljava/lang/Throwable;", "a", "Ln4/a;", "", "getMessage", "()Ljava/lang/String;", "message", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class DiagnosticComposeException extends RuntimeException {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final a trace;

    public DiagnosticComposeException(a aVar) {
        this.trace = aVar;
        if (aVar.b()) {
            return;
        }
        List<ComposeStackTraceFrame> listE = e.e(aVar);
        int size = listE.size();
        StackTraceElement[] stackTraceElementArr = new StackTraceElement[size];
        for (int i11 = 0; i11 < size; i11++) {
            stackTraceElementArr[i11] = new StackTraceElement("$$compose", "m$" + listE.get(i11).getGroupKey(), "SourceFile", 1);
        }
        setStackTrace(stackTraceElementArr);
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        if (!this.trace.b()) {
            return "Composition stack when thrown:";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Composition stack when thrown:");
        s.h(sb2, "append(...)");
        sb2.append('\n');
        s.h(sb2, "append(...)");
        e.c(sb2, this.trace);
        String string = sb2.toString();
        s.h(string, "toString(...)");
        return string;
    }
}
