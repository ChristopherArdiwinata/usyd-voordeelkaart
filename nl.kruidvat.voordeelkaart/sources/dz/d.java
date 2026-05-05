package dz;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: DismissManager.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0005\u0010\u0006R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\f\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Ldz/d;", "", "<init>", "()V", "Ldz/e;", "a", "()Ldz/e;", "b", "Ldz/e;", "instance", "c", "Ljava/lang/Object;", "lock", "core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static volatile e instance;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f24605a = new d();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static final Object lock = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f24608d = 8;

    private d() {
    }

    public final e a() {
        e eVar;
        e eVar2 = instance;
        if (eVar2 != null) {
            return eVar2;
        }
        synchronized (lock) {
            eVar = instance;
            if (eVar == null) {
                eVar = new e();
                instance = eVar;
            }
        }
        return eVar;
    }
}
