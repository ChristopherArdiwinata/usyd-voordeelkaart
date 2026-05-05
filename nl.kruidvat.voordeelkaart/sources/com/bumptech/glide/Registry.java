package com.bumptech.glide;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.e;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import pn.o;
import pn.p;
import pn.q;

/* JADX INFO: loaded from: classes3.dex */
public class Registry {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final q f13955a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final zn.a f13956b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final zn.e f13957c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final zn.f f13958d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.bumptech.glide.load.data.f f13959e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final wn.f f13960f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final zn.b f13961g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final zn.d f13962h = new zn.d();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final zn.c f13963i = new zn.c();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final n7.d<List<Throwable>> f13964j;

    public static class MissingComponentException extends RuntimeException {
        public MissingComponentException(@NonNull String str) {
            super(str);
        }
    }

    public static final class NoImageHeaderParserException extends MissingComponentException {
        public NoImageHeaderParserException() {
            super("Failed to find image header parser.");
        }
    }

    public static class NoModelLoaderAvailableException extends MissingComponentException {
        public NoModelLoaderAvailableException(@NonNull Object obj) {
            super("Failed to find any ModelLoaders registered for model class: " + obj.getClass());
        }

        public <M> NoModelLoaderAvailableException(@NonNull M m11, @NonNull List<o<M, ?>> list) {
            super("Found ModelLoaders for model class: " + list + ", but none that handle this specific model instance: " + m11);
        }

        public NoModelLoaderAvailableException(@NonNull Class<?> cls, @NonNull Class<?> cls2) {
            super("Failed to find any ModelLoaders for model: " + cls + " and data: " + cls2);
        }
    }

    public static class NoResultEncoderAvailableException extends MissingComponentException {
        public NoResultEncoderAvailableException(@NonNull Class<?> cls) {
            super("Failed to find result encoder for resource class: " + cls + ", you may need to consider registering a new Encoder for the requested type or DiskCacheStrategy.DATA/DiskCacheStrategy.NONE if caching your transformed resource is unnecessary.");
        }
    }

    public static class NoSourceEncoderAvailableException extends MissingComponentException {
        public NoSourceEncoderAvailableException(@NonNull Class<?> cls) {
            super("Failed to find source encoder for data class: " + cls);
        }
    }

    public Registry() {
        n7.d<List<Throwable>> dVarE = go.a.e();
        this.f13964j = dVarE;
        this.f13955a = new q(dVarE);
        this.f13956b = new zn.a();
        this.f13957c = new zn.e();
        this.f13958d = new zn.f();
        this.f13959e = new com.bumptech.glide.load.data.f();
        this.f13960f = new wn.f();
        this.f13961g = new zn.b();
        s(Arrays.asList("Animation", "Bitmap", "BitmapDrawable"));
    }

    @NonNull
    private <Data, TResource, Transcode> List<com.bumptech.glide.load.engine.i<Data, TResource, Transcode>> f(@NonNull Class<Data> cls, @NonNull Class<TResource> cls2, @NonNull Class<Transcode> cls3) {
        ArrayList arrayList = new ArrayList();
        for (Class cls4 : this.f13957c.d(cls, cls2)) {
            for (Class cls5 : this.f13960f.b(cls4, cls3)) {
                arrayList.add(new com.bumptech.glide.load.engine.i(cls, cls4, cls5, this.f13957c.b(cls, cls4), this.f13960f.a(cls4, cls5), this.f13964j));
            }
        }
        return arrayList;
    }

    @NonNull
    public <Data, TResource> Registry a(@NonNull Class<Data> cls, @NonNull Class<TResource> cls2, @NonNull jn.i<Data, TResource> iVar) {
        e("legacy_append", cls, cls2, iVar);
        return this;
    }

    @NonNull
    public <Model, Data> Registry b(@NonNull Class<Model> cls, @NonNull Class<Data> cls2, @NonNull p<Model, Data> pVar) {
        this.f13955a.a(cls, cls2, pVar);
        return this;
    }

    @NonNull
    public <Data> Registry c(@NonNull Class<Data> cls, @NonNull jn.d<Data> dVar) {
        this.f13956b.a(cls, dVar);
        return this;
    }

    @NonNull
    public <TResource> Registry d(@NonNull Class<TResource> cls, @NonNull jn.j<TResource> jVar) {
        this.f13958d.a(cls, jVar);
        return this;
    }

    @NonNull
    public <Data, TResource> Registry e(@NonNull String str, @NonNull Class<Data> cls, @NonNull Class<TResource> cls2, @NonNull jn.i<Data, TResource> iVar) {
        this.f13957c.a(str, iVar, cls, cls2);
        return this;
    }

