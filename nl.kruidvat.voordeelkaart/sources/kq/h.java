package kq;

import android.accounts.Account;
import android.content.Context;
import android.os.IInterface;
import android.os.Looper;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.c;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class h<T extends IInterface> extends c<T> implements a.f {

    /* JADX INFO: renamed from: s1, reason: collision with root package name */
    private static volatile Executor f45371s1;
    private final e Y;
    private final Set Z;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    private final Account f45372d1;

    @Deprecated
    protected h(@NonNull Context context, @NonNull Looper looper, int i11, @NonNull e eVar, @NonNull c.a aVar, @NonNull c.b bVar) {
        this(context, looper, i11, eVar, (jq.d) aVar, (jq.m) bVar);
    }

    private final Set l0(@NonNull Set set) {
        Set<Scope> setK0 = k0(set);
        Iterator<Scope> it = setK0.iterator();
        while (it.hasNext()) {
            if (!set.contains(it.next())) {
                throw new IllegalStateException("Expanding scopes is not permitted, use implied scopes instead");
            }
        }
        return setK0;
    }

    public static void m0(Executor executor) {
        f45371s1 = executor;
    }

    @Override // kq.c
    @NonNull
    protected final Set<Scope> C() {
        return this.Z;
    }

    @Override // com.google.android.gms.common.api.a.f
    @NonNull
    public Set<Scope> j() {
        return g() ? this.Z : Collections.EMPTY_SET;
    }

    @Override // kq.c
    public final Account u() {
        return this.f45372d1;
    }

    @Override // kq.c
    protected Executor w() {
        return f45371s1;
    }

    protected h(@NonNull Context context, @NonNull Looper looper, int i11, @NonNull e eVar, @NonNull jq.d dVar, @NonNull jq.m mVar) {
        this(context, looper, i.a(context), com.google.android.gms.common.a.n(), i11, eVar, (jq.d) q.l(dVar), (jq.m) q.l(mVar));
    }

    protected h(@NonNull Context context, @NonNull Looper looper, @NonNull i iVar, @NonNull com.google.android.gms.common.a aVar, int i11, @NonNull e eVar, jq.d dVar, jq.m mVar) {
        super(context, looper, iVar, aVar, i11, dVar == null ? null : new i0(dVar), mVar != null ? new j0(mVar) : null, eVar.f());
        this.Y = eVar;
        this.f45372d1 = eVar.a();
        this.Z = l0(eVar.c());
    }

    @NonNull
    protected Set<Scope> k0(@NonNull Set<Scope> set) {
        return set;
    }
}
