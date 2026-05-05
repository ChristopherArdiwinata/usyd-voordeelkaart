package androidx.constraintlayout.widget;

import android.util.SparseIntArray;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: compiled from: SharedValues.java */
/* JADX INFO: loaded from: classes.dex */
public class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private SparseIntArray f6222a = new SparseIntArray();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private HashMap<Integer, HashSet<WeakReference<a>>> f6223b = new HashMap<>();

    /* JADX INFO: compiled from: SharedValues.java */
    public interface a {
    }

    public void a(int i11, a aVar) {
        HashSet<WeakReference<a>> hashSet = this.f6223b.get(Integer.valueOf(i11));
        if (hashSet == null) {
            hashSet = new HashSet<>();
            this.f6223b.put(Integer.valueOf(i11), hashSet);
        }
        hashSet.add(new WeakReference<>(aVar));
    }
}
