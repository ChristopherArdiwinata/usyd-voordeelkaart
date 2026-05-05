package dz;

import com.adyen.threeds2.R;
import java.util.LinkedHashSet;
import kotlin.C3837g5;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import l4.SnapshotStateList;

/* JADX INFO: compiled from: DismissManager.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\u00020\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\u000fJ\u0013\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0010¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0014¨\u0006\u0016"}, d2 = {"Ldz/e;", "", "<init>", "()V", "", "messageId", "Lbz/e;", "where", "a", "(Ljava/lang/String;Lbz/e;)Ljava/lang/String;", "Ll30/j0;", "b", "(Ljava/lang/String;Lbz/e;)V", "", "d", "(Ljava/lang/String;Lbz/e;)Z", "La70/c;", "c", "()La70/c;", "Ll4/u;", "Ll4/u;", "dismissedMessageKeys", "core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final SnapshotStateList<String> dismissedMessageKeys = C3837g5.s(new LinkedHashSet());

    private final String a(String messageId, bz.e where) {
        return messageId + '-' + where.name();
    }

    public final void b(String messageId, bz.e where) {
        s.i(messageId, "messageId");
        s.i(where, "where");
        this.dismissedMessageKeys.add(a(messageId, where));
    }

    public final a70.c<String> c() {
        return a70.a.f(this.dismissedMessageKeys);
    }

    public final boolean d(String messageId, bz.e where) {
        s.i(where, "where");
        if (messageId == null) {
            return false;
        }
        return this.dismissedMessageKeys.contains(a(messageId, where));
    }
}
