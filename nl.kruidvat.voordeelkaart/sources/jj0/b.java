package jj0;

import com.adyen.threeds2.R;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import pj0.c;
import y60.w;

/* JADX INFO: compiled from: KoinApplication.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u0000 \b2\u00020\u0001:\u0001\fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\n\u001a\u00020\u00002\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\u0003R\u0017\u0010\u0011\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\f\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0014\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0013¨\u0006\u0015"}, d2 = {"Ljj0/b;", "", "<init>", "()V", "", "Lqj0/a;", "modules", "Ll30/j0;", "c", "(Ljava/util/List;)V", "d", "(Ljava/util/List;)Ljj0/b;", "a", "Ljj0/a;", "Ljj0/a;", "b", "()Ljj0/a;", "koin", "", "Z", "allowOverride", "koin-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final a koin;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private boolean allowOverride;

    /* JADX INFO: renamed from: jj0.b$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: KoinApplication.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Ljj0/b$a;", "", "<init>", "()V", "Ljj0/b;", "a", "()Ljj0/b;", "koin-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final b a() {
            return new b(null);
        }

        private Companion() {
        }
    }

    public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private final void c(List<qj0.a> modules) {
        this.koin.j(modules, this.allowOverride, false);
    }

    public final void a() {
        this.koin.a();
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final a getKoin() {
        return this.koin;
    }

    public final b d(List<qj0.a> modules) {
        s.i(modules, "modules");
        c logger = this.koin.getLogger();
        pj0.b bVar = pj0.b.INFO;
        if (logger.getLevel().compareTo(bVar) > 0) {
            c(modules);
            return this;
        }
        long jB = w.a.f90095a.b();
        c(modules);
        long jH = w.a.C1321a.h(jB);
        int iL = this.koin.getInstanceRegistry().l();
        this.koin.getLogger().b(bVar, "Started " + iL + " definitions in " + yj0.a.a(jH) + " ms");
        return this;
    }

    private b() {
        this.koin = new a();
        this.allowOverride = true;
    }
}
