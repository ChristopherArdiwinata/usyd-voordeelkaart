package androidx.startup;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import androidx.annotation.NonNull;
import ja.b;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: AppInitializer.java */
/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile a f8505d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Object f8506e = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    final Context f8509c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    final Set<Class<? extends ja.a<?>>> f8508b = new HashSet();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    final Map<Class<?>, Object> f8507a = new HashMap();

    a(@NonNull Context context) {
        this.f8509c = context.getApplicationContext();
    }

    @NonNull
    private <T> T d(@NonNull Class<? extends ja.a<?>> cls, @NonNull Set<Class<?>> set) {
        T t11;
        if (ka.a.h()) {
            try {
                ka.a.c(cls.getSimpleName());
            } catch (Throwable th2) {
                ka.a.f();
                throw th2;
            }
        }
        if (set.contains(cls)) {
            throw new IllegalStateException(String.format("Cannot initialize %s. Cycle detected.", cls.getName()));
        }
        if (this.f8507a.containsKey(cls)) {
            t11 = (T) this.f8507a.get(cls);
        } else {
            set.add(cls);
            try {
                ja.a<?> aVarNewInstance = cls.getDeclaredConstructor(null).newInstance(null);
                List<Class<? extends ja.a<?>>> listDependencies = aVarNewInstance.dependencies();
                if (!listDependencies.isEmpty()) {
                    for (Class<? extends ja.a<?>> cls2 : listDependencies) {
                        if (!this.f8507a.containsKey(cls2)) {
                            d(cls2, set);
                        }
                    }
                }
                t11 = (T) aVarNewInstance.create(this.f8509c);
                set.remove(cls);
                this.f8507a.put(cls, t11);
            } catch (Throwable th3) {
                throw new StartupException(th3);
            }
        }
        ka.a.f();
        return t11;
    }

    @NonNull
    public static a e(@NonNull Context context) {
        if (f8505d == null) {
            synchronized (f8506e) {
                try {
                    if (f8505d == null) {
                        f8505d = new a(context);
                    }
                } finally {
                }
            }
        }
        return f8505d;
    }

    void a() {
        try {
            try {
                ka.a.c("Startup");
                b(this.f8509c.getPackageManager().getProviderInfo(new ComponentName(this.f8509c.getPackageName(), InitializationProvider.class.getName()), 128).metaData);
            } catch (PackageManager.NameNotFoundException e11) {
                throw new StartupException(e11);
            }
        } finally {
            ka.a.f();
        }
    }

    void b(Bundle bundle) {
        String string = this.f8509c.getString(b.f41673a);
        if (bundle != null) {
            try {
                HashSet hashSet = new HashSet();
                for (String str : bundle.keySet()) {
                    if (string.equals(bundle.getString(str, null))) {
                        Class<?> cls = Class.forName(str);
                        if (ja.a.class.isAssignableFrom(cls)) {
                            this.f8508b.add((Class<? extends ja.a<?>>) cls);
                        }
                    }
                }
                Iterator<Class<? extends ja.a<?>>> it = this.f8508b.iterator();
                while (it.hasNext()) {
                    d(it.next(), hashSet);
                }
            } catch (ClassNotFoundException e11) {
                throw new StartupException(e11);
            }
        }
    }

    @NonNull
    <T> T c(@NonNull Class<? extends ja.a<?>> cls) {
        T t11;
        synchronized (f8506e) {
            try {
                t11 = (T) this.f8507a.get(cls);
                if (t11 == null) {
                    t11 = (T) d(cls, new HashSet());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return t11;
    }

    @NonNull
    public <T> T f(@NonNull Class<? extends ja.a<T>> cls) {
        return (T) c(cls);
    }

    public boolean g(@NonNull Class<? extends ja.a<?>> cls) {
        return this.f8508b.contains(cls);
    }
}
