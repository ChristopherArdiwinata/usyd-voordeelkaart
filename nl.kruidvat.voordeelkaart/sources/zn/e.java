package zn;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import jn.i;

/* JADX INFO: compiled from: ResourceDecoderRegistry.java */
/* JADX INFO: loaded from: classes3.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<String> f93544a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<String, List<a<?, ?>>> f93545b = new HashMap();

    /* JADX INFO: compiled from: ResourceDecoderRegistry.java */
    private static class a<T, R> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class<T> f93546a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Class<R> f93547b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final i<T, R> f93548c;

        public a(@NonNull Class<T> cls, @NonNull Class<R> cls2, i<T, R> iVar) {
            this.f93546a = cls;
            this.f93547b = cls2;
            this.f93548c = iVar;
        }

        public boolean a(@NonNull Class<?> cls, @NonNull Class<?> cls2) {
            return this.f93546a.isAssignableFrom(cls) && cls2.isAssignableFrom(this.f93547b);
        }
    }

    @NonNull
    private synchronized List<a<?, ?>> c(@NonNull String str) {
        List<a<?, ?>> arrayList;
        try {
            if (!this.f93544a.contains(str)) {
                this.f93544a.add(str);
            }
            arrayList = this.f93545b.get(str);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                this.f93545b.put(str, arrayList);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return arrayList;
    }

    public synchronized <T, R> void a(@NonNull String str, @NonNull i<T, R> iVar, @NonNull Class<T> cls, @NonNull Class<R> cls2) {
        c(str).add(new a<>(cls, cls2, iVar));
    }

    @NonNull
    public synchronized <T, R> List<i<T, R>> b(@NonNull Class<T> cls, @NonNull Class<R> cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator<String> it = this.f93544a.iterator();
        while (it.hasNext()) {
            List<a<?, ?>> list = this.f93545b.get(it.next());
            if (list != null) {
                for (a<?, ?> aVar : list) {
                    if (aVar.a(cls, cls2)) {
                        arrayList.add(aVar.f93548c);
                    }
                }
            }
        }
        return arrayList;
    }

    @NonNull
    public synchronized <T, R> List<Class<R>> d(@NonNull Class<T> cls, @NonNull Class<R> cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator<String> it = this.f93544a.iterator();
        while (it.hasNext()) {
            List<a<?, ?>> list = this.f93545b.get(it.next());
            if (list != null) {
                for (a<?, ?> aVar : list) {
                    if (aVar.a(cls, cls2) && !arrayList.contains(aVar.f93547b)) {
                        arrayList.add(aVar.f93547b);
                    }
                }
            }
        }
        return arrayList;
    }

    public synchronized void e(@NonNull List<String> list) {
        try {
            ArrayList<String> arrayList = new ArrayList(this.f93544a);
            this.f93544a.clear();
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                this.f93544a.add(it.next());
            }
            for (String str : arrayList) {
                if (!list.contains(str)) {
                    this.f93544a.add(str);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
