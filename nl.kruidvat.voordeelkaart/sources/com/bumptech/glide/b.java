package com.bumptech.glide;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.util.Log;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import xn.o;

/* JADX INFO: compiled from: Glide.java */
/* JADX INFO: loaded from: classes3.dex */
public class b implements ComponentCallbacks2 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static volatile b f13965k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static volatile boolean f13966l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.bumptech.glide.load.engine.j f13967a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final mn.d f13968b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final nn.h f13969c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final d f13970d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final mn.b f13971e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final o f13972f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final xn.c f13973g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final a f13975i;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List<k> f13974h = new ArrayList();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private f f13976j = f.NORMAL;

    /* JADX INFO: compiled from: Glide.java */
    public interface a {
        @NonNull
        ao.i build();
    }

    b(@NonNull Context context, @NonNull com.bumptech.glide.load.engine.j jVar, @NonNull nn.h hVar, @NonNull mn.d dVar, @NonNull mn.b bVar, @NonNull o oVar, @NonNull xn.c cVar, int i11, @NonNull a aVar, @NonNull Map<Class<?>, l<?, ?>> map, @NonNull List<ao.h<Object>> list, @NonNull List<yn.b> list2, yn.a aVar2, @NonNull e eVar) {
        this.f13967a = jVar;
        this.f13968b = dVar;
        this.f13971e = bVar;
        this.f13969c = hVar;
        this.f13972f = oVar;
        this.f13973g = cVar;
        this.f13975i = aVar;
        this.f13970d = new d(context, bVar, i.d(this, list2, aVar2), new bo.f(), aVar, map, list, jVar, eVar, i11);
    }

    static void a(@NonNull Context context, GeneratedAppGlideModule generatedAppGlideModule) {
        if (f13966l) {
            throw new IllegalStateException("Glide has been called recursively, this is probably an internal library error!");
        }
        f13966l = true;
        try {
            m(context, generatedAppGlideModule);
        } finally {
            f13966l = false;
        }
    }

    @NonNull
    public static b c(@NonNull Context context) {
        if (f13965k == null) {
            GeneratedAppGlideModule generatedAppGlideModuleD = d(context.getApplicationContext());
            synchronized (b.class) {
                try {
                    if (f13965k == null) {
                        a(context, generatedAppGlideModuleD);
                    }
                } finally {
                }
            }
        }
        return f13965k;
    }

    private static GeneratedAppGlideModule d(Context context) {
        try {
            int i11 = GeneratedAppGlideModuleImpl.f13953b;
            return (GeneratedAppGlideModule) GeneratedAppGlideModuleImpl.class.getDeclaredConstructor(Context.class).newInstance(context.getApplicationContext());
        } catch (ClassNotFoundException unused) {
            if (!Log.isLoggable("Glide", 5)) {
                return null;
            }
            Log.w("Glide", "Failed to find GeneratedAppGlideModule. You should include an annotationProcessor compile dependency on com.github.bumptech.glide:compiler in your application and a @GlideModule annotated AppGlideModule implementation or LibraryGlideModules will be silently ignored");
            return null;
        } catch (IllegalAccessException e11) {
            q(e11);
            return null;
        } catch (InstantiationException e12) {
            q(e12);
            return null;
        } catch (NoSuchMethodException e13) {
            q(e13);
            return null;
        } catch (InvocationTargetException e14) {
            q(e14);
            return null;
        }
    }

    @NonNull
    private static o l(Context context) {
        fo.k.f(context, "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed).");
        return c(context).k();
    }

    private static void m(@NonNull Context context, GeneratedAppGlideModule generatedAppGlideModule) {
        n(context, new c(), generatedAppGlideModule);
    }

    private static void n(@NonNull Context context, @NonNull c cVar, GeneratedAppGlideModule generatedAppGlideModule) {
        Context applicationContext = context.getApplicationContext();
        List<yn.b> listB = Collections.EMPTY_LIST;
        if (generatedAppGlideModule == null || generatedAppGlideModule.c()) {
            listB = new yn.d(applicationContext).b();
        }
        if (generatedAppGlideModule != null && !generatedAppGlideModule.d().isEmpty()) {
            Set<Class<?>> setD = generatedAppGlideModule.d();
            Iterator<yn.b> it = listB.iterator();
            while (it.hasNext()) {
                yn.b next = it.next();
                if (setD.contains(next.getClass())) {
                    if (Log.isLoggable("Glide", 3)) {
                        Log.d("Glide", "AppGlideModule excludes manifest GlideModule: " + next);
                    }
                    it.remove();
                }
            }
        }
        if (Log.isLoggable("Glide", 3)) {
            Iterator<yn.b> it2 = listB.iterator();
            while (it2.hasNext()) {
                Log.d("Glide", "Discovered GlideModule from manifest: " + it2.next().getClass());
            }
        }
        cVar.b(generatedAppGlideModule != null ? generatedAppGlideModule.e() : null);
        Iterator<yn.b> it3 = listB.iterator();
        while (it3.hasNext()) {
            it3.next().a(applicationContext, cVar);
        }
        if (generatedAppGlideModule != null) {
            generatedAppGlideModule.b(applicationContext, cVar);
        }
        b bVarA = cVar.a(applicationContext, listB, generatedAppGlideModule);
        applicationContext.registerComponentCallbacks(bVarA);
        f13965k = bVarA;
    }

    private static void q(Exception exc) {
        throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", exc);
    }

    @NonNull
    public static k t(@NonNull Context context) {
        return l(context).f(context);
    }

    @NonNull
    public static k u(@NonNull View view) {
        return l(view.getContext()).g(view);
    }

    @NonNull
    public static k v(@NonNull Fragment fragment) {
        return l(fragment.getContext()).h(fragment);
    }

    public void b() {
        fo.l.b();
        this.f13969c.b();
        this.f13968b.b();
        this.f13971e.b();
    }

    @NonNull
    public mn.b e() {
        return this.f13971e;
    }

    @NonNull
    public mn.d f() {
        return this.f13968b;
    }

    xn.c g() {
        return this.f13973g;
    }

    @NonNull
    public Context h() {
        return this.f13970d.getBaseContext();
    }

    @NonNull
    d i() {
        return this.f13970d;
    }

    @NonNull
    public Registry j() {
        return this.f13970d.i();
    }

    @NonNull
    public o k() {
        return this.f13972f;
    }

    void o(k kVar) {
        synchronized (this.f13974h) {
            try {
                if (this.f13974h.contains(kVar)) {
                    throw new IllegalStateException("Cannot register already registered manager");
                }
                this.f13974h.add(kVar);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        b();
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i11) {
        r(i11);
    }

    boolean p(@NonNull bo.h<?> hVar) {
        synchronized (this.f13974h) {
            try {
                Iterator<k> it = this.f13974h.iterator();
                while (it.hasNext()) {
                    if (it.next().z(hVar)) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void r(int i11) {
        fo.l.b();
        synchronized (this.f13974h) {
            try {
                Iterator<k> it = this.f13974h.iterator();
                while (it.hasNext()) {
                    it.next().onTrimMemory(i11);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f13969c.a(i11);
        this.f13968b.a(i11);
        this.f13971e.a(i11);
    }

    void s(k kVar) {
        synchronized (this.f13974h) {
            try {
                if (!this.f13974h.contains(kVar)) {
                    throw new IllegalStateException("Cannot unregister not yet registered manager");
                }
                this.f13974h.remove(kVar);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
    }
}
