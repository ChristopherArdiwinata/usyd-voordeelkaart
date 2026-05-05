package su;

import androidx.annotation.NonNull;
import xw.c;

/* JADX INFO: compiled from: CrashlyticsAppQualitySessionsSubscriber.java */
/* JADX INFO: loaded from: classes4.dex */
public class m implements xw.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d0 f69517a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l f69518b;

    public m(d0 d0Var, yu.g gVar) {
        this.f69517a = d0Var;
        this.f69518b = new l(gVar);
    }

    @Override // xw.c
    public void a(@NonNull c.SessionDetails sessionDetails) {
        pu.g.f().b("App Quality Sessions session changed: " + sessionDetails);
        this.f69518b.f(sessionDetails.getSessionId());
    }

    @Override // xw.c
    public boolean b() {
        return this.f69517a.d();
    }

    @Override // xw.c
    @NonNull
    public c.a c() {
        return c.a.CRASHLYTICS;
    }

    public String d(@NonNull String str) {
        return this.f69518b.c(str);
    }

    public void e(String str) {
        this.f69518b.g(str);
    }
}
