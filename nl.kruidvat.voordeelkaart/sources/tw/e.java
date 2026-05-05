package tw;

import android.util.Log;
import androidx.annotation.NonNull;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigException;
import com.google.firebase.remoteconfig.internal.f;
import com.google.firebase.remoteconfig.internal.g;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import sr.j;

/* JADX INFO: compiled from: RolloutsStateSubscriptionsHandler.java */
/* JADX INFO: loaded from: classes4.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private f f74219a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f74220b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Executor f74221c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Set<vw.f> f74222d = Collections.newSetFromMap(new ConcurrentHashMap());

    public e(@NonNull f fVar, @NonNull a aVar, @NonNull Executor executor) {
        this.f74219a = fVar;
        this.f74220b = aVar;
        this.f74221c = executor;
    }

    public static /* synthetic */ void a(e eVar, j jVar, final vw.f fVar, g gVar) {
        eVar.getClass();
        try {
            g gVar2 = (g) jVar.l();
            if (gVar2 != null) {
                final vw.e eVarB = eVar.f74220b.b(gVar2);
                eVar.f74221c.execute(new Runnable() { // from class: tw.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        fVar.a(eVarB);
                    }
                });
            }
        } catch (FirebaseRemoteConfigException e11) {
            Log.w("FirebaseRemoteConfig", "Exception publishing RolloutsState to subscriber. Continuing to listen for changes.", e11);
        }
    }

    public void d(@NonNull g gVar) {
        try {
            final vw.e eVarB = this.f74220b.b(gVar);
            for (final vw.f fVar : this.f74222d) {
                this.f74221c.execute(new Runnable() { // from class: tw.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        fVar.a(eVarB);
                    }
                });
            }
        } catch (FirebaseRemoteConfigException e11) {
            Log.w("FirebaseRemoteConfig", "Exception publishing RolloutsState to subscribers. Continuing to listen for changes.", e11);
        }
    }

    public void e(@NonNull final vw.f fVar) {
        this.f74222d.add(fVar);
        final j<g> jVarE = this.f74219a.e();
        jVarE.g(this.f74221c, new sr.g() { // from class: tw.b
            @Override // sr.g
            public final void a(Object obj) {
                e.a(this.f74212a, jVarE, fVar, (g) obj);
            }
        });
    }
}
