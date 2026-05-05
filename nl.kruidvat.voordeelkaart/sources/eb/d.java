package eb;

import com.adyen.threeds2.R;
import fb.AnalyticEntry;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Callable;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import l30.j0;

/* JADX INFO: compiled from: DeliveryWorker.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0000\u0018\u0000 \u00132\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\fB'\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000eR\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Leb/d;", "Ljava/util/concurrent/Callable;", "Ll30/j0;", "Lfb/b;", "dataSource", "", "Leb/b;", "handlers", "Ldb/a;", "logger", "<init>", "(Lfb/b;Ljava/util/List;Ldb/a;)V", "a", "()V", "Lfb/b;", "b", "Ljava/util/List;", "c", "Ldb/a;", "d", "analytics-core_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d implements Callable<j0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final fb.b dataSource;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final List<b> handlers;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final db.a logger;

    /* JADX WARN: Multi-variable type inference failed */
    public d(fb.b dataSource, List<? extends b> handlers, db.a logger) {
        s.i(dataSource, "dataSource");
        s.i(handlers, "handlers");
        s.i(logger, "logger");
        this.dataSource = dataSource;
        this.handlers = handlers;
        this.logger = logger;
        logger.c("DeliveryWorker", "DeliveryWorker initialized.");
    }

    public void a() throws Exception {
        this.logger.c("DeliveryWorker", "Starting delivery [" + this + "]");
        for (b bVar : this.handlers) {
            String strC = bVar.c();
            String strB = this.dataSource.b(strC);
            List<AnalyticEntry> listD = this.dataSource.d(strB, strC);
            if (!listD.isEmpty()) {
                db.a aVar = this.logger;
                String str = String.format(Locale.US, "Processing %s[%d] | processId=%s", Arrays.copyOf(new Object[]{listD, Integer.valueOf(listD.size()), strB}, 3));
                s.h(str, "format(locale, this, *args)");
                aVar.c("DeliveryWorker", str);
            }
            while (!listD.isEmpty()) {
                this.logger.c("DeliveryWorker", "DELIVERY_IN_PROGRESS for ids[" + fb.c.a(listD) + "]");
                this.dataSource.j(listD, 2);
                bVar.b(listD, bVar.d());
                listD = this.dataSource.d(strB, strC);
                if (!listD.isEmpty()) {
                    db.a aVar2 = this.logger;
                    String str2 = String.format(Locale.US, "Processing %s[%d] | processId=%s", Arrays.copyOf(new Object[]{listD, Integer.valueOf(listD.size()), strB}, 3));
                    s.h(str2, "format(locale, this, *args)");
                    aVar2.c("DeliveryWorker", str2);
                }
            }
        }
        this.logger.c("DeliveryWorker", "Delivery finished. [" + this + "]");
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ j0 call() throws Exception {
        a();
        return j0.f45804a;
    }
}