    @NonNull
    public List<ImageHeaderParser> g() {
        List<ImageHeaderParser> listB = this.f13961g.b();
        if (listB.isEmpty()) {
            throw new NoImageHeaderParserException();
        }
        return listB;
    }

    public <Data, TResource, Transcode> com.bumptech.glide.load.engine.q<Data, TResource, Transcode> h(@NonNull Class<Data> cls, @NonNull Class<TResource> cls2, @NonNull Class<Transcode> cls3) {
        Class<Data> cls4;
        Class<TResource> cls5;
        Class<Transcode> cls6;
        com.bumptech.glide.load.engine.q<Data, TResource, Transcode> qVarA = this.f13963i.a(cls, cls2, cls3);
        com.bumptech.glide.load.engine.q<Data, TResource, Transcode> qVar = null;
        if (this.f13963i.c(qVarA)) {
            return null;
        }
        if (qVarA != null) {
            return qVarA;
        }
        List<com.bumptech.glide.load.engine.i<Data, TResource, Transcode>> listF = f(cls, cls2, cls3);
        if (listF.isEmpty()) {
            cls4 = cls;
            cls5 = cls2;
            cls6 = cls3;
        } else {
            cls4 = cls;
            cls5 = cls2;
            cls6 = cls3;
            qVar = new com.bumptech.glide.load.engine.q<>(cls4, cls5, cls6, listF, this.f13964j);
        }
        this.f13963i.d(cls4, cls5, cls6, qVar);
        return qVar;
    }

    @NonNull
    public <Model> List<o<Model, ?>> i(@NonNull Model model) {
        return this.f13955a.d(model);
    }

    @NonNull
    public <Model, TResource, Transcode> List<Class<?>> j(@NonNull Class<Model> cls, @NonNull Class<TResource> cls2, @NonNull Class<Transcode> cls3) {
        List<Class<?>> listA = this.f13962h.a(cls, cls2, cls3);
        if (listA == null) {
            listA = new ArrayList<>();
            Iterator<Class<?>> it = this.f13955a.c(cls).iterator();
            while (it.hasNext()) {
                for (Class<?> cls4 : this.f13957c.d(it.next(), cls2)) {
                    if (!this.f13960f.b(cls4, cls3).isEmpty() && !listA.contains(cls4)) {
                        listA.add(cls4);
                    }
                }
            }
            this.f13962h.b(cls, cls2, cls3, Collections.unmodifiableList(listA));
        }
        return listA;
    }

    @NonNull
    public <X> jn.j<X> k(@NonNull ln.c<X> cVar) throws NoResultEncoderAvailableException {
        jn.j<X> jVarB = this.f13958d.b(cVar.d());
        if (jVarB != null) {
            return jVarB;
        }
        throw new NoResultEncoderAvailableException(cVar.d());
    }

    @NonNull
    public <X> com.bumptech.glide.load.data.e<X> l(@NonNull X x11) {
        return this.f13959e.a(x11);
    }

    @NonNull
    public <X> jn.d<X> m(@NonNull X x11) throws NoSourceEncoderAvailableException {
        jn.d<X> dVarB = this.f13956b.b(x11.getClass());
        if (dVarB != null) {
            return dVarB;
        }
        throw new NoSourceEncoderAvailableException(x11.getClass());
    }

    public boolean n(@NonNull ln.c<?> cVar) {
        return this.f13958d.b(cVar.d()) != null;
    }

    @NonNull
    public Registry o(@NonNull ImageHeaderParser imageHeaderParser) {
        this.f13961g.a(imageHeaderParser);
        return this;
    }

    @NonNull
    public Registry p(@NonNull e.a<?> aVar) {
        this.f13959e.b(aVar);
        return this;
    }

    @NonNull
    public <TResource, Transcode> Registry q(@NonNull Class<TResource> cls, @NonNull Class<Transcode> cls2, @NonNull wn.e<TResource, Transcode> eVar) {
        this.f13960f.c(cls, cls2, eVar);
        return this;
    }

    @NonNull
    public <Model, Data> Registry r(@NonNull Class<Model> cls, @NonNull Class<Data> cls2, @NonNull p<? extends Model, ? extends Data> pVar) {
        this.f13955a.f(cls, cls2, pVar);
        return this;
    }

    @NonNull
    public final Registry s(@NonNull List<String> list) {
        ArrayList arrayList = new ArrayList(list.size());
        arrayList.add("legacy_prepend_all");
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        arrayList.add("legacy_append");
        this.f13957c.e(arrayList);
        return this;
    }
}
