package ub;

import com.adyen.threeds2.R;
import java.util.LinkedList;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: CashAppLoggerHistory.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \f2\u00020\u0001:\u0001\u0007B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\n¨\u0006\r"}, d2 = {"Lub/c;", "", "<init>", "()V", "Lub/a;", "entry", "Ll30/j0;", "a", "(Lub/a;)V", "Ljava/util/LinkedList;", "Ljava/util/LinkedList;", "history", "b", "logging_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final LinkedList<CashAppLogEntry> history = new LinkedList<>();

    public final void a(CashAppLogEntry entry) {
        s.i(entry, "entry");
        this.history.add(entry);
        if (this.history.size() > 5000) {
            this.history.removeFirst();
        }
    }
}
