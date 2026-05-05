package qv;

import com.google.firebase.Timestamp;
import cx.x;
import pv.u;

/* JADX INFO: compiled from: ServerTimestampOperation.java */
/* JADX INFO: loaded from: classes4.dex */
public class n implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final n f63814a = new n();

    private n() {
    }

    public static n d() {
        return f63814a;
    }

    @Override // qv.p
    public x b(x xVar, Timestamp timestamp) {
        return u.d(timestamp, xVar);
    }

    @Override // qv.p
    public x c(x xVar) {
        return null;
    }

    @Override // qv.p
    public x a(x xVar, x xVar2) {
        return xVar2;
    }
}
