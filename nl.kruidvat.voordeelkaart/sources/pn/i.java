package pn;

import java.util.Collections;
import java.util.Map;
import pn.k;

/* JADX INFO: compiled from: Headers.java */
/* JADX INFO: loaded from: classes3.dex */
public interface i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Deprecated
    public static final i f61701a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final i f61702b = new k.a().a();

    /* JADX INFO: compiled from: Headers.java */
    class a implements i {
        a() {
        }

        @Override // pn.i
        public Map<String, String> a() {
            return Collections.EMPTY_MAP;
        }
    }

    Map<String, String> a();
}
