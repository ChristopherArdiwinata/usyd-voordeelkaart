package ju;

import androidx.annotation.NonNull;
import com.adjust.sdk.Constants;
import fu.n;
import fu.o;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import sr.j;
import sr.m;

/* JADX INFO: compiled from: PlayIntegrityAppCheckProvider.java */
/* JADX INFO: loaded from: classes4.dex */
public class i implements eu.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f42739a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final vs.a f42740b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final n f42741c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Executor f42742d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Executor f42743e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final o f42744f;

    public i(@NonNull com.google.firebase.f fVar, @du.c Executor executor, @du.b Executor executor2) {
        this(fVar.n().d(), vs.b.a(fVar.k()), new n(fVar), executor, executor2, new o());
    }

    public static /* synthetic */ j e(final i iVar, vs.c cVar) {
        iVar.getClass();
        final a aVar = new a(cVar.a());
        return m.c(iVar.f42743e, new Callable() { // from class: ju.f
            @Override // java.util.concurrent.Callable
            public final Object call() {
                i iVar2 = this.f42734a;
                return iVar2.f42741c.b(aVar.a().getBytes(Constants.ENCODING), 3, iVar2.f42744f);
            }
        });
    }

    @NonNull
    private j<vs.c> g() {
        final b bVar = new b();
        return m.c(this.f42743e, new Callable() { // from class: ju.g
            @Override // java.util.concurrent.Callable
            public final Object call() {
                i iVar = this.f42736a;
                return c.a(iVar.f42741c.c(bVar.a().getBytes(Constants.ENCODING), iVar.f42744f));
            }
        }).q(this.f42742d, new sr.i() { // from class: ju.h
            @Override // sr.i
            public final j a(Object obj) {
                i iVar = this.f42738a;
                return iVar.f42740b.a(com.google.android.play.core.integrity.a.a().b(Long.parseLong(iVar.f42739a)).c(((c) obj).b()).a());
            }
        });
    }

    @Override // eu.a
    @NonNull
    public j<eu.c> a() {
        return g().q(this.f42742d, new sr.i() { // from class: ju.d
            @Override // sr.i
            public final j a(Object obj) {
                return i.e(this.f42733a, (vs.c) obj);
            }
        }).q(this.f42742d, new sr.i() { // from class: ju.e
            @Override // sr.i
            public final j a(Object obj) {
                return m.f(fu.b.c((fu.a) obj));
            }
        });
    }

    i(@NonNull String str, @NonNull vs.a aVar, @NonNull n nVar, @NonNull Executor executor, @NonNull Executor executor2, @NonNull o oVar) {
        this.f42739a = str;
        this.f42740b = aVar;
        this.f42741c = nVar;
        this.f42742d = executor;
        this.f42743e = executor2;
        this.f42744f = oVar;
    }
}
