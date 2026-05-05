package eb;

import com.adyen.threeds2.R;
import fb.AnalyticEntry;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: DeliveryHandler.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000A\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005*\u0001\u0019\b&\u0018\u0000  2\u00020\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\t\u0010\nJ%\u0010\u0010\u001a\u00020\b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH&¢\u0006\u0004\b\u0010\u0010\u0011R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001f\u001a\u00020\u001d8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001eR\u0011\u0010\u000f\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b \u0010!¨\u0006\""}, d2 = {"Leb/b;", "", "<init>", "()V", "Lfb/b;", "dataSource", "Ldb/a;", "logger", "Ll30/j0;", "f", "(Lfb/b;Ldb/a;)V", "", "Lfb/a;", "entries", "Leb/c;", "deliveryListener", "b", "(Ljava/util/List;Leb/c;)V", "a", "Ldb/a;", "e", "()Ldb/a;", "setLogger", "(Ldb/a;)V", "Lfb/b;", "eb/b$b", "c", "Leb/b$b;", "listener", "", "()Ljava/lang/String;", "deliverableType", "d", "()Leb/c;", "analytics-core_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private db.a logger;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private fb.b dataSource;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final C0366b listener = new C0366b();

    /* JADX INFO: renamed from: eb.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DeliveryHandler.kt */
    @Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\b\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0007¨\u0006\t"}, d2 = {"eb/b$b", "Leb/c;", "", "Lfb/a;", "entries", "Ll30/j0;", "b", "(Ljava/util/List;)V", "a", "analytics-core_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class C0366b implements c {
        C0366b() {
        }

        @Override // eb.c
        public void a(List<AnalyticEntry> entries) {
            s.i(entries, "entries");
            db.a logger = b.this.getLogger();
            if (logger != null) {
                logger.c("DeliveryHandler", "DELIVERY_FAILED for " + b.this.c() + "[" + fb.c.a(entries) + "]");
            }
            fb.b bVar = b.this.dataSource;
            if (bVar != null) {
                bVar.j(entries, 3);
            }
        }

        @Override // eb.c
        public void b(List<AnalyticEntry> entries) {
            s.i(entries, "entries");
            db.a logger = b.this.getLogger();
            if (logger != null) {
                logger.c("DeliveryHandler", "successful delivery, deleting " + b.this.c() + "[" + fb.c.a(entries) + "]");
            }
            fb.b bVar = b.this.dataSource;
            if (bVar != null) {
                bVar.a(entries);
            }
        }
    }

    public abstract void b(List<AnalyticEntry> entries, c deliveryListener);

    public abstract String c();

    public final c d() {
        return this.listener;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final db.a getLogger() {
        return this.logger;
    }

    public final void f(fb.b dataSource, db.a logger) {
        s.i(dataSource, "dataSource");
        s.i(logger, "logger");
        this.dataSource = dataSource;
        this.logger = logger;
    }
}
