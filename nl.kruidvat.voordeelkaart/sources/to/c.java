package to;

import java.io.Serializable;

/* JADX INFO: compiled from: CoercionConfig.java */
/* JADX INFO: loaded from: classes4.dex */
public class c implements Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f73983c = e.values().length;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final b[] f73985b = new b[f73983c];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected Boolean f73984a = null;

    public b a(e eVar) {
        return this.f73985b[eVar.ordinal()];
    }

    public Boolean b() {
        return this.f73984a;
    }
}
