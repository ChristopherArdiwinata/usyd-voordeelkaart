package com.bumptech.glide;

import android.content.Context;
import android.content.ContextWrapper;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import com.bumptech.glide.b;
import fo.f;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: GlideContext.java */
/* JADX INFO: loaded from: classes3.dex */
public class d extends ContextWrapper {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final l<?, ?> f13995k = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final mn.b f13996a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f.b<Registry> f13997b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final bo.f f13998c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b.a f13999d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List<ao.h<Object>> f14000e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map<Class<?>, l<?, ?>> f14001f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.bumptech.glide.load.engine.j f14002g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final e f14003h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f14004i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private ao.i f14005j;

    public d(@NonNull Context context, @NonNull mn.b bVar, @NonNull f.b<Registry> bVar2, @NonNull bo.f fVar, @NonNull b.a aVar, @NonNull Map<Class<?>, l<?, ?>> map, @NonNull List<ao.h<Object>> list, @NonNull com.bumptech.glide.load.engine.j jVar, @NonNull e eVar, int i11) {
        super(context.getApplicationContext());
        this.f13996a = bVar;
        this.f13998c = fVar;
        this.f13999d = aVar;
        this.f14000e = list;
        this.f14001f = map;
        this.f14002g = jVar;
        this.f14003h = eVar;
        this.f14004i = i11;
        this.f13997b = fo.f.a(bVar2);
    }

    @NonNull
    public <X> bo.i<ImageView, X> a(@NonNull ImageView imageView, @NonNull Class<X> cls) {
        return this.f13998c.a(imageView, cls);
    }

    @NonNull
    public mn.b b() {
        return this.f13996a;
    }

    public List<ao.h<Object>> c() {
        return this.f14000e;
    }

    public synchronized ao.i d() {
        try {
            if (this.f14005j == null) {
                this.f14005j = this.f13999d.build().S();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f14005j;
    }

    @NonNull
    public <T> l<?, T> e(@NonNull Class<T> cls) {
        l<?, T> lVar = (l) this.f14001f.get(cls);
        if (lVar == null) {
            for (Map.Entry<Class<?>, l<?, ?>> entry : this.f14001f.entrySet()) {
                if (entry.getKey().isAssignableFrom(cls)) {
                    lVar = (l) entry.getValue();
                }
            }
        }
        return lVar == null ? (l<?, T>) f13995k : lVar;
    }

    @NonNull
    public com.bumptech.glide.load.engine.j f() {
        return this.f14002g;
    }

    public e g() {
        return this.f14003h;
    }

    public int h() {
        return this.f14004i;
    }

    @NonNull
    public Registry i() {
        return this.f13997b.get();
    }
}
