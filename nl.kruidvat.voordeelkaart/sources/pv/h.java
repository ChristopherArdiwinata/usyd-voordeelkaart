package pv;

import cx.x;
import java.util.Comparator;

/* JADX INFO: compiled from: Document.java */
/* JADX INFO: loaded from: classes4.dex */
public interface h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Comparator<h> f61952a = new Comparator() { // from class: pv.g
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return ((h) obj).getKey().compareTo(((h) obj2).getKey());
        }
    };

    r a();

    boolean b();

    x d(q qVar);

    boolean e();

    boolean f();

    boolean g();

    s getData();

    k getKey();

    v getVersion();

    v h();
}
