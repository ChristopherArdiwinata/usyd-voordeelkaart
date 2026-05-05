package ab;

import android.content.Context;
import androidx.work.impl.WorkDatabase;
import java.util.UUID;
import za.i0;
import za.j0;
import za.p1;

/* JADX INFO: compiled from: WorkForegroundUpdater.java */
/* JADX INFO: loaded from: classes3.dex */
public class d0 implements ra.l {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f1334d = ra.w.i("WMFgUpdater");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final bb.b f1335a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final ya.a f1336b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final j0 f1337c;

    public d0(WorkDatabase workDatabase, ya.a aVar, bb.b bVar) {
        this.f1336b = aVar;
        this.f1335a = bVar;
        this.f1337c = workDatabase.W();
    }

    public static /* synthetic */ Void b(d0 d0Var, UUID uuid, ra.k kVar, Context context) {
        d0Var.getClass();
        String string = uuid.toString();
        i0 i0VarI = d0Var.f1337c.i(string);
        if (i0VarI == null || i0VarI.state.b()) {
            throw new IllegalStateException("Calls to setForegroundAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
        }
        d0Var.f1336b.a(string, kVar);
        context.startService(androidx.work.impl.foreground.a.d(context, p1.a(i0VarI), kVar));
        return null;
    }

    @Override // ra.l
    public com.google.common.util.concurrent.f<Void> a(final Context context, final UUID uuid, final ra.k kVar) {
        return ra.u.f(this.f1335a.c(), "setForegroundAsync", new z30.a() { // from class: ab.c0
            @Override // z30.a
            public final Object invoke() {
                return d0.b(this.f1328a, uuid, kVar, context);
            }
        });
    }
}
